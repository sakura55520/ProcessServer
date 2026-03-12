package com.cczn.pms.module.bpm.controller.admin.bpmdevicemaintanence.vo;

import com.cczn.pms.module.bpm.controller.admin.bpmdevicemaintanencemodulerelation.vo.BpmDeviceMaintanenceModuleRelationRespVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BpmDeviceMaintanenceTableRespVO{
    private List<Map<String,String>> tableDatas = new ArrayList<>();
    private List<BpmDeviceMaintanenceTableRespVO.FieldVO> tableFields = new ArrayList<>();
    private Long total;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class FieldVO{
        // 字段名
        private String field;
        // 标头名
        private String label;
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class PropertyVO{
        @Schema(
                description = "时间"
        )
        private LocalDateTime createTime;
        @Schema(
                description = "类型"
        )
        private String type;
        @Schema(
                description = "结果"
        )
        private Integer wrapResult;
        @Schema(
                description = "关联设备"
        )
        private List<BpmDeviceMaintanenceModuleRelationRespVO> eqps;
        @Schema(
                description = "其他数据"
        )
        private Map<String, String> flowData = new HashMap<>();
    }
}
