package com.cczn.pms.module.bpm.dal.mysql.definition;

import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.module.bpm.dal.dataobject.bpmprocessdefinitionmodulerelation.BpmProcessDefinitionModuleRelationDO;
import com.cczn.pms.module.bpm.dal.dataobject.definition.BpmProcessDefinitionExtDO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicecheck.BpmDeviceCheckDO;
import com.github.yulichang.toolkit.JoinWrappers;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.List;

@Mapper
public interface BpmProcessDefinitionExtMapper extends BaseMapperX<BpmProcessDefinitionExtDO> {

    default List<BpmProcessDefinitionExtDO> selectListByProcessDefinitionIds(Collection<String> processDefinitionIds) {
        return selectList("process_definition_id", processDefinitionIds);
    }


    default BpmProcessDefinitionExtDO selectByProcessDefinitionId(String processDefinitionId) {
        return selectOne("process_definition_id", processDefinitionId);
    }

    default BpmProcessDefinitionExtDO selectEqpProcess(Long eqpId, Long processTreeNodeId) {
        MPJLambdaWrapper<BpmProcessDefinitionExtDO> wrapper = JoinWrappers.lambda(BpmProcessDefinitionExtDO.class)
                .selectAll(BpmProcessDefinitionExtDO.class)
                .selectAll(BpmProcessDefinitionModuleRelationDO.class)
                .eq(BpmProcessDefinitionExtDO::getBpmProcessTreeId, processTreeNodeId)
                .innerJoin(BpmProcessDefinitionModuleRelationDO.class,
                        BpmProcessDefinitionModuleRelationDO::getProcessDefinitionExtId,
                        BpmDeviceCheckDO::getId).eq(BpmProcessDefinitionModuleRelationDO::getEqpId,
                        eqpId);
        return selectOne(wrapper);
    }

}
