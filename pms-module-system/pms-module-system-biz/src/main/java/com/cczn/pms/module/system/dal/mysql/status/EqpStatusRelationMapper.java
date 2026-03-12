package com.cczn.pms.module.system.dal.mysql.status;

import java.util.*;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.module.system.controller.admin.status.vo.EqpStatusRelationBaseVO;
import com.cczn.pms.module.system.dal.dataobject.status.EqpStatusRelationDO;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;

/**
 * 设备状态模型与设备的关联 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface EqpStatusRelationMapper extends BaseMapperX<EqpStatusRelationDO> {

    default List<EqpStatusRelationDO> selectList(EqpStatusRelationBaseVO reqVO) {
        return selectList(new LambdaQueryWrapperX<EqpStatusRelationDO>()
                .eqIfPresent(EqpStatusRelationDO::getStatusModelId, reqVO.getStatusModelId())
                .eqIfPresent(EqpStatusRelationDO::getEqpId, reqVO.getEqpId())
                .likeIfPresent(EqpStatusRelationDO::getEqpName, reqVO.getEqpName())
                .orderByDesc(EqpStatusRelationDO::getId));
    }

    @Delete("delete from system_eqp_status_relation where status_model_id = #{statusModelId}")
    void deleteByStatusModelId(Long statusModelId);
}
