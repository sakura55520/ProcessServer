package com.cczn.pms.module.system.dal.mysql.eqp;

import cn.hutool.core.collection.CollUtil;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.framework.tenant.core.aop.TenantIgnore;
import com.cczn.pms.module.system.controller.admin.eqp.vo.eqpInfo.EqpExportReqVo;
import com.cczn.pms.module.system.controller.admin.eqp.vo.eqpInfo.EqpPageReqVo;
import com.cczn.pms.module.system.controller.admin.eqp.vo.eqpInfo.EqpReqVo;
import com.cczn.pms.module.system.dal.dataobject.eqp.EqpDO;
import com.cczn.pms.module.system.dal.dataobject.eqp.ReportEqpStatusDO;
import com.github.yulichang.toolkit.JoinWrappers;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface EqpMapper extends BaseMapperX<EqpDO> {

  default PageResult<EqpDO> selectPage(EqpPageReqVo eqpPageReqVo) {
    MPJLambdaWrapper<EqpDO> wrapper = JoinWrappers.lambda(EqpDO.class);
    wrapper.likeIfAbsent(EqpDO::getEqpName, eqpPageReqVo.getEqpName())
            .leftJoin(ReportEqpStatusDO.class,ReportEqpStatusDO::getEqpId,EqpDO::getId)
            .likeIfAbsent(EqpDO::getEqpNumber,eqpPageReqVo.getEqpNumber())
            .orderByDesc(EqpDO::getId);
    if (CollUtil.isNotEmpty(eqpPageReqVo.getTreeId())){
      wrapper.in(EqpDO::getTreeId, eqpPageReqVo.getTreeId());
    }
    if (CollUtil.isNotEmpty(eqpPageReqVo.getStatus())){
      wrapper.in(ReportEqpStatusDO::getStatus, eqpPageReqVo.getStatus());
    }
    return selectPage(eqpPageReqVo,wrapper);
  }

  default EqpDO selectByReqVo(EqpReqVo eqpReqVo) {
    return selectOne(new LambdaQueryWrapperX<EqpDO>()
        .eqIfPresent(EqpDO::getId, eqpReqVo.getId())
        .eqIfPresent(EqpDO::getEqpNumber, eqpReqVo.getEqpNumber())
        .eqIfPresent(EqpDO::getDepartment, eqpReqVo.getDepartment())
        .orderByDesc(EqpDO::getId));
  }

//
//  @Select("SELECT * " +
//      "FROM system_eqp eqp " +
//      "LEFT JOIN system_eqp_module mod ON eqp.id = mod.eqp_id ")
//  List<EqpInfoVo> selectEqpInfoWithModules();

  @Delete("DELETE FROM system_eqp WHERE id = #{id}")
  int deleteRecord(Long id);

   default List<EqpDO> selectEqpList(EqpExportReqVo reqVO){
     return selectList(new LambdaQueryWrapperX<EqpDO>()
             .likeIfPresent(EqpDO::getEqpName, reqVO.getEqpName())
             .inIfPresent(EqpDO::getTreeId, reqVO.getTreeIds()));
   }

  default List<EqpDO> selectSimpleInfoList(EqpPageReqVo eqpPageReqVo) {
    MPJLambdaWrapper<EqpDO> wrapper = JoinWrappers.lambda(EqpDO.class);
    wrapper.likeIfAbsent(EqpDO::getEqpName, eqpPageReqVo.getEqpName())
            .leftJoin(ReportEqpStatusDO.class,ReportEqpStatusDO::getEqpId,EqpDO::getId)
            .likeIfAbsent(EqpDO::getEqpNumber,eqpPageReqVo.getEqpNumber())
            .select(EqpDO::getId,EqpDO::getEqpName,EqpDO::getProcess)
            .orderByDesc(EqpDO::getId);
    if (CollUtil.isNotEmpty(eqpPageReqVo.getTreeId())){
      wrapper.in(EqpDO::getTreeId, eqpPageReqVo.getTreeId());
    }
    if (CollUtil.isNotEmpty(eqpPageReqVo.getStatus())){
      wrapper.in(ReportEqpStatusDO::getStatus, eqpPageReqVo.getStatus());
    }
    return selectList(wrapper);
  }
}
