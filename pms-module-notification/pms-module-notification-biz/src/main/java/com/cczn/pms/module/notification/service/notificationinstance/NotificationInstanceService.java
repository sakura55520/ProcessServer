package com.cczn.pms.module.notification.service.notificationinstance;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.notification.controller.admin.notificationinstance.vo.*;
import com.cczn.pms.module.notification.dal.dataobject.notificationinstance.NotificationInstanceDO;
import com.cczn.pms.module.notification.dal.dataobject.notificationtemplate.NotificationTemplateDO;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import javax.validation.Valid;

/**
 * 消息实例 Service 接口
 *
 * @author 管理员
 */
public interface NotificationInstanceService {

//    /**
//     * 创建消息实例
//     *
//     * @param createReqVO 创建信息
//     * @return 编号
//     */
//    Long createInstance(@Valid NotificationInstanceCreateReqVO createReqVO);

    /**
     * 更新消息实例
     *
     * @param updateReqVO 更新信息
     */
    void updateInstance(@Valid NotificationInstanceUpdateReqVO updateReqVO);

    /**
     * 删除消息实例
     *
     * @param id 编号
     */
    void deleteInstance(Long id);

    /**
     * 获得消息实例
     *
     * @param id 编号
     * @return 消息实例
     */
    NotificationInstanceRespVO getInstance(Long id);

    /**
     * 获得消息实例列表
     *
     * @param ids 编号
     * @return 消息实例列表
     */
    List<NotificationInstanceDO> getInstanceList(Collection<Long> ids);

    /**
     * 获得消息实例分页
     *
     * @param pageReqVO 分页查询
     * @return 消息实例分页
     */
    PageResult<NotificationInstanceRespVO> getInstancePage(NotificationInstancePageReqVO pageReqVO);

    /**
     * 获得消息实例列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 消息实例列表
     */
    List<NotificationInstanceDO> getInstanceList(NotificationInstanceExportReqVO exportReqVO);


    /**
     * 通过模版，创建通知实例
     *
     * @param templateDO 目标模版
     * @param params 通知参数
     * @return 返回创建好的通知实例
     */

    NotificationInstanceDO createInstance(NotificationTemplateDO templateDO, Map<String,
                Object> params);

    void ackInstance(Long loginUserId, NotificationInstanceAckReqVO updateReqVO);
}
