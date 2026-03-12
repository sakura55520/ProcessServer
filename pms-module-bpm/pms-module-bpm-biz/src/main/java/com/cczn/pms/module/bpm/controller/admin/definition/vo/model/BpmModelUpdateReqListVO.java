package com.cczn.pms.module.bpm.controller.admin.definition.vo.model;

import lombok.Data;

import java.util.List;

@Data
public class BpmModelUpdateReqListVO {
    private List<BpmModelUpdateReqVO> modelUpdateList;
}
