package com.cczn.pms.module.bpm.convert.bpmdevicecheck;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.bpm.controller.admin.bpmdevicecheck.vo.*;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicecheck.BpmDeviceCheckDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * BPM 机器点检工作流 Convert
 *
 * @author 管理员
 */
@Mapper
public interface BpmDeviceCheckConvert {

    BpmDeviceCheckConvert INSTANCE = Mappers.getMapper(BpmDeviceCheckConvert.class);

    BpmDeviceCheckDO convert(BpmDeviceCheckCreateReqVO bean);

    BpmDeviceCheckDO convert(BpmDeviceCheckUpdateReqVO bean);

    BpmDeviceCheckRespVO convert(BpmDeviceCheckDO bean);

    BpmDeviceCheckPageReqVO convert(BpmDeviceCheckExportReqVO bean);

    BpmDeviceCheckTableRespVO.PropertyVO convert(BpmDeviceCheckRespVO bean);

    List<BpmDeviceCheckRespVO> convertList(List<BpmDeviceCheckDO> list);

    PageResult<BpmDeviceCheckRespVO> convertPage(PageResult<BpmDeviceCheckDO> page);

    PageResult<BpmDeviceCheckTableRespVO> convertPage01(PageResult<BpmDeviceCheckDO> page);

    List<BpmDeviceCheckExcelVO> convertList02(List<BpmDeviceCheckDO> list);

    default PageResult<BpmDeviceCheckRespVO> convertPage2(IPage<BpmDeviceCheckDO> page) {
        PageResult<BpmDeviceCheckRespVO> res = new PageResult<>();
        res.setTotal(page.getTotal());
        res.setList(convertList(page.getRecords()));
        return res;
    }

}
