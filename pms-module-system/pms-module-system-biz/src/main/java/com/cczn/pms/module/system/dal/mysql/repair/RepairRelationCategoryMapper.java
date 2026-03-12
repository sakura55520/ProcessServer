package com.cczn.pms.module.system.dal.mysql.repair;

import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.module.system.dal.dataobject.repair.RepairDO;
import com.cczn.pms.module.system.dal.dataobject.repair.RepairRelationCategoryDO;
import com.cczn.pms.module.system.dal.dataobject.repair.RepairRelationModuleDO;
import java.util.List;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface RepairRelationCategoryMapper extends BaseMapperX<RepairRelationCategoryDO> {

  default List<RepairRelationCategoryDO> selectListByRepairId(Long repairId) {
    return selectList(RepairRelationCategoryDO::getRepairId, repairId);
  }

  default void deleteByRepairId(Long repairId) {
    delete(new LambdaQueryWrapperX<RepairRelationCategoryDO>()
        .eq(RepairRelationCategoryDO::getRepairId, repairId));
  }

  @Delete("DELETE FROM system_repair_relation_category WHERE repair_id=#{repairId}")
  int deleteRecordByRepairId(Long repairId);

}
