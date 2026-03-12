package com.cczn.pms.module.bpm.dal.mysql.devicerepairformextra;

import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.module.bpm.dal.dataobject.devicerepairformextra.DeviceRepairFormExtraDO;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Set;

/**
 * 维修单扩展关联字段 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface DeviceRepairFormExtraMapper extends BaseMapperX<DeviceRepairFormExtraDO> {


    default List<DeviceRepairFormExtraDO> selectList(Long repairId,
                                                     String mapKey) {
        return selectList(new LambdaQueryWrapperX<DeviceRepairFormExtraDO>()
                .eq(DeviceRepairFormExtraDO::getRelationId, repairId)
                .eqIfPresent(DeviceRepairFormExtraDO::getMappedKeyVal, mapKey)
                .orderByDesc(DeviceRepairFormExtraDO::getId));
    }

    default int deleteByKey(Long repairId,
                       String mapKey) {
        return delete(new LambdaQueryWrapperX<DeviceRepairFormExtraDO>()
                .eq(DeviceRepairFormExtraDO::getRelationId, repairId)
                .eq(DeviceRepairFormExtraDO::getMappedKeyVal, mapKey)
        );
    }

    @Delete("delete from bpm_device_repair_form_extra where relation_id = #{repairId}")
    void deleteByRepairDOId(Long repairId);


    default List<DeviceRepairFormExtraDO> getOutRepairJson(String key) {
        return selectList(new LambdaQueryWrapperX<DeviceRepairFormExtraDO>()
                .eq(DeviceRepairFormExtraDO::getMappedKeyVal, key)
                .select(DeviceRepairFormExtraDO::getRelationId, DeviceRepairFormExtraDO::getJsonVal)
                .orderByDesc(DeviceRepairFormExtraDO::getId));
    }

    /**
     * 根据工单id与清洗字段获取数据
     * @param relationId
     * @return
     */
    default List<DeviceRepairFormExtraDO> selectDataByRepairDOIdAndColumnList(Long relationId){
        return selectList(new LambdaQueryWrapperX<DeviceRepairFormExtraDO>()
                .eq(DeviceRepairFormExtraDO::getRelationId,relationId)
                .select(DeviceRepairFormExtraDO::getRelationId,
                        DeviceRepairFormExtraDO::getId,
                        DeviceRepairFormExtraDO::getJsonVal,
                        DeviceRepairFormExtraDO::getMappedKeyVal,
                        DeviceRepairFormExtraDO::getCharVal,
                        DeviceRepairFormExtraDO::getDateVal,
                        DeviceRepairFormExtraDO::getFloatVal,
                        DeviceRepairFormExtraDO::getIntVal,
                        DeviceRepairFormExtraDO::getKeyVal,
                        DeviceRepairFormExtraDO::getValType));
    }

    default DeviceRepairFormExtraDO getOutId(Long relationId) {
        return selectOne(new LambdaQueryWrapperX<DeviceRepairFormExtraDO>()
                .eq(DeviceRepairFormExtraDO::getRelationId, relationId)
                .eq(DeviceRepairFormExtraDO::getDisplayName,"出库单号")
                .select(DeviceRepairFormExtraDO::getRelationId, DeviceRepairFormExtraDO::getDisplayValue)
                .orderByDesc(DeviceRepairFormExtraDO::getId).last("limit 1"));
    }
}
