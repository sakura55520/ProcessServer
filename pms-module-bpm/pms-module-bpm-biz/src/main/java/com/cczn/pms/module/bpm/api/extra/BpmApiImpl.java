package com.cczn.pms.module.bpm.api.extra;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.module.bpm.api.extra.dto.BpmRepairDTO;
import com.cczn.pms.module.bpm.controller.admin.maintanenceplan.vo.MaintanencePlanExportReqVO;
import com.cczn.pms.module.bpm.controller.admin.treenodebindmodulerelation.vo.TreeNodeBindModuleRelationExportReqVO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicerepair.BpmDeviceRepairDO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicerepairmodulerelation.BpmDeviceRepairModuleRelationDO;
import com.cczn.pms.module.bpm.dal.dataobject.devicerepairformextra.DeviceRepairFormExtraDO;
import com.cczn.pms.module.bpm.dal.dataobject.maintanenceplan.MaintanencePlanDO;
import com.cczn.pms.module.bpm.dal.dataobject.treenodebindmodulerelation.TreeNodeBindModuleRelationDO;
import com.cczn.pms.module.bpm.dal.mysql.bpmdevicerepair.BpmDeviceRepairMapper;
import com.cczn.pms.module.bpm.dal.mysql.bpmdevicerepairmodulerelation.BpmDeviceRepairModuleRelationMapper;
import com.cczn.pms.module.bpm.dal.mysql.devicerepairformextra.DeviceRepairFormExtraMapper;
import com.cczn.pms.module.bpm.dal.mysql.maintanenceplan.MaintanencePlanMapper;
import com.cczn.pms.module.bpm.dal.mysql.treenodebindmodulerelation.TreeNodeBindModuleRelationMapper;
import com.cczn.pms.module.bpm.service.bpmutilservice.BpmUtilService;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;
import javax.annotation.Resource;

@Service
public class BpmApiImpl implements BpmApi {

    @Resource
    private DeviceRepairFormExtraMapper deviceRepairFormExtraMapper;

    @Resource
    private BpmDeviceRepairMapper bpmDeviceRepairMapper;

    @Resource
    private BpmDeviceRepairModuleRelationMapper bpmDeviceRepairModuleRelationMapper;

    @Resource
    @Lazy
    private BpmUtilService bpmUtilService;

//    @Resource
//    private BpmModelModuleRelationMapper bpmModelModuleRelationMapper;

    @Resource
    private TreeNodeBindModuleRelationMapper treeNodeBindModuleRelationMapper;

    @Resource
    private MaintanencePlanMapper maintanencePlanMapper;


    @Override
    public Map<Long, String> getOutRepairsJson(String key) {
        // 清洗字段 键值
        Map<String, String> tableKey = bpmUtilService.getRepairTableKey();
        String label = tableKey.get(key);
        // 不存在清洗字段
        if (StrUtil.isBlank(label)) {
            return null;
        }
        // 获取出库物料的记录
        List<DeviceRepairFormExtraDO> outRepairJson = deviceRepairFormExtraMapper.getOutRepairJson(key);
        // <维修单记录id，出库物料json>
        return outRepairJson.stream().filter(o -> Objects.nonNull(o.getRelationId()) && Objects.nonNull(o.getJsonVal()))
                .collect(Collectors.toMap(DeviceRepairFormExtraDO::getRelationId, DeviceRepairFormExtraDO::getJsonVal));

    }

    @Override
    public BpmRepairDTO getBpmRepairDTOById(Long bpmRepairId) {
        BpmDeviceRepairDO bpmDeviceRepairDO = bpmDeviceRepairMapper.selectById(bpmRepairId);
        BpmDeviceRepairModuleRelationDO relationDO = bpmDeviceRepairModuleRelationMapper.selectOne(
                new LambdaQueryWrapperX<BpmDeviceRepairModuleRelationDO>().eq(BpmDeviceRepairModuleRelationDO::getDeviceRepairId, bpmRepairId));
        if (Objects.nonNull(bpmDeviceRepairDO) && Objects.nonNull(relationDO)) {
            return new BpmRepairDTO(
                    bpmDeviceRepairDO.getId(),
                    relationDO.getEqpId(),
                    relationDO.getEqpName(),
                    bpmDeviceRepairDO.getProcessInstanceId(),
                    bpmDeviceRepairDO.getReason(),
                    bpmDeviceRepairDO.getCreateTime(),
                    bpmDeviceRepairDO.getEndTime());
        }
        return null;

    }

    /**
     * 修改流程与任务关联  保养计划
     *
     * @param eqpId
     * @param newEqpName
     */
//    @Override
//    public void updateModelEqpRelation(Long eqpId,String newEqpName) {
//        List<BpmModelModuleRelationDO> list = bpmModelModuleRelationMapper
//                .selectList(new BpmModelModuleRelationExportReqVO().setEqpId(eqpId));
//        if (CollUtil.isNotEmpty(list)){
//            for (BpmModelModuleRelationDO entity : list) {
//                entity.setEqpName(newEqpName);
//            }
//            bpmModelModuleRelationMapper.updateBatch(list);
//        }
//
//        List<MaintanencePlanDO> planList = maintanencePlanMapper
//                .selectList(new MaintanencePlanExportReqVO().setEqpId(eqpId));
//        if (CollUtil.isNotEmpty(planList)){
//            for (MaintanencePlanDO entity : planList) {
//                entity.setEqpName(newEqpName);
//            }
//            maintanencePlanMapper.updateBatch(planList);
//        }
//    }
    @Override
    public void updateModelEqpRelation(Long eqpId, String newEqpName) {
        List<TreeNodeBindModuleRelationDO> list = treeNodeBindModuleRelationMapper
                .selectList(new TreeNodeBindModuleRelationExportReqVO().setEqpId(eqpId));
        if (CollUtil.isNotEmpty(list)) {
            for (TreeNodeBindModuleRelationDO entity : list) {
                entity.setEqpName(newEqpName);
            }
            treeNodeBindModuleRelationMapper.updateBatch(list);
        }

        List<MaintanencePlanDO> planList = maintanencePlanMapper
                .selectList(new MaintanencePlanExportReqVO().setEqpId(eqpId));
        if (CollUtil.isNotEmpty(planList)) {
            for (MaintanencePlanDO entity : planList) {
                entity.setEqpName(newEqpName);
            }
            maintanencePlanMapper.updateBatch(planList);
        }
    }


    /**
     * 根据工单id找出库单号数据
     *
     * @param bpmRepairId
     * @return
     */
    @Override
    public String getOutIdByRepairDTOId(Long bpmRepairId) {
        DeviceRepairFormExtraDO outId = deviceRepairFormExtraMapper.getOutId(bpmRepairId);
        if (Objects.nonNull(outId)) {
            return outId.getDisplayValue();
        }
        return null;
    }
}
