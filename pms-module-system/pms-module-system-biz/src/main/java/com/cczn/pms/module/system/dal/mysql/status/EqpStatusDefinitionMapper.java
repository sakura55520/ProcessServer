package com.cczn.pms.module.system.dal.mysql.status;

import java.util.*;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.module.system.controller.admin.status.vo.EqpStatusDefinitionBaseVO;
import com.cczn.pms.module.system.dal.dataobject.status.EqpStatusDefinitionDO;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;

/**
 * 设备状态模型状态定义 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface EqpStatusDefinitionMapper extends BaseMapperX<EqpStatusDefinitionDO> {


    default List<EqpStatusDefinitionDO> selectList(EqpStatusDefinitionBaseVO reqVO) {
        return selectList(new LambdaQueryWrapperX<EqpStatusDefinitionDO>()
                .eqIfPresent(EqpStatusDefinitionDO::getStatusModelId, reqVO.getStatusModelId())
                .likeIfPresent(EqpStatusDefinitionDO::getStatusName, reqVO.getStatusName())
                .eqIfPresent(EqpStatusDefinitionDO::getLogic, reqVO.getLogic())
                .eqIfPresent(EqpStatusDefinitionDO::getColor, reqVO.getColor())
                .orderByAsc(EqpStatusDefinitionDO::getId));
    }

    @Delete("delete from system_eqp_status_definition where status_model_id = #{statusModelId}")
    void deleteByStatusModelId(Long statusModelId);

    default EqpStatusDefinitionDO selectByModelIdAndName(Long statusModelId,String status) {
        return selectOne(new LambdaQueryWrapperX<EqpStatusDefinitionDO>()
                .eqIfPresent(EqpStatusDefinitionDO::getStatusModelId, statusModelId)
                .likeIfPresent(EqpStatusDefinitionDO::getStatusName, status)
                .last("limit 1")
                .orderByDesc(EqpStatusDefinitionDO::getId));
    }

    default EqpStatusDefinitionDO selectByModelIdAndLogic(Long statusModelId,String logic) {
        return selectOne(new LambdaQueryWrapperX<EqpStatusDefinitionDO>()
                .eqIfPresent(EqpStatusDefinitionDO::getStatusModelId, statusModelId)
                .likeIfPresent(EqpStatusDefinitionDO::getLogic, logic)
                .last("limit 1")
                .orderByDesc(EqpStatusDefinitionDO::getId));
    }
}
