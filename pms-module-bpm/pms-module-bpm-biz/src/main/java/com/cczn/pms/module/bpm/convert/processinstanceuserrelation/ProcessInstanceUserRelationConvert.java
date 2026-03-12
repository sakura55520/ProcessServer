package com.cczn.pms.module.bpm.convert.processinstanceuserrelation;

import java.util.*;

import com.cczn.pms.framework.common.pojo.PageResult;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import com.cczn.pms.module.bpm.controller.admin.processinstanceuserrelation.vo.*;
import com.cczn.pms.module.bpm.dal.dataobject.processinstanceuserrelation.ProcessInstanceUserRelationDO;

/**
 * 流程实例 和 处理人员人员 关联表， 工单关联的所有人 都能看到，无论是已经是审批过还是没有审批过 Convert
 *
 * @author 管理员
 */
@Mapper
public interface ProcessInstanceUserRelationConvert {

    ProcessInstanceUserRelationConvert INSTANCE = Mappers.getMapper(ProcessInstanceUserRelationConvert.class);

    ProcessInstanceUserRelationDO convert(ProcessInstanceUserRelationCreateReqVO bean);

    ProcessInstanceUserRelationDO convert(ProcessInstanceUserRelationUpdateReqVO bean);

    ProcessInstanceUserRelationRespVO convert(ProcessInstanceUserRelationDO bean);

    List<ProcessInstanceUserRelationRespVO> convertList(List<ProcessInstanceUserRelationDO> list);

    PageResult<ProcessInstanceUserRelationRespVO> convertPage(PageResult<ProcessInstanceUserRelationDO> page);

    List<ProcessInstanceUserRelationExcelVO> convertList02(List<ProcessInstanceUserRelationDO> list);

}
