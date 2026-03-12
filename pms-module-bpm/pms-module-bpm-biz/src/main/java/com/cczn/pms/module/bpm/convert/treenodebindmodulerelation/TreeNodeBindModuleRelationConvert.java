package com.cczn.pms.module.bpm.convert.treenodebindmodulerelation;

import java.util.*;

import com.cczn.pms.framework.common.pojo.PageResult;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import com.cczn.pms.module.bpm.controller.admin.treenodebindmodulerelation.vo.*;
import com.cczn.pms.module.bpm.dal.dataobject.treenodebindmodulerelation.TreeNodeBindModuleRelationDO;

/**
 * 流程定义 和设备（腔室）关联 Convert
 *
 * @author 管理员
 */
@Mapper
public interface TreeNodeBindModuleRelationConvert {

    TreeNodeBindModuleRelationConvert INSTANCE = Mappers.getMapper(TreeNodeBindModuleRelationConvert.class);

    TreeNodeBindModuleRelationDO convert(TreeNodeBindModuleRelationCreateReqVO bean);

    TreeNodeBindModuleRelationDO convert(TreeNodeBindModuleRelationUpdateReqVO bean);

    TreeNodeBindModuleRelationRespVO convert(TreeNodeBindModuleRelationDO bean);

    List<TreeNodeBindModuleRelationRespVO> convertList(List<TreeNodeBindModuleRelationDO> list);

    PageResult<TreeNodeBindModuleRelationRespVO> convertPage(PageResult<TreeNodeBindModuleRelationDO> page);

    List<TreeNodeBindModuleRelationExcelVO> convertList02(List<TreeNodeBindModuleRelationDO> list);

}
