package com.cczn.pms.module.system.dal.mysql.status;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.module.system.dal.dataobject.status.EqpStatusModelDO;
import com.cczn.pms.module.system.dal.dataobject.status.EqpStatusRelationDO;
import com.github.yulichang.toolkit.JoinWrappers;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import org.apache.ibatis.annotations.Mapper;
import com.cczn.pms.module.system.controller.admin.status.vo.*;

/**
 * 设备状态模型 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface EqpStatusModelMapper extends BaseMapperX<EqpStatusModelDO> {

    default PageResult<EqpStatusModelDO> selectPage(EqpStatusModelPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<EqpStatusModelDO>()
                .likeIfPresent(EqpStatusModelDO::getModelName, reqVO.getModelName())
                .eqIfPresent(EqpStatusModelDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(EqpStatusModelDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(EqpStatusModelDO::getId));
    }

    default EqpStatusModelDO selectByEqpId(Long eqpId){
        MPJLambdaWrapper<EqpStatusModelDO> wrapper = JoinWrappers.lambda(EqpStatusModelDO.class)
                .selectAll(EqpStatusModelDO.class)
                .innerJoin(EqpStatusRelationDO.class,
                        EqpStatusRelationDO::getStatusModelId,
                        EqpStatusModelDO::getId)
                .eq(EqpStatusRelationDO::getEqpId, eqpId)
                .orderByDesc(EqpStatusModelDO::getId).last("limit 1");
        return selectOne(wrapper);
    }
}
