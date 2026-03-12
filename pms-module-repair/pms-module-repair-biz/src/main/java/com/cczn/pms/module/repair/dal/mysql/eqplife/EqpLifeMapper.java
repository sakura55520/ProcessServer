package com.cczn.pms.module.repair.dal.mysql.eqplife;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.module.repair.controller.admin.eqplife.vo.EqpLifeExportReqVO;
import com.cczn.pms.module.repair.controller.admin.eqplife.vo.EqpLifePageReqVO;
import com.cczn.pms.module.repair.dal.dataobject.eqplife.EqpLifeDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 设备寿命管理 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface EqpLifeMapper extends BaseMapperX<EqpLifeDO> {

    default PageResult<EqpLifeDO> selectPage(EqpLifePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<EqpLifeDO>()
                .eqIfPresent(EqpLifeDO::getEqpRepairId, reqVO.getEqpRepairId())
                .likeIfPresent(EqpLifeDO::getEqpRepairName, reqVO.getEqpRepairName())
                .likeIfPresent(EqpLifeDO::getEqpRepairNumber, reqVO.getEqpRepairNumber())
                .eqIfPresent(EqpLifeDO::getEqpRepairModel, reqVO.getEqpRepairModel())
                .eqIfPresent(EqpLifeDO::getType, reqVO.getType())
                .eqIfPresent(EqpLifeDO::getLifeAlarm, reqVO.getLifeAlarm())
                .eqIfPresent(EqpLifeDO::getMessageKey, reqVO.getMessageKey())
                .betweenIfPresent(EqpLifeDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(EqpLifeDO::getId));
    }

    default List<EqpLifeDO> selectList(EqpLifeExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<EqpLifeDO>()
                .eqIfPresent(EqpLifeDO::getEqpRepairId, reqVO.getEqpRepairId())
                .likeIfPresent(EqpLifeDO::getEqpRepairName, reqVO.getEqpRepairName())
                .likeIfPresent(EqpLifeDO::getEqpRepairNumber, reqVO.getEqpRepairNumber())
                .eqIfPresent(EqpLifeDO::getEqpRepairModel, reqVO.getEqpRepairModel())
                .eqIfPresent(EqpLifeDO::getType, reqVO.getType())
                .eqIfPresent(EqpLifeDO::getLifeAlarm, reqVO.getLifeAlarm())
                .eqIfPresent(EqpLifeDO::getMessageKey, reqVO.getMessageKey())
                .betweenIfPresent(EqpLifeDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(EqpLifeDO::getId));
    }

}
