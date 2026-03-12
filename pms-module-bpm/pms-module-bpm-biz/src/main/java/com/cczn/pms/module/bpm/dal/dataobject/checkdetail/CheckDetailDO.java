package com.cczn.pms.module.bpm.dal.dataobject.checkdetail;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * 报表——点检明细 DO
 *
 * @author 管理员
 */
@TableName("report_check_detail")
@KeySequence("report_check_detail_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CheckDetailDO extends BaseDO {

    /**
     * 主键id
     */
    @TableId
    private Long id;
    /**
     * 点检项目
     */
    private String checkItem;
    /**
     * 设备id
     */
    private Long eqpId;
    /**
     * 月份
     */
    private String month;
    /**
     * 点检基准
     */
    private String checkStandard;
    /**
     * 月1号
     */
    private String day1;
    /**
     * 月2号
     */
    private String day2;
    /**
     * 月3号
     */
    private String day3;
    /**
     * 月4号
     */
    private String day4;
    /**
     * 月5号
     */
    private String day5;
    /**
     * 月6号
     */
    private String day6;
    /**
     * 月7号
     */
    private String day7;
    /**
     * 月8号
     */
    private String day8;
    /**
     * 月9号
     */
    private String day9;
    /**
     * 月10号
     */
    private String day10;
    /**
     * 月11号
     */
    private String day11;
    /**
     * 月12号
     */
    private String day12;
    /**
     * 月13号
     */
    private String day13;
    /**
     * 月14号
     */
    private String day14;
    /**
     * 月15号
     */
    private String day15;
    /**
     * 月16号
     */
    private String day16;
    /**
     * 月17号
     */
    private String day17;
    /**
     * 月18号
     */
    private String day18;
    /**
     * 月19号
     */
    private String day19;
    /**
     * 月20号
     */
    private String day20;
    /**
     * 月21号
     */
    private String day21;
    /**
     * 月22号
     */
    private String day22;
    /**
     * 月23号
     */
    private String day23;
    /**
     * 月24号
     */
    private String day24;
    /**
     * 月25号
     */
    private String day25;
    /**
     * 月26号
     */
    private String day26;
    /**
     * 月27号
     */
    private String day27;
    /**
     * 月28号
     */
    private String day28;
    /**
     * 月29号
     */
    private String day29;
    /**
     * 月30号
     */
    private String day30;
    /**
     * 月31号
     */
    private String day31;

}
