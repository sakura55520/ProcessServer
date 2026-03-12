package com.cczn.pms.module.system.dal.mysql.factory;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.module.system.dal.dataobject.factory.FactoryDO;
import com.cczn.pms.module.system.dal.dataobject.warehouse.WarehouseDO;
import java.util.List;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface FactoryMapper extends BaseMapperX<FactoryDO> {

  @Delete("DELETE FROM system_factory_tree WHERE id=#{id}")
  int deleteRecord(Long id);

  default List<FactoryDO> selectListByIdAndParentId(Long id) {
    LambdaQueryWrapper<FactoryDO> queryWrapper = new LambdaQueryWrapper<>();
    queryWrapper.eq(FactoryDO::getId, id).or().eq(FactoryDO::getParentId, id);
    return selectList(queryWrapper);
  }

  default List<FactoryDO> selectListByParentIds(List<Long> parentIds) {
    LambdaQueryWrapper<FactoryDO> queryWrapper = new LambdaQueryWrapper<>();
    queryWrapper.in(FactoryDO::getParentId, parentIds);
    return selectList(queryWrapper);
  }

}
