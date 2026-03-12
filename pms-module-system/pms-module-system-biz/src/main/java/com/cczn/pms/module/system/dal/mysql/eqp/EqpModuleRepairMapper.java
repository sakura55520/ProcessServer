package com.cczn.pms.module.system.dal.mysql.eqp;

import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.module.system.dal.dataobject.eqp.ModuleRepairDO;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface EqpModuleRepairMapper extends BaseMapperX<ModuleRepairDO> {

    @Delete("delete from system_eqp_module_repair where eqp_module_id = #{eqpModuleId}")
    void deleteByModuleId(@Param("eqpModuleId") Long eqpModuleId);

    default List<ModuleRepairDO> selectByModuleId(Long eqpModuleId){
        return selectList(new LambdaQueryWrapperX<ModuleRepairDO>().eq(ModuleRepairDO::getEqpModuleId,eqpModuleId));
    }

    default List<ModuleRepairDO> selectByModuleIds(List<Long> eqpModuleIds){
        return selectList(new LambdaQueryWrapperX<ModuleRepairDO>().in(ModuleRepairDO::getEqpModuleId,eqpModuleIds));
    }
}
