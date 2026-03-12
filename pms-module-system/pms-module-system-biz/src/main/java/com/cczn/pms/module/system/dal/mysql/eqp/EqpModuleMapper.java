package com.cczn.pms.module.system.dal.mysql.eqp;

import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.module.system.dal.dataobject.eqp.EqpModuleDO;
import java.util.Collection;
import java.util.List;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface EqpModuleMapper extends BaseMapperX<EqpModuleDO> {

  default List<EqpModuleDO> selectListByEqpId(@Param("eqpId") Long eqpId) {
    return selectList(new LambdaQueryWrapperX<EqpModuleDO>().eq(EqpModuleDO::getEqpId, eqpId));
    //return selectList(EqpModuleDO::getEqpId, eqpId);
  }

  default List<EqpModuleDO> selectListByEqpIds(@Param("eqpIds") Collection<Long> eqpIds) {
    return selectList(new LambdaQueryWrapperX<EqpModuleDO>().in(EqpModuleDO::getEqpId, eqpIds));
    //return selectList(new LambdaQueryWrapperX<EqpModuleDO>().inIfPresent(EqpModuleDO::getEqpId, eqpIds));
  }

  @Delete("DELETE FROM system_eqp_module WHERE id = #{id}")
  int deleteRecord(Long id);

  @Delete("UPDATE  bpm_model_module_relation set deleted = 1 WHERE eqp_id = #{id} and deleted = 0")
  void deleteModelModuleRelationRecord(Long id);

}
