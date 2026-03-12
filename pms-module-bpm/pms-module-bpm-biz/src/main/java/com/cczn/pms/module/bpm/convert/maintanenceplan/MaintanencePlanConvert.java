package com.cczn.pms.module.bpm.convert.maintanenceplan;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.bpm.controller.admin.maintanenceplan.vo.*;
import com.cczn.pms.module.bpm.dal.dataobject.maintanenceplan.MaintanencePlanApprovalVO;
import com.cczn.pms.module.bpm.dal.dataobject.maintanenceplan.MaintanencePlanDO;
import com.cczn.pms.module.bpm.dal.dataobject.maintanenceplan.MaintanencePlanEqpDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.time.LocalDateTime;
import java.util.List;

import static com.cczn.pms.module.bpm.service.bpmutilservice.BpmUtilServiceImpl.getDay;
import static com.cczn.pms.module.bpm.service.bpmutilservice.BpmUtilServiceImpl.getMonth;

/**
 * 保养计划 Convert
 *
 * @author 管理员
 */
@Mapper
public interface MaintanencePlanConvert {

    MaintanencePlanConvert INSTANCE = Mappers.getMapper(MaintanencePlanConvert.class);

    MaintanencePlanDO convert(MaintanencePlanCreateReqVO bean);

    MaintanencePlanDO convert(MaintanencePlanUpdateReqVO bean);

    MaintanencePlanRespVO convert(MaintanencePlanDO bean);

    MaintanencePlanExcelVO convert02(MaintanencePlanDO bean);

    MaintanencePlanDO convert03(MaintanencePlanApprovalVO bean);

    MaintanencePlanUpdateReqVO convert04(MaintanencePlanDO bean);


    List<MaintanencePlanRespVO> convertList(List<MaintanencePlanDO> list);

    List<MaintanencePlanSimpleVO> convertList01(List<MaintanencePlanDO> list);


    PageResult<MaintanencePlanRespVO> convertPage(PageResult<MaintanencePlanDO> page);

    List<MaintanencePlanExcelVO> convertList02(List<MaintanencePlanDO> list);

    default PageResult<MaintanencePlanEqpDO> convertPage2(IPage<MaintanencePlanEqpDO> page) {
        PageResult<MaintanencePlanEqpDO> res = new PageResult<>();
        res.setTotal(page.getTotal());
        res.setList(page.getRecords());
        return res;
    }

    default MaintanencePlanDO convertRow(MaintanencePlanExcelVO row,
                                         Long eqpId) {
        MaintanencePlanDO plan = new MaintanencePlanDO();

        plan.setEqpId(eqpId);
        plan.setEqpName(row.getEqpName());
        plan.setType(row.getType());
        plan.setBelong(row.getBelong());
        plan.setComment(row.getComment());
        plan.setPlanTime(row.getPlanTime());
        plan.setScheduleTime(row.getScheduleTime());

        if (plan.getScheduleTime() != null) {
            plan.setScheduleTime(getDay(plan.getScheduleTime()));
        }

        if (plan.getPlanTime() != null) {
            plan.setPlanTime(getMonth(plan.getPlanTime()));
        }
        return plan;
    }
}
