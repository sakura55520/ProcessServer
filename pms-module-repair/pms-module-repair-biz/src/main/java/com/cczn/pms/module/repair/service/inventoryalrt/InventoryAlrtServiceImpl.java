package com.cczn.pms.module.repair.service.inventoryalrt;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.repair.controller.admin.inventoryalrt.vo.*;
import com.cczn.pms.module.repair.convert.inventoryalrt.InventoryAlrtConvert;
import com.cczn.pms.module.repair.convert.warehousestock.WarehouseStockConvert;
import com.cczn.pms.module.repair.dal.dataobject.inventoryalrt.InventoryAlrtDO;
import com.cczn.pms.module.repair.dal.dataobject.warehousestock.WarehouseStockDO;
import com.cczn.pms.module.repair.dal.mysql.inventoryalrt.InventoryAlrtMapper;
import com.cczn.pms.module.repair.dal.mysql.warehousestock.WarehouseStockMapper;
import com.cczn.pms.module.system.dal.dataobject.repair.RepairDO;
import com.cczn.pms.module.system.dal.mysql.repair.RepairMapper;
import com.cczn.pms.module.system.service.warehouse.WarehouseService;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Objects;

import static com.cczn.pms.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.cczn.pms.module.system.enums.ErrorCodeConstants.INVENTORY_ALRT_NOT_EXISTS;


/**
 * 备件库存预警 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
public class InventoryAlrtServiceImpl implements InventoryAlrtService {

    @Resource
    private InventoryAlrtMapper inventoryAlrtMapper;

    @Resource
    private RepairMapper repairMapper;

    @Resource
    private WarehouseStockMapper warehouseStockMapper;

    @Resource
    private WarehouseService warehouseService;

    @Override
    public Long createInventoryAlrt(InventoryAlrtCreateReqVO createReqVO) {
        // 插入
        InventoryAlrtDO inventoryAlrt = InventoryAlrtConvert.INSTANCE.convert(createReqVO);
        inventoryAlrtMapper.insert(inventoryAlrt);
        // 返回
        return inventoryAlrt.getId();
    }

    @Override
    public void updateInventoryAlrt(InventoryAlrtUpdateReqVO updateReqVO) {
        // 校验存在
        validateInventoryAlrtExists(updateReqVO.getId());
        // 更新
        InventoryAlrtDO updateObj = InventoryAlrtConvert.INSTANCE.convert(updateReqVO);
        inventoryAlrtMapper.updateById(updateObj);
    }

    @Override
    public void deleteInventoryAlrt(Long id) {
        // 校验存在
        validateInventoryAlrtExists(id);
        // 删除
        inventoryAlrtMapper.deleteById(id);
    }

    private void validateInventoryAlrtExists(Long id) {
        if (inventoryAlrtMapper.selectById(id) == null) {
            throw exception(INVENTORY_ALRT_NOT_EXISTS);
        }
    }

    @Override
    public InventoryAlrtDO getInventoryAlrt(Long id) {
        return inventoryAlrtMapper.selectById(id);
    }

    @Override
    public List<InventoryAlrtDO> getInventoryAlrtList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return ListUtil.empty();
        }
        return inventoryAlrtMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<InventoryAlrtRespVO> getInventoryAlrtPage(InventoryAlrtPageReqVO pageReqVO) {
        PageResult<InventoryAlrtDO> pageResult = inventoryAlrtMapper.selectPage(pageReqVO);
        PageResult<InventoryAlrtRespVO> res = InventoryAlrtConvert.INSTANCE.convertPage(pageResult);
        for (InventoryAlrtRespVO data : res.getList()) {
            // 库存告警仓库
            for (Long treeId : data.getTreeIds()) {
                // 仓库id下的所有子节点 获取各个节点库存信息
                List<Long> warehouseTree = warehouseService.getWarehouseTree(treeId);
                List<WarehouseStockDO> list = warehouseStockMapper.getByWarehouseIdAndRepairId(warehouseTree, data.getRepairId());
                List<RepairStockVO> voList = WarehouseStockConvert.INSTANCE.convertList1(list);
                data.getStockList().addAll(voList);
            }
            RepairDO repairDO = repairMapper.selectById(data.getRepairId());
            if (Objects.nonNull(repairDO)){
                data.setRepairUnit(repairDO.getRepairUnit());
            }
        }
        return res;
    }

    @Override
    public List<InventoryAlrtDO> getInventoryAlrtList(InventoryAlrtExportReqVO exportReqVO) {
        return inventoryAlrtMapper.selectList(exportReqVO);
    }

}
