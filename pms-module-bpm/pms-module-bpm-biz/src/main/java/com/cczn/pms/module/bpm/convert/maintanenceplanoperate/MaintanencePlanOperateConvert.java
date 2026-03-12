package com.cczn.pms.module.bpm.convert.maintanenceplanoperate;

import java.util.*;

import com.cczn.pms.framework.common.pojo.PageResult;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import com.cczn.pms.module.bpm.controller.admin.maintanenceplanoperate.vo.*;
import com.cczn.pms.module.bpm.dal.dataobject.maintanenceplanoperate.MaintanencePlanOperateDO;

/**
 * 保养计划历史操作 Convert
 *
 * @author 管理员
 */
@Mapper
public interface MaintanencePlanOperateConvert {

    MaintanencePlanOperateConvert INSTANCE = Mappers.getMapper(MaintanencePlanOperateConvert.class);

    MaintanencePlanOperateDO convert(MaintanencePlanOperateCreateReqVO bean);

    MaintanencePlanOperateDO convert(MaintanencePlanOperateUpdateReqVO bean);

    MaintanencePlanOperateRespVO convert(MaintanencePlanOperateDO bean);

    List<MaintanencePlanOperateRespVO> convertList(List<MaintanencePlanOperateDO> list);

    PageResult<MaintanencePlanOperateRespVO> convertPage(PageResult<MaintanencePlanOperateDO> page);

    List<MaintanencePlanOperateExcelVO> convertList02(List<MaintanencePlanOperateDO> list);

}
