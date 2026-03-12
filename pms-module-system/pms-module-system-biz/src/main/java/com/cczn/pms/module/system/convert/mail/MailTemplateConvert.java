package com.cczn.pms.module.system.convert.mail;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.system.controller.admin.mail.vo.template.MailTemplateCreateReqVO;
import com.cczn.pms.module.system.controller.admin.mail.vo.template.MailTemplateRespVO;
import com.cczn.pms.module.system.controller.admin.mail.vo.template.MailTemplateSimpleRespVO;
import com.cczn.pms.module.system.controller.admin.mail.vo.template.MailTemplateUpdateReqVO;
import com.cczn.pms.module.system.dal.dataobject.mail.MailTemplateDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface MailTemplateConvert {

    MailTemplateConvert INSTANCE = Mappers.getMapper(MailTemplateConvert.class);

    MailTemplateDO convert(MailTemplateUpdateReqVO bean);

    MailTemplateDO convert(MailTemplateCreateReqVO bean);

    MailTemplateRespVO convert(MailTemplateDO bean);

    PageResult<MailTemplateRespVO> convertPage(PageResult<MailTemplateDO> pageResult);

    List<MailTemplateSimpleRespVO> convertList02(List<MailTemplateDO> list);

}
