package com.cczn.pms.module.bpm.convert.treenodebind;

import java.util.*;

import com.cczn.pms.framework.common.pojo.PageResult;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import com.cczn.pms.module.bpm.controller.admin.treenodebind.vo.*;
import com.cczn.pms.module.bpm.dal.dataobject.treenodebind.TreeNodeBindDO;

/**
 * Bpm 流程定义的拓展 Convert
 *
 * @author 管理员
 */
@Mapper
public interface TreeNodeBindConvert {

    TreeNodeBindConvert INSTANCE = Mappers.getMapper(TreeNodeBindConvert.class);

    TreeNodeBindDO convert(TreeNodeBindCreateReqVO bean);

    TreeNodeBindDO convert(TreeNodeBindUpdateReqVO bean);

    TreeNodeBindRespVO convert(TreeNodeBindDO bean);

    List<TreeNodeBindRespVO> convertList(List<TreeNodeBindDO> list);

    PageResult<TreeNodeBindRespVO> convertPage(PageResult<TreeNodeBindDO> page);

    List<TreeNodeBindExcelVO> convertList02(List<TreeNodeBindDO> list);

}
