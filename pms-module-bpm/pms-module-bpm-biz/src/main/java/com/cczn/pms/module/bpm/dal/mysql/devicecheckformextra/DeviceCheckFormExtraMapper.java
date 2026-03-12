package com.cczn.pms.module.bpm.dal.mysql.devicecheckformextra;

import cn.hutool.core.date.LocalDateTimeUtil;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;
import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.module.bpm.dal.dataobject.devicecheckformextra.DeviceCheckFormExtraDO;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 维修单扩展关联字段 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface DeviceCheckFormExtraMapper extends BaseMapperX<DeviceCheckFormExtraDO> {

    @Delete("delete from bpm_device_check_form_extra where relation_id = #{checkId}")
    void deleteByCheckDOId(Long checkId);

    default List<DeviceCheckFormExtraDO> selectByDisplayNameAndEqpIdAndTime(String displayName,Integer checkType, Long eqpId, LocalDateTime time){
        return selectList(new LambdaQueryWrapperX<DeviceCheckFormExtraDO>()
                .select(BaseDO::getCreateTime,
                        DeviceCheckFormExtraDO::getDisplayName,
                        DeviceCheckFormExtraDO::getDisplayValue)
                .eq(DeviceCheckFormExtraDO::getDisplayName,displayName)
                .eq(DeviceCheckFormExtraDO::getCheckType,checkType)
                .eq(DeviceCheckFormExtraDO::getEqpId,eqpId)
                .ge(BaseDO::getCreateTime, LocalDateTimeUtil.beginOfDay(time))
                .le(BaseDO::getCreateTime,LocalDateTimeUtil.endOfDay(time))
                .orderByAsc(BaseDO::getCreateTime));
    }

    default List<DeviceCheckFormExtraDO> selectAbnormalList(){
        return selectList(new LambdaQueryWrapperX<DeviceCheckFormExtraDO>()
                .select(DeviceCheckFormExtraDO::getRelationId)
                .likeRight(DeviceCheckFormExtraDO::getDisplayValue,"异常"));
    }

    default List<DeviceCheckFormExtraDO> selectByRelationId(Long relationId){
        return selectList(new LambdaQueryWrapperX<DeviceCheckFormExtraDO>()
                .select(DeviceCheckFormExtraDO::getId)
                .eq(DeviceCheckFormExtraDO::getRelationId,relationId));
    }
}
