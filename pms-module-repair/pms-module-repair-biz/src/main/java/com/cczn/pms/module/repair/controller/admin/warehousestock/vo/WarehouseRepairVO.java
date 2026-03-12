package com.cczn.pms.module.repair.controller.admin.warehousestock.vo;

import com.cczn.pms.module.bpm.api.extra.dto.BpmRepairDTO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@Schema(description = "查询备件库存VO")
public class WarehouseRepairVO {
    /**
     * 仓库id，备件编码  列表
     */
    @Schema(
            description = "查询库存备件列表"
    )
    private List<WarehouseRepairVO.Item> repairs;


    @Data
    public static class Item{

        /**
         * value为仓库id和备件编码的集合 12，33，repairNumber 取最后两个
         */
        private List<Object> repair;
        /**
         * 库存
         */
        private Integer stock = 0;

        /**
         * 申请出库
         */
        private Integer applyCnt;
        /**
         * 实际出库
         */
        private Integer actualCnt;

        /**
         * 组件
         */
        private String component;

    }

    @Data
    @AllArgsConstructor
    public static class Id_Repair{

        /**
         * 维修工单id
         */
        private Long bpmRepairId;

        /**
         * 实际出库
         */
        private Integer actualCnt;

        /**
         * 组件
         */
        private String component;

        /**
         * 备件编码
         */
        private String repairNumber;

        /**
         * 备件所属仓库
         */
        private Long warehouseId;

        /**
         * 维修工单数据
         */
        private BpmRepairDTO bpmRepairDTO;

        @Override
        public String toString() {
            return "{" +
                    "bpmRepairId=" + bpmRepairId +
                    ", repairNumber='" + repairNumber + '\'' +
                    '}';
        }
    }
}
