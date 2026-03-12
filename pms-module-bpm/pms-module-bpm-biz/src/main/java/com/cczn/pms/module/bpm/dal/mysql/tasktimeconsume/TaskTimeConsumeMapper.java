package com.cczn.pms.module.bpm.dal.mysql.tasktimeconsume;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.framework.tenant.core.aop.TenantIgnore;
import com.cczn.pms.module.bpm.dal.dataobject.tasktimeconsume.TaskTimeConsumeDO;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 报表——任务时间消耗 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface TaskTimeConsumeMapper extends BaseMapperX<TaskTimeConsumeDO> {

    @Delete("delete from bpm_task_time_consume where process_instance_id = #{processInstanceId}")
    void deleteByInstanceId(@Param("processInstanceId") String processInstanceId);

    @TenantIgnore
    default void deleteByTypeAndId(String type,Long relationId){
        delete(new LambdaQueryWrapper<TaskTimeConsumeDO>()
                .eq(TaskTimeConsumeDO::getType,type)
                .eq(TaskTimeConsumeDO::getRelationId,relationId));
    }
}
