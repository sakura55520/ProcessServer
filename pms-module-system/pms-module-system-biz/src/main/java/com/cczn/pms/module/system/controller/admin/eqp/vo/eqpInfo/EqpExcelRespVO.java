package com.cczn.pms.module.system.controller.admin.eqp.vo.eqpInfo;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class EqpExcelRespVO {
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
    private List<EqpFailVO> failList;

}
