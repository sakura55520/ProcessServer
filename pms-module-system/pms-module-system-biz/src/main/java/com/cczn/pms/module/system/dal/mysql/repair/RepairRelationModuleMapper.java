package com.cczn.pms.module.system.dal.mysql.repair;

import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.module.system.dal.dataobject.dept.UserPostDO;
import com.cczn.pms.module.system.dal.dataobject.eqp.EqpModuleDO;
import com.cczn.pms.module.system.dal.dataobject.repair.RepairRelationCategoryDO;
import com.cczn.pms.module.system.dal.dataobject.repair.RepairRelationModuleDO;
import java.util.Collection;
import java.util.List;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface RepairRelationModuleMapper extends BaseMapperX<RepairRelationModuleDO> {

  default List<RepairRelationModuleDO> selectListByRepairId(Long repairId) {
    return selectList(RepairRelationModuleDO::getRepairId, repairId);
  }

  default void deleteByRepairId(Long repairId) {
    delete(new LambdaQueryWrapperX<RepairRelationModuleDO>()
        .eq(RepairRelationModuleDO::getRepairId, repairId));
  }

  @Delete("DELETE FROM system_repair_relation_module WHERE repair_id=#{repairId}")
  int deleteRecordByRepairId(Long repairId);

}
