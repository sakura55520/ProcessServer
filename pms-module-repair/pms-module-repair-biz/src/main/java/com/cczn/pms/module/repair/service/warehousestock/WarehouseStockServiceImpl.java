package com.cczn.pms.module.repair.service.warehousestock;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.common.util.collection.CollectionUtils;
import com.cczn.pms.framework.common.util.date.TimeUtils;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.module.bpm.api.extra.BpmApi;
import com.cczn.pms.module.bpm.api.extra.dto.BpmRepairDTO;
import com.cczn.pms.module.repair.controller.admin.warehousestock.vo.*;
import com.cczn.pms.module.repair.convert.warehousestock.WarehouseStockConvert;
import com.cczn.pms.module.repair.dal.dataobject.orderoutbound.OrderOutboundDO;
import com.cczn.pms.module.repair.dal.dataobject.warehousestock.WarehouseStockDO;
import com.cczn.pms.module.repair.dal.mysql.orderoutbound.OrderOutboundMapper;
import com.cczn.pms.module.repair.dal.mysql.warehousestock.WarehouseStockMapper;
import com.cczn.pms.module.system.api.repair.RepairApi;
import com.cczn.pms.module.system.controller.admin.warehouse.vo.WarehouseChildrenTreesVO;
import com.cczn.pms.module.system.dal.dataobject.repair.RepairDO;
import com.cczn.pms.module.system.dal.dataobject.warehouse.WarehouseDO;
import com.cczn.pms.module.system.dal.mysql.repair.RepairMapper;
import com.cczn.pms.module.system.dal.mysql.warehouse.WarehouseMapper;
import com.cczn.pms.module.system.enums.ErrorCodeConstants;
import com.cczn.pms.module.system.enums.GlobalConstants;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.validation.annotation.Validated;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;
import javax.annotation.Resource;

import static com.cczn.pms.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.cczn.pms.module.system.enums.ErrorCodeConstants.WAREHOUSE_STOCK_NOT_EXISTS;


