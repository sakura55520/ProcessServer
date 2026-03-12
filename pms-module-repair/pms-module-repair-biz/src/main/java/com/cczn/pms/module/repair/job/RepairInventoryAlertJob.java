package com.cczn.pms.module.repair.job;

import com.cczn.pms.framework.common.util.date.TimeUtils;
import com.cczn.pms.framework.quartz.core.handler.JobHandler;
import com.cczn.pms.framework.tenant.core.context.TenantContextHolder;
import com.cczn.pms.module.notification.api.send.NotificationSendApi;
import com.cczn.pms.module.repair.dal.dataobject.inventoryalrt.InventoryAlrtDO;
import com.cczn.pms.module.repair.dal.dataobject.warehousestock.WarehouseStockDO;
import com.cczn.pms.module.repair.dal.mysql.inventoryalrt.InventoryAlrtMapper;
import com.cczn.pms.module.repair.dal.mysql.warehousestock.WarehouseStockMapper;
import com.cczn.pms.module.system.api.warehouse.DTO.WarehouseDTO;
import com.cczn.pms.module.system.service.warehouse.WarehouseService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;
import javax.annotation.Resource;


/**
 * @author hukai
 * 备件预警定时任务
 */
@Component
@Slf4j
public class RepairInventoryAlertJob implements JobHandler {

    @Resource
    WarehouseStockMapper bpmWarehouseStockMapper;
    @Resource
    InventoryAlrtMapper inventoryAlrtMapper;
    @Resource
    WarehouseService warehouseService;
    @Resource
    NotificationSendApi notificationSendApi;

    @Override
    public String execute(Long jobId, String param) {
        StringBuilder stringBuilder = new StringBuilder();
        log.info("-------------------{},开始执行备件预警定时任务-------------------", TimeUtils.Formate(LocalDateTime.now()));
        TenantContextHolder.setTenantId(1L);
        // 获取所有库存信息
        List<WarehouseStockDO> stockList = bpmWarehouseStockMapper.selectList();
        // <备件id+仓库id，库存记录>
        Map<String, WarehouseStockDO> repairHouseId_stock = stockList.stream().collect(Collectors.toMap(o -> o.getRepairId() + "_" + o.getWarehouseId(), o -> o, (o1, o2) -> o2));
        // 备件库存告警记录
        List<InventoryAlrtDO> inventoryAlertList = inventoryAlrtMapper.selectList();
        log.info("-------------------获取到配置备件库存告警记录{}条-------------------", inventoryAlertList.size());
        // 所有备件库存告警记录
        for (InventoryAlrtDO inventoryAlrtDO : inventoryAlertList) {
            try {
                log.info("-------------------当前备件{},{}，告警仓库{}-------------------", inventoryAlrtDO.getRepairName(), inventoryAlrtDO.getRepairNumber(), inventoryAlrtDO.getTreeIds());
                // 对应告警记录中 要告警的仓库
                for (Long alertTreeId : inventoryAlrtDO.getTreeIds()) {
                    // <备件id,仓库节点下所有库存>
                    Map<Long, Integer> repairId_totalStock = new HashMap<>();
                    // 获取当前节点所有节点id包括当前节点
                    List<Long> warehouseTree = warehouseService.getWarehouseTree(alertTreeId);
                    log.info("------------------告警仓库id: {}下，所有节点：{}-------------------", alertTreeId, warehouseTree);
                    // 循环当前节点下所有节点内备件库存信息 统计总和
                    for (Long leafId : warehouseTree) {
                        String key = inventoryAlrtDO.getRepairId() + "_" + leafId;
                        WarehouseStockDO bpmWarehouseStockDO = repairHouseId_stock.get(key);
                        // 如果存在库存信息 统计数量
                        if (Objects.nonNull(bpmWarehouseStockDO)){
                            if (repairId_totalStock.containsKey(inventoryAlrtDO.getRepairId())){
                                Integer stock = repairId_totalStock.get(inventoryAlrtDO.getRepairId());
                                repairId_totalStock.put(inventoryAlrtDO.getRepairId(), stock + bpmWarehouseStockDO.getStock());
                            }else {
                                repairId_totalStock.put(inventoryAlrtDO.getRepairId(), bpmWarehouseStockDO.getStock());
                            }
                        }
                    }
                    // 当前节点下当前备件的所有数量
                    Integer totalStock = repairId_totalStock.get(inventoryAlrtDO.getRepairId());
                    log.info("------------------告警仓库id: {}，备件：{}，数量总和：{}-------------------",
                            alertTreeId,inventoryAlrtDO.getRepairName(), totalStock);

                    // 比较告警值  库存 <= 告警
                    if (Objects.nonNull(totalStock) && totalStock <= inventoryAlrtDO.getAlertValue()) {
                        log.info("------------------备件：{}，{}，触发告警-------------------", inventoryAlrtDO.getRepairName(), inventoryAlrtDO.getRepairNumber());
                        String warehouseName = "";
                        // 获取仓库名
                        WarehouseDTO warehouseDTO = warehouseService.queryDTOById(alertTreeId);
                        if (Objects.nonNull(warehouseDTO)) warehouseName = warehouseDTO.getNodeName();
                        // 触发告警
                        alert(inventoryAlrtDO.getMessageKey(),
                                inventoryAlrtDO.getRepairName(),
                                inventoryAlrtDO.getRepairNumber(),
                                inventoryAlrtDO.getAlertValue(),
                                warehouseName,
                                totalStock);
                        stringBuilder.append("备件：").append(inventoryAlrtDO.getRepairName())
                                .append(",仓库名：").append(warehouseName)
                                .append(",预警数量：").append(inventoryAlrtDO.getAlertValue())
                                .append(",当前数量：").append(totalStock).append("\n");

                    }
                }

            } catch (Exception e) {
                log.info("-------------------备件{},{}，库存告警逻辑报错-------------------", inventoryAlrtDO.getRepairName(), inventoryAlrtDO.getRepairNumber(), e);
            }
        }

        return stringBuilder.toString();
    }

    /**
     * 触发告警
     *
     * @param key
     */
    private void alert(String key, String repairName, String repairNumber, Integer alertStock,String warehouseName, Integer nowStock) {
        HashMap<String, Object> param = new HashMap<>();
        param.put("repairName", repairName);
        param.put("repairNumber", repairNumber);
        param.put("alertStock", alertStock);
        param.put("nowStock", nowStock);
        param.put("warehouseName", warehouseName);
        try {
            notificationSendApi.send(key, param,true);
        }catch (Exception e){
            e.printStackTrace();
        }
    }

}