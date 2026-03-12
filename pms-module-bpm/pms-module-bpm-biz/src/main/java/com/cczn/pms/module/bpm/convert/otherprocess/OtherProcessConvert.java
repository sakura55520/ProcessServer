package com.cczn.pms.module.bpm.convert.otherprocess;

import java.util.*;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.cczn.pms.framework.common.pojo.PageResult;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import com.cczn.pms.module.bpm.controller.admin.otherprocess.vo.*;
import com.cczn.pms.module.bpm.dal.dataobject.otherprocess.OtherProcessDO;

/**
 * 其他流程 Convert
 *
 * @author 管理员
 */
@Mapper
public interface OtherProcessConvert {

    OtherProcessConvert INSTANCE = Mappers.getMapper(OtherProcessConvert.class);

    OtherProcessDO convert(OtherProcessCreateReqVO bean);

    OtherProcessDO convert(OtherProcessUpdateReqVO bean);

    OtherProcessRespVO convert(OtherProcessDO bean);

    List<OtherProcessRespVO> convertList(List<OtherProcessDO> list);

    List<OtherRespVO> convertList01(List<OtherProcessDO> list);

    PageResult<OtherProcessRespVO> convertPage(PageResult<OtherProcessDO> page);

    List<OtherProcessExcelVO> convertList02(List<OtherProcessDO> list);

    default PageResult<OtherRespVO> convertPage2(IPage<OtherProcessDO> page) {
        PageResult<OtherRespVO> res = new PageResult<>();
        res.setTotal(page.getTotal());
        res.setList(convertList01(page.getRecords()));
        return res;
    }
}
