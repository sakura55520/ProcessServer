package com.cczn.pms.module.system.dal.dataobject.eqp;

import com.baomidou.mybatisplus.annotation.*;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;
import com.cczn.pms.framework.mybatis.core.type.LongListTypeHandler;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.List;

@TableName(
        value = "system_eqp_module_repair",
        autoResultMap = true
)
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
public class ModuleRepairDO extends BaseDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    //moduleId
    private Long eqpModuleId;

    //备件展示名
    private String displayName;

    //备件id
    @TableField(typeHandler = LongListTypeHandler.class)
    private List<Long> repairIds;
}
