package com.cczn.pms.module.bpm.dal.mysql.devicemaintanenceformextra;

import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.module.bpm.dal.dataobject.devicemaintanenceformextra.DeviceMaintanenceFormExtraDO;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;

/**
 * 保养明细导出 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface DeviceMaintanenceFormExtraMapper extends BaseMapperX<DeviceMaintanenceFormExtraDO> {

    @Delete("delete from bpm_device_maintanence_form_extra where relation_id = #{maintanenceId}")
    void deleteByMaintanenceDOId(Long maintanenceId);
}
