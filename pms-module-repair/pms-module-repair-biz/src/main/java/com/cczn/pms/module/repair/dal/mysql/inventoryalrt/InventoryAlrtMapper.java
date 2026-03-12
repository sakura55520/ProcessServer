package com.cczn.pms.module.repair.dal.mysql.inventoryalrt;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.module.repair.controller.admin.inventoryalrt.vo.InventoryAlrtExportReqVO;
import com.cczn.pms.module.repair.controller.admin.inventoryalrt.vo.InventoryAlrtPageReqVO;
import com.cczn.pms.module.repair.dal.dataobject.inventoryalrt.InventoryAlrtDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 备件库存预警 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface InventoryAlrtMapper extends BaseMapperX<InventoryAlrtDO> {

    default PageResult<InventoryAlrtDO> selectPage(InventoryAlrtPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<InventoryAlrtDO>()
                .eqIfPresent(InventoryAlrtDO::getRepairId, reqVO.getRepairId())
                .likeIfPresent(InventoryAlrtDO::getRepairName, reqVO.getRepairName())
                .eqIfPresent(InventoryAlrtDO::getRepairNumber, reqVO.getRepairNumber())
                .eqIfPresent(InventoryAlrtDO::getRepairModel, reqVO.getRepairModel())
                .eqIfPresent(InventoryAlrtDO::getTreeIds, reqVO.getTreeIds())
                .eqIfPresent(InventoryAlrtDO::getAlertValue, reqVO.getAlertValue())
                .eqIfPresent(InventoryAlrtDO::getMessageKey, reqVO.getMessageKey())
                .betweenIfPresent(InventoryAlrtDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(InventoryAlrtDO::getId));
    }

    default List<InventoryAlrtDO> selectList(InventoryAlrtExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<InventoryAlrtDO>()
                .eqIfPresent(InventoryAlrtDO::getRepairId, reqVO.getRepairId())
                .likeIfPresent(InventoryAlrtDO::getRepairName, reqVO.getRepairName())
                .eqIfPresent(InventoryAlrtDO::getRepairNumber, reqVO.getRepairNumber())
                .eqIfPresent(InventoryAlrtDO::getRepairModel, reqVO.getRepairModel())
                .eqIfPresent(InventoryAlrtDO::getTreeIds, reqVO.getTreeIds())
                .eqIfPresent(InventoryAlrtDO::getAlertValue, reqVO.getAlertValue())
                .eqIfPresent(InventoryAlrtDO::getMessageKey, reqVO.getMessageKey())
                .betweenIfPresent(InventoryAlrtDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(InventoryAlrtDO::getId));
    }

}