/**
 * 配件所在仓库的库存量 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
@Slf4j
public class WarehouseStockServiceImpl implements WarehouseStockService {

    @Resource
    private WarehouseStockMapper warehouseStockMapper;

    @Resource
    private RepairApi repairApi;

    @Resource
    private WarehouseMapper warehouseMapper;

    @Resource
    private BpmApi bpmApi;

    @Resource
    private RepairMapper repairMapper;

    @Resource
    private OrderOutboundMapper orderOutboundMapper;


    @Override
    public Long createWarehouseStock(WarehouseStockCreateReqVO createReqVO) {
        // 插入
        WarehouseStockDO warehouseStock = WarehouseStockConvert.INSTANCE.convert(createReqVO);
        warehouseStock.setVersion(0);
        warehouseStockMapper.insert(warehouseStock);
        // 返回
        return warehouseStock.getId();
    }

    @Override
    public void updateWarehouseStock(WarehouseStockUpdateReqVO updateReqVO) {
        // 校验存在
        validateWarehouseStockExists(updateReqVO.getId());

        WarehouseStockDO warehouseStockDO = warehouseStockMapper.selectById(updateReqVO.getId());
        if (warehouseStockDO.getVersion() != updateReqVO.getVersion()) {
            throw new RuntimeException("库存已被其他用户修改，请刷新数据后重试！");
        }
        // 更新
        WarehouseStockDO updateObj = WarehouseStockConvert.INSTANCE.convert(updateReqVO);
        updateObj.setVersion(warehouseStockDO.getVersion() + 1);

        warehouseStockMapper.updateById(updateObj);
    }

    @Override
    public void updateWarehouseStock(Long id, Long warehouseId, Long repairId, int inboundQuantity) {

        //更新库存
        WarehouseStockDO warehouseStockDO = warehouseStockMapper.getByWarehouseIdAndRepairId(warehouseId, repairId);

        WarehouseStockUpdateReqVO warehouseStockUpdateReqVO = WarehouseStockConvert.INSTANCE.convertUpdate(warehouseStockDO);

        // 获取当前仓库库存量
        int currentStock = warehouseStockDO.getStock();
        // 计算更新后的库存量
        int updatedStock = currentStock + inboundQuantity;

        if (updatedStock < 0) {
            throw exception(ErrorCodeConstants.REPAIR_STOCK_FEW);
        }
        warehouseStockUpdateReqVO.setStock(updatedStock);

        //更新
        this.updateWarehouseStock(warehouseStockUpdateReqVO);
    }

    @Override
    public WarehouseStockDO getByWarehouseIdAndRepairId(Long warehouseId, Long repairId) {
        return warehouseStockMapper.getByWarehouseIdAndRepairId(warehouseId, repairId);
    }

    @Override
    public void deleteWarehouseStock(Long id) {
        // 校验存在
        validateWarehouseStockExists(id);
        // 删除
        warehouseStockMapper.deleteById(id);
    }


    private void validateWarehouseStockExists(Long id) {
        if (warehouseStockMapper.selectById(id) == null) {
            throw exception(WAREHOUSE_STOCK_NOT_EXISTS);
        }
    }

    @Override
    public PageResult<WarehouseStockRespVO> getWarehouseStockPage(WarehouseStockPageReqVO pageReqVO) {
        PageResult<WarehouseStockRespVO> res = new PageResult<>();

        //WarehouseStockRespVO
        PageResult<WarehouseStockDO> pageResult = warehouseStockMapper.selectPage(pageReqVO);
        if (CollectionUtils.isAnyEmpty(pageResult.getList())) {
            return res;
        }
        List<WarehouseStockDO> warehouseStockDOS = pageResult.getList();

        List<WarehouseStockRespVO> warehouseStockRespVOS = new ArrayList<>();
        for (WarehouseStockDO warehouseStockDO : warehouseStockDOS) {
            WarehouseStockRespVO warehouseStockRespVO = WarehouseStockConvert.INSTANCE.convert(warehouseStockDO);
            warehouseStockRespVO.setRepairInfoDTO(repairApi.getRepairDtoById(warehouseStockRespVO.getRepairId()));
            warehouseStockRespVOS.add(warehouseStockRespVO);
        }

        res.setList(warehouseStockRespVOS);
        res.setTotal(pageResult.getTotal());

        return res;
    }

    @Override
    public void updateWarehouseStock(WarehouseStockDO warehouseStockDO, int allocateQuantity) {

        WarehouseStockUpdateReqVO warehouseStockUpdateReqVO = WarehouseStockConvert.INSTANCE.convertUpdate(warehouseStockDO);
        // 获取当前仓库库存量
        int currentStock = warehouseStockDO.getStock();
        // 计算更新后的库存量
        int updatedStock = currentStock + allocateQuantity;

        if (updatedStock < 0) {
            throw exception(ErrorCodeConstants.REPAIR_STOCK_FEW);
        }
        warehouseStockUpdateReqVO.setStock(updatedStock);

        //更新
        this.updateWarehouseStock(warehouseStockUpdateReqVO);
    }


    @Override
    public List<WarehouseRepairVO.Item> getTotal(List<WarehouseRepairVO.Item> itemList) {
        if (CollUtil.isNotEmpty(itemList)) {
            for (WarehouseRepairVO.Item item : itemList) {
                // 为空 || 缺少仓库id或备件编码  跳过
                if (Objects.isNull(item) || item.getRepair().size() >= 2){
                    continue;
                }
                List<Object> value = item.getRepair();
                // 倒数第二个元素为所选备件所在仓库
                Long warehouseId = Convert.toLong(value.get(value.size() - 2));
                // 倒数第一个元素为备件编码
                String repairNumber = Convert.toStr(value.get(value.size() - 1));
                // 数据异常判断
                if (Objects.isNull(warehouseId) || StrUtil.isBlank(repairNumber)) {
                    continue;
                }
                // 仓库信息
                WarehouseDO warehouseDO = warehouseMapper.selectById(warehouseId);
                if (Objects.isNull(warehouseDO)) {
                    continue;
                }
                // 如果不是nc仓备件
                if (!StrUtil.containsIgnoreCase(warehouseDO.getNodeName(),"nc")) {
                    WarehouseStockDO ncWarehouseStockDO = warehouseStockMapper.selectOne(
                            new LambdaQueryWrapperX<WarehouseStockDO>()
                                    .eq(WarehouseStockDO::getWarehouseId, warehouseId)
                                    .eq(WarehouseStockDO::getRepairNumber, repairNumber));
                    // 如果查到线边仓物料库存数据
                    if (Objects.nonNull(ncWarehouseStockDO)) {
                        item.setStock(ncWarehouseStockDO.getStock());
                    }
                }

            }
        }
        return itemList;
    }


    @Override
    public List<WarehouseChildrenTreesVO> queryWarehouseTree() {

        List<WarehouseChildrenTreesVO> treeList = new ArrayList<>();

        List<WarehouseDO> warehouseDOList = warehouseMapper.selectList();

        if (org.springframework.util.CollectionUtils.isEmpty(warehouseDOList)) {
            return treeList;
        }

        List<WarehouseChildrenTreesVO> warehouseChildrenTreeList = warehouseDOList.stream()
                .map(this::convertToChildrenVO)
                .collect(Collectors.toList());

        // 获取每个仓库节点下的备件
        for (WarehouseChildrenTreesVO warehouseChildrenTreesVO : warehouseChildrenTreeList) {
            warehouseChildrenTreesVO.setRepairList(getRepairVos(warehouseChildrenTreesVO.getId()));
        }
        List<WarehouseChildrenTreesVO> parentTrees = getParentNode(warehouseChildrenTreeList);

        for (WarehouseChildrenTreesVO parentNode : parentTrees) {
            WarehouseChildrenTreesVO children = getTreeModelChildNode(parentNode, warehouseChildrenTreeList);
            treeList.add(children);
        }

        return treeList;
    }

    /**
     * 获取一级父节点
     *
     * @param childrenTrees
     * @return
     */
    private List<WarehouseChildrenTreesVO> getParentNode(List<WarehouseChildrenTreesVO> childrenTrees) {
        List<WarehouseChildrenTreesVO> parentList = new ArrayList<WarehouseChildrenTreesVO>();

        for (WarehouseChildrenTreesVO childrenTree : childrenTrees) {
            if (StringUtils.isEmpty(childrenTree.getParentId()) || childrenTree.getParentId() <= 0) {
                parentList.add(childrenTree);
            }
        }
        return parentList;
    }
    /**
     * FactoryDO  convert
     * @param
     * @return
     */
    private WarehouseChildrenTreesVO convertToChildrenVO(WarehouseDO warehouseDO) {

        WarehouseChildrenTreesVO respVO = new WarehouseChildrenTreesVO();
        respVO.setId(warehouseDO.getId());
        respVO.setNumber(warehouseDO.getId().toString());
        respVO.setName(warehouseDO.getNodeName());
        respVO.setLevelName(warehouseDO.getLevelName());
        respVO.setParentId(warehouseDO.getParentId());
        respVO.setInOutFlittingFlag(warehouseDO.getInOutFlittingFlag());

        return respVO;
    }

    /**
     * 获取子节点
     */
    private WarehouseChildrenTreesVO getTreeModelChildNode(WarehouseChildrenTreesVO parentNode, List<WarehouseChildrenTreesVO> childrenTrees) {

        List<WarehouseChildrenTreesVO> childrenTreeList = new ArrayList<>();
        for (WarehouseChildrenTreesVO childrenTree : childrenTrees) {
            if (!StringUtils.isEmpty(childrenTree.getParentId()) && childrenTree.getParentId() != 0 && childrenTree.getParentId().equals(parentNode.getId())) {
                childrenTreeList.add(getTreeModelChildNode(childrenTree, childrenTrees));
            }
        }
        if (!org.springframework.util.CollectionUtils.isEmpty(childrenTreeList)) {
            parentNode.setChildrenTrees(childrenTreeList);
        }

        return parentNode;
    }


    /**
     * 获取仓库下的所有备件
     * @param warehouseId
     * @return
     */
    private List<WarehouseChildrenTreesVO.RepairVO> getRepairVos(Long warehouseId){
        LambdaQueryWrapper<WarehouseStockDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(WarehouseStockDO::getWarehouseId,warehouseId);
        wrapper.select(WarehouseStockDO::getRepairName,WarehouseStockDO::getRepairId,WarehouseStockDO::getRepairNumber);
        // 如果没查到备件库存 返回null
        List<WarehouseStockDO> warehouseStockDOS = warehouseStockMapper.selectList(wrapper);
        if (warehouseStockDOS.isEmpty()){
            return null;
        }
        // 查到属性转换
        List<WarehouseChildrenTreesVO.RepairVO> repairVOS = new ArrayList<>();
        for (WarehouseStockDO warehouseStockDO : warehouseStockDOS) {
            WarehouseChildrenTreesVO.RepairVO repairVO = new WarehouseChildrenTreesVO.RepairVO();
            repairVO.setRepairId(warehouseStockDO.getRepairId());
            repairVO.setRepairName(warehouseStockDO.getRepairName());
            repairVO.setRepairNumber(warehouseStockDO.getRepairNumber());
            repairVOS.add(repairVO);
        }
        return repairVOS;
    }


    /**
     * 解析出库物料json
     * @param bpmRepairId
     * @param json
     * @return
     */
    private List<WarehouseRepairVO.Id_Repair> getIdRepair(Long bpmRepairId,String json){
        /**
         * 物料编码表json结构
         * [
         *         {
         *             "repair": [
         *                 1,
         *                 11,// 仓库id
         *                 "aaaddd"// 物料编码
         *             ],
         *             "acnt": "12",// 计划库存
         *             "realCnt": "22"// 实际出库库存
         *         },
         *         {
         *             "repair": [
         *                 1,
         *                 11,
         *                 "ddddwwww"
         *             ],
         *             "acnt": "33",
         *             "realCnt": "44"
         *         }
         *     ]
         */
        List<WarehouseRepairVO.Id_Repair> id_repairs_temp = new ArrayList<>();
        try {
            // repairs层级
            List<WarehouseRepairVO.Item> repairs = JSONUtil.toList(json, WarehouseRepairVO.Item.class);
            if (CollUtil.isNotEmpty(repairs)){
                for (WarehouseRepairVO.Item item : repairs) {
                    // 存在实际出库 && 出库数量>0
                    if (Objects.nonNull(item) && Objects.nonNull(item.getActualCnt()) && item.getActualCnt() > 0) {
                        // repair层级 内容为倒数第一为物料编码  倒数第二为物料所在仓库id
                        List<Object> repair = item.getRepair();
                        if (Objects.nonNull(repair) && repair.size() >= 2) {
                            BpmRepairDTO dto = bpmApi.getBpmRepairDTOById(bpmRepairId);
                            // 如果工单信息存在 && 工单已结束
                            if (Objects.nonNull(dto) && Objects.nonNull(dto.getEndTime())){
                                WarehouseRepairVO.Id_Repair obj = new WarehouseRepairVO.Id_Repair(
                                        bpmRepairId,
                                        item.getActualCnt(),
                                        item.getComponent(),
                                        Convert.toStr(repair.get(repair.size() - 1)),
                                        Convert.toLong(repair.get(repair.size() - 2)),
                                        dto);
                                id_repairs_temp.add(obj);
                            }
                        }
                    }
                }
            }
        }catch (Exception e){
            log.error("------------维修工单id：{}, 出库物料列表json解析失败------------", bpmRepairId);
        }
        log.info("------------维修工单id：{}, 解析json:{}------------",bpmRepairId, id_repairs_temp);
        return id_repairs_temp;
    }

    /**
     * 获取当前备件所有更换记录
     * @param repairId
     * @param warehouseId
     * @param replaceTime
     * @return
     */
    private List<RepairReplaceRespVO> getRepairReplaceAllRecords(Long repairId, Long warehouseId, LocalDateTime[] replaceTime){
        // 当前备件所有使用记录
        List<RepairReplaceRespVO> respVOList = new ArrayList<>();
        //  <维修单记录id，出库物料json>
        Map<Long, String> bpmDeviceRepairId_outRepairJson = bpmApi.getOutRepairsJson(GlobalConstants.out_repair_key);
        // 如果有出库物料的数据
        if (Objects.nonNull(bpmDeviceRepairId_outRepairJson)){
            // 工单id+备件编码 集合
            List<WarehouseRepairVO.Id_Repair> id_repairs = new ArrayList<>();
            for (Map.Entry<Long, String> longStringEntry : bpmDeviceRepairId_outRepairJson.entrySet()) {
                // 解析后的数据存入数组
                id_repairs.addAll(getIdRepair(longStringEntry.getKey(),longStringEntry.getValue()));
            }
            // 更换时间倒序
            id_repairs.sort((o1, o2) -> o2.getBpmRepairDTO().getEndTime().compareTo(o1.getBpmRepairDTO().getEndTime()));
            // 如果存在查询时间
            if (Objects.nonNull(replaceTime) && replaceTime.length == 2){
                id_repairs = id_repairs.stream().filter(o->LocalDateTimeUtil.isIn(o.getBpmRepairDTO().getEndTime()
                        ,replaceTime[0],replaceTime[1])).collect(Collectors.toList());
            }
            // 查找备件信息
            RepairDO repair = repairMapper.selectById(repairId);
            // 仓库信息
            WarehouseDO warehouse = warehouseMapper.selectById(warehouseId);

            if (Objects.nonNull(repair) && Objects.nonNull(warehouse)){
                // 循环所有维修的备件
                for (WarehouseRepairVO.Id_Repair id_repair : id_repairs) {
                    // 如果备件编码相同 && 所属仓库相同 展示该维修备件剩余寿命
                    if (Objects.equals(id_repair.getRepairNumber(), repair.getRepairNumber()) && Objects.equals(id_repair.getWarehouseId(),warehouseId)){
                        // 工单信息
                        BpmRepairDTO bpmRepairDTO = id_repair.getBpmRepairDTO();
                        // 如果比较的参数有任一不存在 跳过
                        if (Objects.isNull(repair.getLifeMonitor()) || StrUtil.isBlank(repair.getLifeMonitorUnit())) {
                            continue;
                        }
                        String period = repair.getLifeMonitor();
                        String unit = repair.getLifeMonitorUnit();
                        // 维修时间
                        LocalDateTime manufactureDate = bpmRepairDTO.getEndTime();
                        switch (unit) {
                            case "天":
                                manufactureDate = manufactureDate.plusDays(Convert.toLong(period));
                                break;
                            case "月":
                                manufactureDate = manufactureDate.plusMonths(Convert.toLong(period));
                                break;
                            case "年":
                                manufactureDate = manufactureDate.plusYears(Convert.toLong(period));
                                break;
                        }
                        // 当前时间跟过期时间间隔时长
                        Duration between = LocalDateTimeUtil.between(LocalDateTime.now(), manufactureDate);
                        // 剩余天数
                        int days =(int) between.toDays();
                        OrderOutboundDO orderOutbound = orderOutboundMapper.selectByProcessInstanceIdAndRepairIdAndWarehouseId(
                                bpmRepairDTO.getProcessInstanceId(),repairId,warehouseId);
                        String orderOutboundNumber = "";
                        // 如果出库单记录存在 出库单号赋值
                        if (Objects.nonNull(orderOutbound)){
                            orderOutboundNumber = orderOutbound.getOutboundNumber();
                        }else{
                            // 未找到出库记录 去维修清洗的出库单号赋值
                            orderOutboundNumber = bpmApi.getOutIdByRepairDTOId(bpmRepairDTO.getRepairDOId());
                        }
                        respVOList.add(new RepairReplaceRespVO(
                                repair.getRepairName(),
                                bpmRepairDTO.getEqpName(),
                                id_repair.getActualCnt(),
                                TimeUtils.Formate(bpmRepairDTO.getCreateTime()),
                                warehouse.getNodeName(),
                                orderOutboundNumber,
                                bpmRepairDTO.getProcessInstanceId(),
                                bpmRepairDTO.getReason(),
                                days));
                    }
                }
            }
        }
        return respVOList;
    }

    @Override
    public PageResult<RepairReplaceRespVO> getReplace(RepairReplaceReqVO vo) {
        // 所有记录
        List<RepairReplaceRespVO> allRecords = getRepairReplaceAllRecords(vo.getRepairId(), vo.getWarehouseId(),vo.getReplaceTime());
        // 分页后的记录
        List<RepairReplaceRespVO> records = allRecords.stream().skip((vo.getPageNo() - 1L) * vo.getPageSize())
                .limit(vo.getPageSize()).collect(Collectors.toList());
        return new PageResult<RepairReplaceRespVO>().setList(records).setTotal(Convert.toLong(allRecords.size()));
    }


    @Override
    public List<WarehouseStockRespVO> getWarehouseStockAll(WarehouseStockPageReqVO reqVO) {
        List<WarehouseStockDO> warehouseStockDOS = warehouseStockMapper.selectList(reqVO);
        ArrayList<WarehouseStockRespVO> warehouseStockRespVOS = new ArrayList<>();
        for (WarehouseStockDO warehouseStockDO : warehouseStockDOS) {
            WarehouseStockRespVO warehouseStockRespVO = WarehouseStockConvert.INSTANCE.convert(warehouseStockDO);
            warehouseStockRespVOS.add(warehouseStockRespVO);
        }
        return warehouseStockRespVOS;
    }
}
