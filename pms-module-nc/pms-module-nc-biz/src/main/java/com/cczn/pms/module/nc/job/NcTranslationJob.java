package com.cczn.pms.module.nc.job;

import cn.hutool.core.collection.CollUtil;
import com.cczn.pms.framework.common.util.date.TimeUtils;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.framework.quartz.core.handler.JobHandler;
import com.cczn.pms.framework.tenant.core.context.TenantContextHolder;
import com.cczn.pms.module.nc.dal.dataobject.nc.ViewRepairDO;
import com.cczn.pms.module.nc.dal.dataobject.warehousestock.NcWarehouseStockDO;
import com.cczn.pms.module.nc.dal.mysql.ncrepair.ViewRepairMapper;
import com.cczn.pms.module.nc.dal.mysql.warehousestock.NcWarehouseStockMapper;
import com.cczn.pms.module.nc.service.bpmutilservice.NcUtilService;
import com.cczn.pms.module.nc.service.ncrepair.ViewRepairService;
import com.cczn.pms.module.system.dal.dataobject.repair.RepairDO;
import com.cczn.pms.module.system.dal.dataobject.warehouse.WarehouseDO;
import com.cczn.pms.module.system.dal.mysql.repair.RepairMapper;
import com.cczn.pms.module.system.dal.mysql.warehouse.WarehouseMapper;
import com.cczn.pms.module.system.enums.ErrorCodeConstants;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;
import javax.annotation.Resource;

import static com.cczn.pms.framework.common.exception.util.ServiceExceptionUtil.exception;

/**
 * @author hukai
 * 同步nc数据定时任务
 */
@Component
@Slf4j
public class NcTranslationJob implements JobHandler {

    @Resource
    ViewRepairService viewRepairService;
    @Resource
    ViewRepairMapper viewRepairMapper;

    @Resource
    RepairMapper repairMapper;

    @Resource
    NcWarehouseStockMapper ncWarehouseStockMapper;

    @Resource
    NcUtilService bpmUtilService;

    @Resource
    WarehouseMapper warehouseMapper;



