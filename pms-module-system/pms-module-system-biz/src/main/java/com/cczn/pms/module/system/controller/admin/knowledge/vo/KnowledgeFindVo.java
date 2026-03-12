package com.cczn.pms.module.system.controller.admin.knowledge.vo;

import lombok.Data;

import java.util.List;

@Data
public class KnowledgeFindVo {

    private List<Long> warehouseIds;

    private Long eqpId;

    private List<String> keyWords;
}
