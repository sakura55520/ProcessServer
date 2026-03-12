package com.cczn.pms.module.infra.convert.job;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.infra.controller.admin.job.vo.job.JobCreateReqVO;
import com.cczn.pms.module.infra.controller.admin.job.vo.job.JobExcelVO;
import com.cczn.pms.module.infra.controller.admin.job.vo.job.JobRespVO;
import com.cczn.pms.module.infra.controller.admin.job.vo.job.JobUpdateReqVO;
import com.cczn.pms.module.infra.dal.dataobject.job.JobDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 定时任务 Convert
 *
 * PMS
 */
@Mapper
public interface JobConvert {

    JobConvert INSTANCE = Mappers.getMapper(JobConvert.class);

    JobDO convert(JobCreateReqVO bean);

    JobDO convert(JobUpdateReqVO bean);

    JobRespVO convert(JobDO bean);

    List<JobRespVO> convertList(List<JobDO> list);

    PageResult<JobRespVO> convertPage(PageResult<JobDO> page);

    List<JobExcelVO> convertList02(List<JobDO> list);

}
