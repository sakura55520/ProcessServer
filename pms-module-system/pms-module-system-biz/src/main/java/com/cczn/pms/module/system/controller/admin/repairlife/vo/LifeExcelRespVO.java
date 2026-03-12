package com.cczn.pms.module.system.controller.admin.repairlife.vo;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class LifeExcelRespVO {
    /**
     * 成功导入数量
     */
    private Integer insert;

    /**
     * 导入失败的数组
     */
    private List<RepairLifeFailVO> failList;

}
