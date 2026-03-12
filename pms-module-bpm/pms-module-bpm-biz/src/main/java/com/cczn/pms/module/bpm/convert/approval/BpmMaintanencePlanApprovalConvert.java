package com.cczn.pms.module.bpm.convert.approval;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.bpm.controller.admin.approval.vo.BpmMaintanencePlanApprovalRespVO;
import com.cczn.pms.module.bpm.dal.dataobject.approval.BpmMaintanencePlanApprovalDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 流程审批 Convert
 *
 * @author 管理员
 */
@Mapper
public interface BpmMaintanencePlanApprovalConvert {

    BpmMaintanencePlanApprovalConvert INSTANCE = Mappers.getMapper(BpmMaintanencePlanApprovalConvert.class);

    List<BpmMaintanencePlanApprovalRespVO> convertList(List<BpmMaintanencePlanApprovalDO> list);

    default PageResult<BpmMaintanencePlanApprovalRespVO> convertPage2(IPage<BpmMaintanencePlanApprovalDO> page) {
        PageResult<BpmMaintanencePlanApprovalRespVO> res = new PageResult<>();
        res.setTotal(page.getTotal());
        res.setList(convertList(page.getRecords()));
        return res;
    }
}
