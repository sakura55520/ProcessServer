package com.cczn.pms.module.nc.service.ncrepair;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.StrUtil;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.module.nc.api.ncrepair.NcRepairApi;
import com.cczn.pms.module.nc.dal.dataobject.nc.ViewRepairDO;
import com.cczn.pms.module.nc.dal.mysql.ncrepair.ViewRepairMapper;
import com.cczn.pms.module.nc.vo.IcSapplyVO;
import com.cczn.pms.module.repair.controller.admin.orderoutbounddetail.vo.OutRepairVO;
import com.cczn.pms.module.repair.controller.admin.warehousestock.vo.WarehouseRepairVO;
import com.cczn.pms.module.repair.dal.dataobject.orderoutbound.OrderOutboundDO;
import com.cczn.pms.module.repair.dal.dataobject.orderoutbounddetail.OrderOutboundDetailDO;
import com.cczn.pms.module.repair.dal.dataobject.warehousestock.WarehouseStockDO;
import com.cczn.pms.module.repair.dal.mysql.orderoutbound.OrderOutboundMapper;
import com.cczn.pms.module.repair.dal.mysql.orderoutbounddetail.OrderOutboundDetailMapper;
import com.cczn.pms.module.repair.dal.mysql.warehousestock.WarehouseStockMapper;
import com.cczn.pms.module.system.api.warehouse.DTO.WarehouseDTO;
import com.cczn.pms.module.system.api.warehouse.WarehouseApi;
import com.cczn.pms.module.system.dal.dataobject.warehouse.WarehouseDO;
import com.cczn.pms.module.system.dal.mysql.warehouse.WarehouseMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.*;

