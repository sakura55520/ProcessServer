package com.cczn.pms.module.bpm.convert.maintanenceplanbpminstance;

import java.util.*;

import com.cczn.pms.framework.common.pojo.PageResult;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import com.cczn.pms.module.bpm.controller.admin.maintanenceplanbpminstance.vo.*;
import com.cczn.pms.module.bpm.dal.dataobject.maintanenceplanbpminstance.MaintanencePlanBpmInstanceDO;

/**
 * 保养计划-流程实例关联 Convert
 *
 * @author 管理员
 */
@Mapper
public interface MaintanencePlanBpmInstanceConvert {

    MaintanencePlanBpmInstanceConvert INSTANCE = Mappers.getMapper(MaintanencePlanBpmInstanceConvert.class);

    MaintanencePlanBpmInstanceDO convert(MaintanencePlanBpmInstanceCreateReqVO bean);

    MaintanencePlanBpmInstanceDO convert(MaintanencePlanBpmInstanceUpdateReqVO bean);

    MaintanencePlanBpmInstanceRespVO convert(MaintanencePlanBpmInstanceDO bean);

    List<MaintanencePlanBpmInstanceRespVO> convertList(List<MaintanencePlanBpmInstanceDO> list);

    PageResult<MaintanencePlanBpmInstanceRespVO> convertPage(PageResult<MaintanencePlanBpmInstanceDO> page);

    List<MaintanencePlanBpmInstanceExcelVO> convertList02(List<MaintanencePlanBpmInstanceDO> list);

}
