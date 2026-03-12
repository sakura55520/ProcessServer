package com.cczn.pms.module.bpm.convert.tasktimeconsume;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

/**
 * 报表——任务时间消耗 Convert
 *
 * @author 管理员
 */
@Mapper
public interface TaskTimeConsumeConvert {

    TaskTimeConsumeConvert INSTANCE = Mappers.getMapper(TaskTimeConsumeConvert.class);


}
