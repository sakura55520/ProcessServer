package com.cczn.pms.module.repair.dal.mysql.monitorstock;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.module.repair.controller.admin.monitorstock.vo.MonitorStockExportReqVO;
import com.cczn.pms.module.repair.controller.admin.monitorstock.vo.MonitorStockPageReqVO;
import com.cczn.pms.module.repair.dal.dataobject.monitorstock.MonitorStockDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 仓库配件监控规则 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface MonitorStockMapper extends BaseMapperX<MonitorStockDO> {

    default PageResult<MonitorStockDO> selectPage(MonitorStockPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<MonitorStockDO>()
                .eqIfPresent(MonitorStockDO::getRepairWarehouseStockId, reqVO.getRepairWarehouseStockId())
                .eqIfPresent(MonitorStockDO::getStockUpperLimit, reqVO.getStockUpperLimit())
                .orderByDesc(MonitorStockDO::getId));
    }

    default List<MonitorStockDO> selectList(MonitorStockExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<MonitorStockDO>()
                .eqIfPresent(MonitorStockDO::getRepairWarehouseStockId, reqVO.getRepairWarehouseStockId())
                .eqIfPresent(MonitorStockDO::getStockUpperLimit, reqVO.getStockUpperLimit())
                .orderByDesc(MonitorStockDO::getId));
    }

}