    @Override
    public String execute(Long jobId, String param) {
        Integer total = 0;
        log.info("-------------------{},开始执行nc备件数据同步定时任务-------------------", TimeUtils.Formate(LocalDateTime.now()));
        TenantContextHolder.setTenantId(1L);
        // 获取需要去nc同步的仓库
        Set<String> wareHouseKeys = bpmUtilService.getWareHouseKeys();
        // 获取需要去同步的产品线
        Set<String> prodLineKeys = bpmUtilService.getProdLineKeys();
        log.info("-------------------同步nc仓库个数：{}个，序号，{}-------------------", wareHouseKeys.size(), wareHouseKeys);
        // 如果没有配置同步的仓库  返回
        if (wareHouseKeys.isEmpty()) {
            return null;
        }
        // 获取nc仓
        Optional<WarehouseDO> ncFlag = warehouseMapper.selectList(
                new LambdaQueryWrapperX<WarehouseDO>()
                        .like(WarehouseDO::getNodeName, "nc")
                        .or()
                        .like(WarehouseDO::getNodeName, "NC")
                        .or()
                        .like(WarehouseDO::getNodeName, "Nc")).stream().findFirst();
        // 如果pms的nc仓结构不存在 返回
        if (!ncFlag.isPresent()) {
            log.info("-------------------未获取到nc仓，结束任务-------------------");
            return null;
        }
        //
        // nc仓库id
        Long ncWareHouseId = ncFlag.get().getId();
        log.info("-------------------获取到nc仓，仓库名：{}，仓库id：{}-------------------", ncFlag.get().getNodeName(), ncWareHouseId);
        // 获取到所有的备件信息
        List<RepairDO> repairDOS = repairMapper.selectList(new LambdaQueryWrapperX<RepairDO>().select(RepairDO::getRepairNumber, RepairDO::getRepairName, RepairDO::getId));
        // 如果不存在备料 返回
        if (repairDOS.isEmpty()) {
            return null;
        }
        log.info("-------------------备件数量：{}个-------------------", repairDOS.size());
        // 删除nc库存
        ncWarehouseStockMapper.deleteNcStock();
        List<List<RepairDO>> repairsSplit = CollUtil.split(repairDOS, 30);
        // 分批获取执行
        for (List<RepairDO> repairList : repairsSplit) {
            // <nc物料编码，数据集合>
            Map<String, List<ViewRepairDO>> repairNumber_list;
            try {
                // 备件物料编码数组
                List<String> repairNumberList = repairList.stream().map(RepairDO::getRepairNumber).collect(Collectors.toList());
                // 根据需要查询的物料编码获取nc备件数据
                List<ViewRepairDO> ncRepairs = viewRepairService.getRepair(wareHouseKeys, repairNumberList,prodLineKeys);
                repairNumber_list = ncRepairs.stream().collect(Collectors.groupingBy(ViewRepairDO::getMaterialcode));
                log.info("-------------------获取nc数据备件批次记录共{}条-------------------", ncRepairs.size());
            } catch (Exception e) {
                log.info("-------------------nc数据库获取数据失败-------------------", e);
                throw exception(ErrorCodeConstants.GET_NC_DATA_ERROR);
            }

            List<NcWarehouseStockDO> ncWarehouseStockDOList = new ArrayList<>();
            for (RepairDO repairDO : repairList) {
                List<ViewRepairDO> ncRepairList = repairNumber_list.get(repairDO.getRepairNumber());
                log.info("-------------------{},{},库存记录：{}条-------------------", repairDO.getRepairNumber(), repairDO.getRepairName(), Objects.isNull(ncRepairList) ? 0 : ncRepairList.size());
                // 如果该备件 nc有数据 计算库存
                if (CollUtil.isNotEmpty(ncRepairList)) {
                    double stock = 0d;
                    for (ViewRepairDO viewRepairDO : ncRepairList) {
                        Double nonhandnum = viewRepairDO.getNonhandnum();
                        if (Objects.nonNull(nonhandnum)) {
                            stock += nonhandnum;
                        }
                    }
                    log.info("-------------------{},{},库存数量：{}-------------------", repairDO.getRepairNumber(), repairDO.getRepairName(), (int) stock);
                    // 构建对应备件库存记录
                    NcWarehouseStockDO wareHouseStockDO = createWareHouseStockDO(ncWareHouseId, repairDO.getId(), (int) stock, repairDO.getRepairName(), repairDO.getRepairNumber());
                    ncWarehouseStockDOList.add(wareHouseStockDO);
                }
            }
            // 重新插入nc库存
            ncWarehouseStockMapper.insertBatch(ncWarehouseStockDOList);
            // 统计导入总数
            total += ncWarehouseStockDOList.size();
            log.info("-------------------导入成功,导入nc备件库存信息{}条-------------------", ncWarehouseStockDOList.size());
        }
        log.info("-------------------完成同步,导入nc备件库存信息共{}条-------------------", total);

        return "";
    }

    /**
     * 构建库存记录
     *
     * @param wareHouseId
     * @param repairId
     * @param stock
     * @param repairName
     * @param repairNumber
     * @return
     */
    private NcWarehouseStockDO createWareHouseStockDO(Long wareHouseId, Long repairId, Integer stock, String repairName, String repairNumber) {
        NcWarehouseStockDO ncWarehouseStockDO = new NcWarehouseStockDO();
        ncWarehouseStockDO.setWarehouseId(wareHouseId);
        ncWarehouseStockDO.setRepairId(repairId);
        ncWarehouseStockDO.setStock(stock);
        ncWarehouseStockDO.setRepairName(repairName);
        ncWarehouseStockDO.setRepairNumber(repairNumber);
        ncWarehouseStockDO.setDeleteFlag(1);
        return ncWarehouseStockDO;
    }

}