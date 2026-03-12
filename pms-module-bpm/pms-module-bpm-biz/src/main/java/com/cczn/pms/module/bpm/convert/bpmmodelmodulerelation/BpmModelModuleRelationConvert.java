package com.cczn.pms.module.bpm.convert.bpmmodelmodulerelation;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.bpm.controller.admin.bpmmodelmodulerelation.vo.BpmModelModuleRelationCreateReqVO;
import com.cczn.pms.module.bpm.controller.admin.bpmmodelmodulerelation.vo.BpmModelModuleRelationExcelVO;
import com.cczn.pms.module.bpm.controller.admin.bpmmodelmodulerelation.vo.BpmModelModuleRelationRespVO;
import com.cczn.pms.module.bpm.controller.admin.bpmmodelmodulerelation.vo.BpmModelModuleRelationUpdateReqVO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmmodelmodulerelation.BpmModelModuleRelationDO;
import com.cczn.pms.module.bpm.dal.dataobject.treenodebindmodulerelation.TreeNodeBindModuleRelationDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.ArrayList;
import java.util.List;

/**
 * 流程定义 和设备（腔室）关联 Convert
 *
 * @author 管理员
 */
@Mapper
public interface BpmModelModuleRelationConvert {

    BpmModelModuleRelationConvert INSTANCE = Mappers.getMapper(BpmModelModuleRelationConvert.class);

    BpmModelModuleRelationDO convert(BpmModelModuleRelationCreateReqVO bean);

    BpmModelModuleRelationDO convert(BpmModelModuleRelationUpdateReqVO bean);

    BpmModelModuleRelationRespVO convert(BpmModelModuleRelationDO bean);

    List<BpmModelModuleRelationRespVO> convertList(List<BpmModelModuleRelationDO> list);

    default List<BpmModelModuleRelationRespVO> convertBindList(List<TreeNodeBindModuleRelationDO> list) {
        List<BpmModelModuleRelationRespVO> list1 = new ArrayList<>();
        for (TreeNodeBindModuleRelationDO b : list) {
            BpmModelModuleRelationRespVO v = new BpmModelModuleRelationRespVO();
            v.setFlowKey(b.getFlowKey());
            v.setEqpId(b.getEqpId());
            v.setEqpName(b.getEqpName());
            v.setProcessTreeId(b.getProcessTreeId());
            v.setCreateTime(b.getCreateTime());
            v.setId(b.getId());
            list1.add(v);
        }
        return list1;
    }

    PageResult<BpmModelModuleRelationRespVO> convertPage(PageResult<BpmModelModuleRelationDO> page);

    List<BpmModelModuleRelationExcelVO> convertList02(List<BpmModelModuleRelationDO> list);

}
