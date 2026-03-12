package com.cczn.pms.module.system.dal.mysql.status;

import java.util.*;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.module.system.controller.admin.status.vo.EqpStatusMutexBaseVO;
import com.cczn.pms.module.system.dal.dataobject.status.EqpStatusMutexDO;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;

/**
 * 状态模型-互斥配置 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface EqpStatusMutexMapper extends BaseMapperX<EqpStatusMutexDO> {

    default List<EqpStatusMutexDO> selectList(EqpStatusMutexBaseVO reqVO) {
        return selectList(new LambdaQueryWrapperX<EqpStatusMutexDO>()
                .eqIfPresent(EqpStatusMutexDO::getStatusModelId, reqVO.getStatusModelId())
                .eqIfPresent(EqpStatusMutexDO::getStatusFromId, reqVO.getStatusFromId())
                .eqIfPresent(EqpStatusMutexDO::getStatusToId, reqVO.getStatusToId())
                .eqIfPresent(EqpStatusMutexDO::getStatusFromName, reqVO.getStatusFromName())
                .eqIfPresent(EqpStatusMutexDO::getStatusToName, reqVO.getStatusToName())
                .eqIfPresent(EqpStatusMutexDO::getEnabled, reqVO.getEnabled())
                .orderByDesc(EqpStatusMutexDO::getId));
    }

    @Delete("delete from system_eqp_status_mutex where status_model_id = #{statusModelId}")
    void deleteByStatusModelId(Long statusModelId);
}
