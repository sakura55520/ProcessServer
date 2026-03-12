package com.cczn.pms.module.system.service.status;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.system.controller.admin.status.vo.*;


import javax.validation.Valid;
import java.util.List;

/**
 * 设备状态模型 Service 接口
 *
 * @author 管理员
 */
public interface EqpStatusModelService {

    /**
     * 创建设备状态模型
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createEqpStatusModel(@Valid EqpStatusModelCreateReqVO createReqVO);

    /**
     * 更新设备状态模型
     *
     * @param updateReqVO 更新信息
     */
    void updateEqpStatusModel(@Valid EqpStatusModelUpdateReqVO updateReqVO);

    /**
     * 删除设备状态模型
     *
     * @param id 编号
     */
    void deleteEqpStatusModel(Long id);

    /**
     * 获得设备状态模型
     *
     * @param id 编号
     * @return 设备状态模型
     */
    EqpStatusModelRespVO getEqpStatusModel(Long id);



    /**
     * 获得设备状态模型分页
     *
     * @param pageReqVO 分页查询
     * @return 设备状态模型分页
     */
    PageResult<EqpStatusModelRespVO> getEqpStatusModelPage(EqpStatusModelPageReqVO pageReqVO);

    /**
     * 更新设备状态
     * @param eqpId
     * @param logic
     */
    Boolean changeStatus(Long eqpId,String logic);


    /**
     * 获取设备可变更的状态
     * @param eqpId
     * @return
     */
    List<EqpStatusDefinitionRespVO> getDefinition(Long eqpId);


    /**
     * 通过logic更新状态
     * @param eqpId
     * @param logic
     */
    Boolean changeStatusByLogic(Long eqpId, String logic);
}
