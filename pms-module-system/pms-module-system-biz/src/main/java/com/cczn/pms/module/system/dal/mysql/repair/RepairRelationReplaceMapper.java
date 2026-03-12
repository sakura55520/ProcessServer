package com.cczn.pms.module.system.dal.mysql.repair;

import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.module.system.dal.dataobject.repair.RepairRelationCategoryDO;
import com.cczn.pms.module.system.dal.dataobject.repair.RepairRelationModuleDO;
import com.cczn.pms.module.system.dal.dataobject.repair.RepairRelationReplaceDO;
import java.util.List;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface RepairRelationReplaceMapper extends BaseMapperX<RepairRelationReplaceDO> {

  default List<RepairRelationReplaceDO> selectListByRepairId(Long repairId) {
    return selectList(RepairRelationReplaceDO::getRepairId, repairId);
  }

  default void deleteByRepairId(Long repairId) {
    delete(new LambdaQueryWrapperX<RepairRelationReplaceDO>()
        .eq(RepairRelationReplaceDO::getRepairId, repairId));
  }

  @Delete("DELETE FROM system_repair_relation_replace WHERE repair_id=#{repairId}")
  int deleteRecordByRepairId(Long repairId);

}
