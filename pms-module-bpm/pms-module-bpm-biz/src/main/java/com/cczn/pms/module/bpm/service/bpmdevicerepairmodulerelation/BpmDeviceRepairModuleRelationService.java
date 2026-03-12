package com.cczn.pms.module.bpm.service.bpmdevicerepairmodulerelation;

import java.util.*;
import javax.validation.*;
import com.cczn.pms.module.bpm.controller.admin.bpmdevicerepairmodulerelation.vo.*;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicerepairmodulerelation.BpmDeviceRepairModuleRelationDO;
import com.cczn.pms.framework.common.pojo.PageResult;

/**
 * 维修单和设备（腔室）关联 Service 接口
 *
 * @author 管理员
 */
public interface BpmDeviceRepairModuleRelationService {

    /**
     * 创建维修单和设备（腔室）关联
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createDeviceRepairModuleRelation(@Valid BpmDeviceRepairModuleRelationCreateReqVO createReqVO);

    /**
     * 更新维修单和设备（腔室）关联
     *
     * @param updateReqVO 更新信息
     */
    void updateDeviceRepairModuleRelation(@Valid BpmDeviceRepairModuleRelationUpdateReqVO updateReqVO);

    /**
     * 删除维修单和设备（腔室）关联
     *
     * @param id 编号
     */
    void deleteDeviceRepairModuleRelation(Long id);

    /**
     * 获得维修单和设备（腔室）关联
     *
     * @param id 编号
     * @return 维修单和设备（腔室）关联
     */
    BpmDeviceRepairModuleRelationDO getDeviceRepairModuleRelation(Long id);

    /**
     * 获得维修单和设备（腔室）关联列表
     *
     * @param ids 编号
     * @return 维修单和设备（腔室）关联列表
     */
    List<BpmDeviceRepairModuleRelationDO> getDeviceRepairModuleRelationList(Collection<Long> ids);

    /**
     * 获得维修单和设备（腔室）关联分页
     *
     * @param pageReqVO 分页查询
     * @return 维修单和设备（腔室）关联分页
     */
    PageResult<BpmDeviceRepairModuleRelationDO> getDeviceRepairModuleRelationPage(BpmDeviceRepairModuleRelationPageReqVO pageReqVO);

    /**
     * 获得维修单和设备（腔室）关联列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 维修单和设备（腔室）关联列表
     */
    List<BpmDeviceRepairModuleRelationDO> getDeviceRepairModuleRelationList(BpmDeviceRepairModuleRelationExportReqVO exportReqVO);

}