/**
 * BPM 机器维修工作流 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
@Slf4j
public class ViewRepairServiceImpl implements ViewRepairService {
    @Resource
    private ViewRepairMapper viewRepairMapper;

    @Value("${nc.view.prefix}")
    private String ncViewPrefix;

    @Resource
    private OrderOutboundMapper orderOutboundMapper;

    @Resource
    private OrderOutboundDetailMapper orderOutboundDetailMapper;

    @Resource
    private WarehouseApi warehouseApi;

    @Resource
    private NcRepairApi ncRepairApi;

    @Resource
    private WarehouseMapper warehouseMapper;

    @Resource
    private WarehouseStockMapper warehouseStockMapper;



    @Override
    public List<ViewRepairDO> getRepair(Set<String> warehouseKeys, List<String> repairNumberList,Set<String> prodLineKeys) {
        return viewRepairMapper.getRepair(ncViewPrefix,warehouseKeys,repairNumberList,prodLineKeys);
    }

    @Override
    public List<OutRepairVO> getInfoByOutId(String outIds) {
        // 传入数据为出库单号用换行拼接
        List<String> outRepairNumberList = StrUtil.split(outIds, "\n");
        List<OutRepairVO> outRepairVOS = new ArrayList<>();
        // 如果存在出库单号
        if (CollUtil.isNotEmpty(outRepairNumberList)){
            for (String outId : outRepairNumberList) {
                if(StrUtil.isNotBlank(outId)){
                    // 去除前后空格
                    outId = outId.trim();
                    // 32位是pms的工单
                    if (outId.length() == 32){
                        outRepairVOS.addAll(getOutRepair(outId));
                    }else {// 其他的当作nc工单
                        WarehouseDTO ncWarehouseDTO = warehouseApi.queryNcDTO();
                        outRepairVOS.addAll(getNcOutRepair(ncWarehouseDTO,outId));
                    }
                }
            }
        }
        Map<String, OutRepairVO> key_outRepair = new HashMap<>();

        // 循环将同仓库同备件数量归一
        for (OutRepairVO outRepairVO : outRepairVOS) {
            String key = outRepairVO.getWarehouseId() + "_" + outRepairVO.getRepairNumber();
            if (key_outRepair.containsKey(key)) {
                OutRepairVO repairVO = key_outRepair.get(key);
                repairVO.setNum(repairVO.getNum() + outRepairVO.getNum());
                key_outRepair.put(key, repairVO);
            } else {
                key_outRepair.put(key, outRepairVO);
            }
        }
        return new ArrayList<>(key_outRepair.values());
    }

    /**
     * 根据出库单号获取pms出库物料记录
     * @param outId
     * @return
     */
    private List<OutRepairVO> getOutRepair(String outId) {
        List<OutRepairVO> outRepairVOS = new ArrayList<>();
        // 根据出库单号查数据
        OrderOutboundDO orderOutboundDO = orderOutboundMapper.selectOne(new LambdaQueryWrapperX<OrderOutboundDO>().eq(OrderOutboundDO::getOutboundNumber, outId));
        if (Objects.nonNull(orderOutboundDO)){
            LambdaQueryWrapperX<OrderOutboundDetailDO> wrapperx = new LambdaQueryWrapperX<OrderOutboundDetailDO>()
                    .eq(OrderOutboundDetailDO::getRepairOrderOutboundId, orderOutboundDO.getId());
            // 根据出库单id查出库物料数据
            List<OrderOutboundDetailDO> detailDOS = orderOutboundDetailMapper.selectList(wrapperx);
            for (OrderOutboundDetailDO detailDO : detailDOS) {
                // 属性赋值
                OutRepairVO outRepairVO = new OutRepairVO();
                outRepairVO.setRepairName(detailDO.getRepairName());
                outRepairVO.setRepairNumber(detailDO.getRepairNumber());
                outRepairVO.setNum(Convert.toDouble(detailDO.getQuantity()));
                outRepairVO.setGraphId(detailDO.getRepairModel());
                outRepairVO.setWarehouseId(orderOutboundDO.getWarehouseId());
                outRepairVO.setLineEdgeWarehouseFlag(true);
                outRepairVOS.add(outRepairVO);
            }
        }
        return outRepairVOS;
    }

    /**
     * 根据出库单号获取pms出库物料记录
     * @param outId
     * @return
     */
    private List<OutRepairVO> getNcOutRepair(WarehouseDTO ncWarehouseDTO,String outId) {
        List<OutRepairVO> outRepairVOS = new ArrayList<>();
        if (Objects.isNull(ncWarehouseDTO)){
            return Collections.emptyList();
        }
        // 获取nc物料出库数据
        List<IcSapplyVO> ncResult = ncRepairApi.getOutRepair(outId);
        for (IcSapplyVO icSapplyVO : ncResult) {
            OutRepairVO outRepairVO = new OutRepairVO();
            outRepairVO.setRepairName(icSapplyVO.getRepairName());
            outRepairVO.setRepairNumber(icSapplyVO.getRepairNumber());
            outRepairVO.setNum(icSapplyVO.getNum());
            outRepairVO.setGraphId(icSapplyVO.getGraphId());
            outRepairVO.setWarehouseId(ncWarehouseDTO.getId());
            outRepairVO.setLineEdgeWarehouseFlag(false);
            outRepairVOS.add(outRepairVO);
        }
        return outRepairVOS;
    }

    @Override
    public List<WarehouseRepairVO.Item> getTotal(List<WarehouseRepairVO.Item> itemList) {
        if (CollUtil.isNotEmpty(itemList)) {
            for (WarehouseRepairVO.Item item : itemList) {
                // 为空 || 缺少仓库id或备件编码  跳过    
                if (Objects.isNull(item) || item.getRepair().size() >= 2){
                    continue;
                }
                List<Object> value = item.getRepair();
                // 倒数第二个元素为所选备件所在仓库
                Long warehouseId = Convert.toLong(value.get(value.size() - 2));
                // 倒数第一个元素为备件编码
                String repairNumber = Convert.toStr(value.get(value.size() - 1));
                // 数据异常判断
                if (Objects.isNull(warehouseId) || StrUtil.isBlank(repairNumber)) {
                    continue;
                }
                // 仓库信息
                WarehouseDO warehouseDO = warehouseMapper.selectById(warehouseId);
                if (Objects.isNull(warehouseDO)) {
                    continue;
                }
                // 如果不是nc仓备件
                if (!StrUtil.containsIgnoreCase(warehouseDO.getNodeName(),"nc")) {
                    WarehouseStockDO ncWarehouseStockDO = warehouseStockMapper.selectOne(
                            new LambdaQueryWrapperX<WarehouseStockDO>()
                                    .eq(WarehouseStockDO::getWarehouseId, warehouseId)
                                    .eq(WarehouseStockDO::getRepairNumber, repairNumber));
                    // 如果查到线边仓物料库存数据
                    if (Objects.nonNull(ncWarehouseStockDO)) {
                        item.setStock(ncWarehouseStockDO.getStock());
                    }
                } else {// 如果是nc仓直接视图查库存
                    Double repairTotal = ncRepairApi.getRepairTotal(repairNumber);
                    item.setStock(Convert.toInt(repairTotal));
                }

            }
        }
        return itemList;
    }
}
