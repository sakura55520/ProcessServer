package com.cczn.pms.module.bpm.controller.admin.maintanenceplan.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

/**
 * 保养计划 Excel VO
 *
 * @author 管理员
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = false) // 设置 chain = false，避免用户导入有问题
public class MaintanencePlanExcelTemplateVO {
    @ExcelProperty("保养计划 关联的 eqp id")
    private Long eqpId;

    @ExcelProperty("保养计划 关联的设备名")
    private String eqpName;

    @ExcelProperty("使用部门")
    private String department;

    @ExcelProperty("安装地点")
    private String installLocation;

    @ExcelProperty("保养类型")
    private String type;

    @ExcelProperty("保养归属")
    private String belong;

    @ExcelProperty("备注")
    private String comment;

    @ExcelProperty("计划时间")
    private LocalDateTime planTime;

    @ExcelProperty("排期时间")
    private LocalDateTime scheduleTime;
}
