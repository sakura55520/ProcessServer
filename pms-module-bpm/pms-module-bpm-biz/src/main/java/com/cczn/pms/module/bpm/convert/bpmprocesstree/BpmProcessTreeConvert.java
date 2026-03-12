package com.cczn.pms.module.bpm.convert.bpmprocesstree;

import java.util.*;

import com.cczn.pms.framework.common.pojo.PageResult;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import com.cczn.pms.module.bpm.controller.admin.bpmprocesstree.vo.*;
import com.cczn.pms.module.bpm.dal.dataobject.bpmprocesstree.BpmProcessTreeDO;

/**
 * 过程分类树 Convert
 *
 * @author 管理员
 */
@Mapper
public interface BpmProcessTreeConvert {

    BpmProcessTreeConvert INSTANCE = Mappers.getMapper(BpmProcessTreeConvert.class);

    BpmProcessTreeDO convert(BpmProcessTreeCreateReqVO bean);

    BpmProcessTreeDO convert(BpmProcessTreeUpdateReqVO bean);

    BpmProcessTreeRespVO convert(BpmProcessTreeDO bean);

    List<BpmProcessTreeRespVO> convertList(List<BpmProcessTreeDO> list);

    PageResult<BpmProcessTreeRespVO> convertPage(PageResult<BpmProcessTreeDO> page);

    List<BpmProcessTreeExcelVO> convertList02(List<BpmProcessTreeDO> list);

}
