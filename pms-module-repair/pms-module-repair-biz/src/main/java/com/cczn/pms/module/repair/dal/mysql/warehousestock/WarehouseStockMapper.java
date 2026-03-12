package com.cczn.pms.module.repair.dal.mysql.warehousestock;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.module.repair.controller.admin.warehousestock.vo.WarehouseStockExportReqVO;
import com.cczn.pms.module.repair.controller.admin.warehousestock.vo.WarehouseStockPageReqVO;
import com.cczn.pms.module.repair.dal.dataobject.warehousestock.WarehouseStockDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 配件所在仓库的库存量 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface WarehouseStockMapper extends BaseMapperX<WarehouseStockDO> {

    default PageResult<WarehouseStockDO> selectPage(WarehouseStockPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<WarehouseStockDO>()
                .inIfPresent(WarehouseStockDO::getWarehouseId, reqVO.getWarehouseIds()) // Use inIfPresent
                .eqIfPresent(WarehouseStockDO::getRepairId, reqVO.getRepairId())
                .eqIfPresent(WarehouseStockDO::getRepairNumber, reqVO.getRepairNumber())
                .likeIfPresent(WarehouseStockDO::getRepairName, reqVO.getRepairName())
                .eqIfPresent(WarehouseStockDO::getStock, reqVO.getStock())
                .orderByDesc(WarehouseStockDO::getId));
    }

    default List<WarehouseStockDO> selectList(WarehouseStockPageReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<WarehouseStockDO>()
                .inIfPresent(WarehouseStockDO::getWarehouseId, reqVO.getWarehouseIds()) // Use inIfPresent
                .eqIfPresent(WarehouseStockDO::getRepairId, reqVO.getRepairId())
                .eqIfPresent(WarehouseStockDO::getRepairNumber, reqVO.getRepairNumber())
                .likeIfPresent(WarehouseStockDO::getRepairName, reqVO.getRepairName())
                .eqIfPresent(WarehouseStockDO::getStock, reqVO.getStock())
                .orderByDesc(WarehouseStockDO::getId));
    }

    default WarehouseStockDO getByWarehouseIdAndRepairId(Long warehouseId, Long repairId) {
        return selectOne(new LambdaQueryWrapperX<WarehouseStockDO>()
                .eq(WarehouseStockDO::getWarehouseId, warehouseId)
                .eq(WarehouseStockDO::getRepairId, repairId));
    }

    default List<WarehouseStockDO> getByWarehouseIdAndRepairId(List<Long> warehouseIds, Long repairId) {
        return selectList(new LambdaQueryWrapperX<WarehouseStockDO>()
                .inIfPresent(WarehouseStockDO::getWarehouseId, warehouseIds)
                .eq(WarehouseStockDO::getRepairId, repairId));
    }
}
