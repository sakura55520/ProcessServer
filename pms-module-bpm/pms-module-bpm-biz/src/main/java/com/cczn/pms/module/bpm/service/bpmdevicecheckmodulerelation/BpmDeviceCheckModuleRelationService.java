package com.cczn.pms.module.bpm.service.bpmdevicecheckmodulerelation;

import java.util.*;
import javax.validation.*;
import com.cczn.pms.module.bpm.controller.admin.bpmdevicecheckmodulerelation.vo.*;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicecheckmodulerelation.BpmDeviceCheckModuleRelationDO;
import com.cczn.pms.framework.common.pojo.PageResult;

/**
 * 点检单和设备（腔室）关联 Service 接口
 *
 * @author 管理员
 */
public interface BpmDeviceCheckModuleRelationService {

    /**
     * 创建点检单和设备（腔室）关联
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createDeviceCheckModuleRelation(@Valid BpmDeviceCheckModuleRelationCreateReqVO createReqVO);

    /**
     * 更新点检单和设备（腔室）关联
     *
     * @param updateReqVO 更新信息
     */
    void updateDeviceCheckModuleRelation(@Valid BpmDeviceCheckModuleRelationUpdateReqVO updateReqVO);

    /**
     * 删除点检单和设备（腔室）关联
     *
     * @param id 编号
     */
    void deleteDeviceCheckModuleRelation(Long id);

    /**
     * 获得点检单和设备（腔室）关联
     *
     * @param id 编号
     * @return 点检单和设备（腔室）关联
     */
    BpmDeviceCheckModuleRelationDO getDeviceCheckModuleRelation(Long id);

    /**
     * 获得点检单和设备（腔室）关联列表
     *
     * @param ids 编号
     * @return 点检单和设备（腔室）关联列表
     */
    List<BpmDeviceCheckModuleRelationDO> getDeviceCheckModuleRelationList(Collection<Long> ids);

    /**
     * 获得点检单和设备（腔室）关联分页
     *
     * @param pageReqVO 分页查询
     * @return 点检单和设备（腔室）关联分页
     */
    PageResult<BpmDeviceCheckModuleRelationDO> getDeviceCheckModuleRelationPage(BpmDeviceCheckModuleRelationPageReqVO pageReqVO);

    /**
     * 获得点检单和设备（腔室）关联列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 点检单和设备（腔室）关联列表
     */
    List<BpmDeviceCheckModuleRelationDO> getDeviceCheckModuleRelationList(BpmDeviceCheckModuleRelationExportReqVO exportReqVO);

}
