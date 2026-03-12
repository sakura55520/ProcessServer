package com.cczn.pms.module.bpm.convert.bpmdevicemaintanence;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.bpm.controller.admin.bpmdevicemaintanence.vo.*;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicemaintanence.BpmDeviceMaintanenceDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * BPM 机器保养工作流 Convert
 *
 * @author 管理员
 */
@Mapper
public interface BpmDeviceMaintanenceConvert {

    BpmDeviceMaintanenceConvert INSTANCE = Mappers.getMapper(BpmDeviceMaintanenceConvert.class);

    BpmDeviceMaintanenceDO convert(BpmDeviceMaintanenceCreateReqVO bean);

    BpmDeviceMaintanenceDO convert(BpmDeviceMaintanenceUpdateReqVO bean);

    BpmDeviceMaintanenceRespVO convert(BpmDeviceMaintanenceDO bean);

    BpmDeviceMaintanenceTableRespVO.PropertyVO convert(BpmDeviceMaintanenceRespVO bean);

    BpmDeviceMaintanencePageReqVO convert(BpmDeviceMaintanenceExportReqVO bean);

    List<BpmDeviceMaintanenceRespVO> convertList(List<BpmDeviceMaintanenceDO> list);

    PageResult<BpmDeviceMaintanenceRespVO> convertPage(PageResult<BpmDeviceMaintanenceDO> page);

    PageResult<BpmDeviceMaintanenceTableRespVO> convertPage01(PageResult<BpmDeviceMaintanenceDO> page);

    List<BpmDeviceMaintanenceExcelVO> convertList02(List<BpmDeviceMaintanenceDO> list);

    default PageResult<BpmDeviceMaintanenceRespVO> convertPage2(IPage<BpmDeviceMaintanenceDO> page) {
        PageResult<BpmDeviceMaintanenceRespVO> res = new PageResult<>();
        res.setTotal(page.getTotal());
        res.setList(convertList(page.getRecords()));
        return res;
    }

}
