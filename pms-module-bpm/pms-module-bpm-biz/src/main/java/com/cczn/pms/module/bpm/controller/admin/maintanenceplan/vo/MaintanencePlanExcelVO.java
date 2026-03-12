package com.cczn.pms.module.bpm.controller.admin.maintanenceplan.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.cczn.pms.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH;
import static com.cczn.pms.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY;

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
public class MaintanencePlanExcelVO {

    @ExcelProperty("保养计划主键")
    private Long id;

    @ExcelProperty("创建人id")
    private Long userId;

    @ExcelProperty("创建人")
    private String user;

    @ExcelProperty("保养类型")
    private String type;

    @ExcelProperty("保养归属")
    private String belong;

    @ExcelProperty("实际完成时间")
    private LocalDateTime actualCompleteTime;

    @ExcelProperty("备注")
    private String comment;

    @ExcelProperty("保养计划 关联的 eqp id")
    private Long eqpId;

    @ExcelProperty("保养计划 关联的设备名")
    private String eqpName;

    @ExcelProperty("部门")
    private String department;

    @ExcelProperty("计划时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH)
    private LocalDateTime planTime;

    @ExcelProperty("排期时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY)
    private LocalDateTime scheduleTime;

    @ExcelProperty("任务状态")
    private String status;

}
