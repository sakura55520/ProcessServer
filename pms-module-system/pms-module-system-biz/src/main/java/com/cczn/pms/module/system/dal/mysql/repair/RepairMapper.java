package com.cczn.pms.module.system.dal.mysql.repair;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.module.system.controller.admin.repair.vo.repair.RepairPageReqVo;
import com.cczn.pms.module.system.controller.admin.repair.vo.repair.RepairPageRespVo;
import com.cczn.pms.module.system.controller.admin.repair.vo.repair.RepairReqVo;
import com.cczn.pms.module.system.controller.admin.repair.vo.repair.RepairVo;
import com.cczn.pms.module.system.controller.admin.user.vo.user.UserPageReqVO;
import com.cczn.pms.module.system.dal.dataobject.eqp.EqpDO;
import com.cczn.pms.module.system.dal.dataobject.repair.RepairDO;
import com.cczn.pms.module.system.dal.dataobject.sms.SmsChannelDO;
import com.cczn.pms.module.system.dal.dataobject.user.AdminUserDO;
import java.util.Collection;
import java.util.List;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface RepairMapper extends BaseMapperX<RepairDO> {

  default PageResult<RepairDO> selectPage(RepairPageReqVo repairPageReqVo) {
    return selectPage(repairPageReqVo, new LambdaQueryWrapperX<RepairDO>()
        .likeIfPresent(RepairDO::getRepairName, repairPageReqVo.getRepairName())
        .likeIfPresent(RepairDO::getRepairNumber, repairPageReqVo.getRepairNumber())
        .likeIfPresent(RepairDO::getRepairModel,repairPageReqVo.getRepairModel())
        .orderByDesc(RepairDO::getId));
  }

  default RepairDO selectByRepairReqpVo(RepairReqVo repairReqVo) {
    return selectOne(new LambdaQueryWrapperX<RepairDO>()
        .likeIfPresent(RepairDO::getRepairName, repairReqVo.getRepairName())
        .eqIfPresent(RepairDO::getRepairNumber, repairReqVo.getRepairNumber())
        .eqIfPresent(RepairDO::getId, repairReqVo.getId())
        .orderByDesc(RepairDO::getId));
  }

  @Delete("DELETE FROM system_repair WHERE id=#{id}")
  int deleteRecord(Long id);

  default List<RepairDO> selectRepairList(RepairReqVo reqVO){
    return selectList(new LambdaQueryWrapperX<RepairDO>()
            .likeIfPresent(RepairDO::getRepairName, reqVO.getRepairName())
            .likeIfPresent(RepairDO::getRepairNumber, reqVO.getRepairNumber()));
  }
  default List<RepairDO> selectByRepairNumber(String repairNumber){
    return selectList(new LambdaQueryWrapperX<RepairDO>().eq(RepairDO::getRepairNumber,repairNumber));
  }
  default RepairDO selectByRepairNumberOne(String repairNumber){
    return selectOne(new LambdaQueryWrapperX<RepairDO>().eq(RepairDO::getRepairNumber,repairNumber)
            .orderByDesc(RepairDO::getId).last("limit 1"));
  }
}
