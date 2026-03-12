package com.cczn.pms.module.bpm.service.bpmdevicemaintanencemodulerelation;

import java.util.*;
import javax.validation.*;
import com.cczn.pms.module.bpm.controller.admin.bpmdevicemaintanencemodulerelation.vo.*;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicemaintanencemodulerelation.BpmDeviceMaintanenceModuleRelationDO;
import com.cczn.pms.framework.common.pojo.PageResult;

/**
 * 保养单和设备（腔室）关联 Service 接口
 *
 * @author 管理员
 */
public interface BpmDeviceMaintanenceModuleRelationService {

    /**
     * 创建保养单和设备（腔室）关联
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createDeviceMaintanenceModuleRelation(@Valid BpmDeviceMaintanenceModuleRelationCreateReqVO createReqVO);

    /**
     * 更新保养单和设备（腔室）关联
     *
     * @param updateReqVO 更新信息
     */
    void updateDeviceMaintanenceModuleRelation(@Valid BpmDeviceMaintanenceModuleRelationUpdateReqVO updateReqVO);

    /**
     * 删除保养单和设备（腔室）关联
     *
     * @param id 编号
     */
    void deleteDeviceMaintanenceModuleRelation(Long id);

    /**
     * 获得保养单和设备（腔室）关联
     *
     * @param id 编号
     * @return 保养单和设备（腔室）关联
     */
    BpmDeviceMaintanenceModuleRelationDO getDeviceMaintanenceModuleRelation(Long id);

    /**
     * 获得保养单和设备（腔室）关联列表
     *
     * @param ids 编号
     * @return 保养单和设备（腔室）关联列表
     */
    List<BpmDeviceMaintanenceModuleRelationDO> getDeviceMaintanenceModuleRelationList(Collection<Long> ids);

    /**
     * 获得保养单和设备（腔室）关联分页
     *
     * @param pageReqVO 分页查询
     * @return 保养单和设备（腔室）关联分页
     */
    PageResult<BpmDeviceMaintanenceModuleRelationDO> getDeviceMaintanenceModuleRelationPage(BpmDeviceMaintanenceModuleRelationPageReqVO pageReqVO);

    /**
     * 获得保养单和设备（腔室）关联列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 保养单和设备（腔室）关联列表
     */
    List<BpmDeviceMaintanenceModuleRelationDO> getDeviceMaintanenceModuleRelationList(BpmDeviceMaintanenceModuleRelationExportReqVO exportReqVO);

}
