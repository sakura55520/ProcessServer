package com.cczn.pms.module.bpm.convert.bpmprocessdefinitionmodulerelation;

import java.util.*;

import com.cczn.pms.framework.common.pojo.PageResult;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import com.cczn.pms.module.bpm.controller.admin.bpmprocessdefinitionmodulerelation.vo.*;
import com.cczn.pms.module.bpm.dal.dataobject.bpmprocessdefinitionmodulerelation.BpmProcessDefinitionModuleRelationDO;

/**
 * 流程定义 和设备（腔室）关联 Convert
 *
 * @author 管理员
 */
@Mapper
public interface BpmProcessDefinitionModuleRelationConvert {

    BpmProcessDefinitionModuleRelationConvert INSTANCE = Mappers.getMapper(BpmProcessDefinitionModuleRelationConvert.class);

    BpmProcessDefinitionModuleRelationDO convert(BpmProcessDefinitionModuleRelationCreateReqVO bean);

    BpmProcessDefinitionModuleRelationDO convert(BpmProcessDefinitionModuleRelationUpdateReqVO bean);

    BpmProcessDefinitionModuleRelationRespVO convert(BpmProcessDefinitionModuleRelationDO bean);

    List<BpmProcessDefinitionModuleRelationRespVO> convertList(List<BpmProcessDefinitionModuleRelationDO> list);

    PageResult<BpmProcessDefinitionModuleRelationRespVO> convertPage(PageResult<BpmProcessDefinitionModuleRelationDO> page);

    List<BpmProcessDefinitionModuleRelationExcelVO> convertList02(List<BpmProcessDefinitionModuleRelationDO> list);

}
