package com.cczn.pms.module.notification.service.notificationinstanceuserrelation;

import com.cczn.pms.module.notification.controller.admin.notificationinstanceuserrelation.vo.NotificationInstanceUserRelationAckReqVO;
import com.cczn.pms.module.notification.dal.dataobject.notificationinstance.NotificationInstanceDO;
import com.cczn.pms.module.notification.dal.dataobject.notificationinstanceuserrelation.NotificationInstanceUserRelationDO;
import com.cczn.pms.module.notification.dal.mysql.notificationinstance.NotificationInstanceMapper;
import com.cczn.pms.module.notification.dal.mysql.notificationinstanceuserrelation.NotificationInstanceUserRelationMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDateTime;
import javax.annotation.Resource;

import static com.cczn.pms.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.cczn.pms.module.notification.enums.ErrorCodeConstants.INSTANCE_USER_RELATION_NOT_EXISTS;
import static com.cczn.pms.module.notification.enums.ErrorCodeConstants.INSTANCE_USER_RELATION_NOT_SAME_USER;
import static com.cczn.pms.module.notification.enums.InstanceAckStatusWrapper.READED;

/**
 * 消息实例 和 接收人 关联 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
@Slf4j
public class NotificationInstanceUserRelationServiceImpl implements NotificationInstanceUserRelationService {


    @Resource
    private NotificationInstanceUserRelationMapper instanceUserRelationMapper;

    @Resource
    private NotificationInstanceMapper instanceMapper;


    private void validateInstanceUserRelationExists(Long id) {
        if (instanceUserRelationMapper.selectById(id) == null) {
            throw exception(INSTANCE_USER_RELATION_NOT_EXISTS);
        }
    }

    private void validateInstanceUserRelationUser(Long id, Long userId) {
        NotificationInstanceUserRelationDO userRelationDO =
                instanceUserRelationMapper.selectById(id);
        if (!userRelationDO.getUserId().equals(userId)) {
            throw exception(INSTANCE_USER_RELATION_NOT_SAME_USER);
        }
    }


    @Override
    public void ackInstanceUserRelation(Long loginUserId, NotificationInstanceUserRelationAckReqVO updateReqVO) {
        // 校验存在
        validateInstanceUserRelationExists(updateReqVO.getId());

        validateInstanceUserRelationUser(updateReqVO.getId(), loginUserId);

        NotificationInstanceUserRelationDO userRelationDO =
                instanceUserRelationMapper.selectById(updateReqVO.getId());

        if (READED.getId().equals(userRelationDO.getAckStatus())) {
            log.info("ACK 消息 {} {}失败 该消息已读", loginUserId, updateReqVO.getId());
            return;
        }
        userRelationDO.setAckStatus(READED.getId());
        userRelationDO.setAckTime(LocalDateTime.now());
        instanceUserRelationMapper.updateById(userRelationDO);

        NotificationInstanceDO instance =
                instanceMapper.selectById(userRelationDO.getNotificationInstanceId());
        if (instance == null || instance.getId() == null) {
            log.error("消息实例 {} 不存在，无法ack", userRelationDO.getNotificationInstanceId());
            return;
        }
        if (!READED.getId().equals(instance.getAckStatus())) {
            instance.setAckStatus(READED.getId());
            instance.setAckTime(LocalDateTime.now());
            instance.setAckUserId(loginUserId);
            instanceMapper.updateById(instance);
        }
    }

    @Override
    public void updateSendStatus(Long relationId, Integer status) {
        // 校验存在
        validateInstanceUserRelationExists(relationId);

        NotificationInstanceUserRelationDO userRelationDO =
                instanceUserRelationMapper.selectById(relationId);

        userRelationDO.setSendStatus(status);

        instanceUserRelationMapper.updateById(userRelationDO);
    }


//
//    @Override
//    public void mock(Long id, Long userId, String message, Boolean needRing, Long instanceRelationId, String taskType, String taskTypeDetail) {
////{
////    "taskType":"设备点检/设备维修/设备保养",
////    "taskTypeDetail":"日常点检",
////    "userId":156,
////    "taskStatus":0,
////    "message":"你有一条新的检查单，请注意处理（这里是渲染后的消息）",
////    "templateId":1,
////    "instanceId":2,
////    "instanceRelationId":3,
////    "needVibrate":true,
////    "needRing":true
////}
//        try {
//            Map<String, Object> map = new HashMap<>();
//            map.put("taskType", taskType);
//            map.put("taskTypeDetail", taskTypeDetail);
//            map.put("userId", userId);
//            map.put("taskStatus", 0); //0 待接单 1 已接单 10 已完成
//            map.put("message", message);
//            map.put("templateId", 1);
//            map.put("instanceId", 1);
//            map.put("instanceRelationId", instanceRelationId);
//            map.put("needRing", needRing);
//            log.info("发送mqtt消息 {}", map);
//            mqttRabbitmqClient.publishMessage("pms-task", new Gson().toJson(map), 2);
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//
//    }
}
