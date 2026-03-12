package com.cczn.pms.module.bpm.convert.definition;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.bpm.controller.admin.definition.vo.form.BpmFormCreateReqVO;
import com.cczn.pms.module.bpm.controller.admin.definition.vo.form.BpmFormRespVO;
import com.cczn.pms.module.bpm.controller.admin.definition.vo.form.BpmFormSimpleRespVO;
import com.cczn.pms.module.bpm.controller.admin.definition.vo.form.BpmFormUpdateReqVO;
import com.cczn.pms.module.bpm.dal.dataobject.definition.BpmFormDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 动态表单 Convert
 *
 * @author PMS
 */
@Mapper
public interface BpmFormConvert {

    BpmFormConvert INSTANCE = Mappers.getMapper(BpmFormConvert.class);

    BpmFormDO convert(BpmFormCreateReqVO bean);

    BpmFormDO convert(BpmFormUpdateReqVO bean);

    BpmFormRespVO convert(BpmFormDO bean);

    List<BpmFormSimpleRespVO> convertList2(List<BpmFormDO> list);

    PageResult<BpmFormRespVO> convertPage(PageResult<BpmFormDO> page);

}
