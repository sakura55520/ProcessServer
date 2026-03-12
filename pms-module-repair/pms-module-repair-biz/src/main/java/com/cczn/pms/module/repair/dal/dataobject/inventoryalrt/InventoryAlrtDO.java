package com.cczn.pms.module.repair.dal.dataobject.inventoryalrt;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;
import com.cczn.pms.framework.mybatis.core.type.LongListTypeHandler;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.util.List;

/**
 * 备件库存预警 DO
 *
 * @author 管理员
 */
@TableName(value = "repair_inventory_alrt", autoResultMap = true)
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InventoryAlrtDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 备件id
     */
    private Long repairId;
    /**
     * 备件名
     */
    private String repairName;
    /**
     * 备件编码
     */
    private String repairNumber;
    /**
     * 备件 规格型号
     */
    private String repairModel;
    /**
     * 选择仓库
     */
    @TableField(typeHandler = LongListTypeHandler.class)
    private List<Long> treeIds;
    /**
     * 库存预警值
     */
    private Integer alertValue;
    /**
     * 事件通知方式id
     */
    private String messageKey;

}
