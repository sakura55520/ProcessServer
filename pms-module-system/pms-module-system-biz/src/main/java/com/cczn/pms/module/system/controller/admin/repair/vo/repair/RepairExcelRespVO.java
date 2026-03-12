package com.cczn.pms.module.system.controller.admin.repair.vo.repair;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class RepairExcelRespVO {
    /**
     * 成功导入数量
     */
    private Integer insert;
    /**
     * 成功更新数量
     */
    private Integer update;
    /**
     * 跳过
     */
    private Integer skip;
    /**
     * 导入失败的数组
     */
    private List<RepairFailVO> failList;


}
