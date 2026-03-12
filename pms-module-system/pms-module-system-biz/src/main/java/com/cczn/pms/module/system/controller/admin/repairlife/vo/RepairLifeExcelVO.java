package com.cczn.pms.module.system.controller.admin.repairlife.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * 备件寿命 Excel VO
 *
 * @author 管理员
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = false) // 设置 chain = false，避免设备导入有问题
public class RepairLifeExcelVO {

    @ExcelProperty("组件")
    private String component;

    @ExcelProperty("备件名称")
    private String repairName;

    @ExcelProperty("使用备件编码")
    private String repairNumber;

    @ExcelProperty("寿命")
    private String life;

}
