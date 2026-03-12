package com.cczn.pms.module.bpm.convert.bpmdevicerepair;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.bpm.controller.admin.bpmdevicecheck.vo.BpmDeviceCheckTableRespVO;
import com.cczn.pms.module.bpm.controller.admin.bpmdevicerepair.vo.*;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicecheck.BpmDeviceCheckDO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicerepair.BpmDeviceRepairDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * BPM 机器维修工作流 Convert
 *
 * @author 管理员
 */
@Mapper
public interface BpmDeviceRepairConvert {

    BpmDeviceRepairConvert INSTANCE = Mappers.getMapper(BpmDeviceRepairConvert.class);

    List<BpmDeviceRepairRespVO> convertList(List<BpmDeviceRepairDO> list);

    PageResult<BpmDeviceRepairRespVO> convertPage(PageResult<BpmDeviceRepairDO> page);

    default PageResult<BpmDeviceRepairRespVO> convertPage2(IPage<BpmDeviceRepairDO> page) {
        PageResult<BpmDeviceRepairRespVO> res = new PageResult<>();
        res.setTotal(page.getTotal());
        res.setList(convertList(page.getRecords()));
        return res;
    }

    List<BpmDeviceRepairExcelVO> convertList02(List<BpmDeviceRepairDO> list);

    BpmDeviceRepairRespVO convert(BpmDeviceRepairDO bean);

    BpmDeviceRepairPageReqVO convert(BpmDeviceRepairExportReqVO bean);

    BpmDeviceRepairTableRespVO.PropertyVO convert01(BpmDeviceRepairRespVO bean);

    BpmDeviceRepairDO convert(BpmDeviceRepairCreateReqVO reqVO);

    BpmDeviceRepairDO convert(BpmDeviceRepairUpdateReqVO reqVO);

}
