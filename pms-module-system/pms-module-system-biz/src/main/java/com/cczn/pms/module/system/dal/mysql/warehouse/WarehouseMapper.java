package com.cczn.pms.module.system.dal.mysql.warehouse;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.module.system.dal.dataobject.eqp.EqpModuleDO;
import com.cczn.pms.module.system.dal.dataobject.user.AdminUserDO;
import com.cczn.pms.module.system.dal.dataobject.warehouse.WarehouseDO;
import java.util.List;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface WarehouseMapper extends BaseMapperX<WarehouseDO> {

  @Delete("DELETE FROM system_warehouse_tree WHERE id = #{id}")
  int deleteRecord(Long id);

  default List<WarehouseDO> selectListByIdAndParentId(Long id) {
    LambdaQueryWrapper<WarehouseDO> queryWrapper = new LambdaQueryWrapper<>();
    queryWrapper.eq(WarehouseDO::getId, id).or().eq(WarehouseDO::getParentId, id);
    return selectList(queryWrapper);
  }

  default List<WarehouseDO> selectListByParentIds(List<Long> parentIds) {
    LambdaQueryWrapper<WarehouseDO> queryWrapper = new LambdaQueryWrapper<>();
    queryWrapper.in(WarehouseDO::getParentId, parentIds);
    return selectList(queryWrapper);
  }

}
