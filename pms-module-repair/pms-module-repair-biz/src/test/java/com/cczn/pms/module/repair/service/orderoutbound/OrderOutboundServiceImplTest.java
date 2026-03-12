package com.cczn.pms.module.repair.service.orderoutbound;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.test.core.ut.BaseDbUnitTest;
import com.cczn.pms.module.repair.controller.admin.orderoutbound.vo.OrderOutboundCreateReqVO;
import com.cczn.pms.module.repair.controller.admin.orderoutbound.vo.OrderOutboundExportReqVO;
import com.cczn.pms.module.repair.controller.admin.orderoutbound.vo.OrderOutboundPageReqVO;
import com.cczn.pms.module.repair.controller.admin.orderoutbound.vo.OrderOutboundUpdateReqVO;
import com.cczn.pms.module.repair.dal.dataobject.orderoutbound.OrderOutboundDO;
import com.cczn.pms.module.repair.dal.mysql.orderoutbound.OrderOutboundMapper;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;

import java.util.List;
import javax.annotation.Resource;

import static com.cczn.pms.framework.common.util.date.LocalDateTimeUtils.buildBetweenTime;
import static com.cczn.pms.framework.common.util.object.ObjectUtils.cloneIgnoreId;
import static com.cczn.pms.framework.test.core.util.AssertUtils.assertPojoEquals;
import static com.cczn.pms.framework.test.core.util.AssertUtils.assertServiceException;
import static com.cczn.pms.framework.test.core.util.RandomUtils.randomLongId;
import static com.cczn.pms.framework.test.core.util.RandomUtils.randomPojo;
import static com.cczn.pms.module.system.enums.ErrorCodeConstants.ORDER_OUTBOUND_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link OrderOutboundServiceImpl} 的单元测试类
 *
 * @author 管理员
 */
@Import(OrderOutboundServiceImpl.class)
public class OrderOutboundServiceImplTest extends BaseDbUnitTest {

    @Resource
    private OrderOutboundServiceImpl orderOutboundService;

    @Resource
    private OrderOutboundMapper orderOutboundMapper;

    @Test
    public void testCreateOrderOutbound_success() {
        // 准备参数
        OrderOutboundCreateReqVO reqVO = randomPojo(OrderOutboundCreateReqVO.class);

        // 调用
        String orderOutboundId = orderOutboundService.createOrderOutbound(reqVO);
        // 断言
        assertNotNull(orderOutboundId);
        // 校验记录的属性是否正确
        OrderOutboundDO orderOutbound = orderOutboundMapper.selectById(orderOutboundId);
        assertPojoEquals(reqVO, orderOutbound);
    }

    @Test
    public void testUpdateOrderOutbound_success() {
        // mock 数据
        OrderOutboundDO dbOrderOutbound = randomPojo(OrderOutboundDO.class);
        orderOutboundMapper.insert(dbOrderOutbound);// @Sql: 先插入出一条存在的数据
        // 准备参数
        OrderOutboundUpdateReqVO reqVO = randomPojo(OrderOutboundUpdateReqVO.class, o -> {
            o.setId(dbOrderOutbound.getId()); // 设置更新的 ID
        });

        // 调用
        orderOutboundService.updateOrderOutbound(reqVO);
        // 校验是否更新正确
        OrderOutboundDO orderOutbound = orderOutboundMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, orderOutbound);
    }

    @Test
    public void testUpdateOrderOutbound_notExists() {
        // 准备参数
        OrderOutboundUpdateReqVO reqVO = randomPojo(OrderOutboundUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> orderOutboundService.updateOrderOutbound(reqVO), ORDER_OUTBOUND_NOT_EXISTS);
    }

    @Test
    public void testDeleteOrderOutbound_success() {
        // mock 数据
        OrderOutboundDO dbOrderOutbound = randomPojo(OrderOutboundDO.class);
        orderOutboundMapper.insert(dbOrderOutbound);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbOrderOutbound.getId();

        // 调用
        orderOutboundService.deleteOrderOutbound(id);
        // 校验数据不存在了
        assertNull(orderOutboundMapper.selectById(id));
    }

    @Test
    public void testDeleteOrderOutbound_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> orderOutboundService.deleteOrderOutbound(id), ORDER_OUTBOUND_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetOrderOutboundPage() {
        // mock 数据
        OrderOutboundDO dbOrderOutbound = randomPojo(OrderOutboundDO.class, o -> { // 等会查询到
            o.setOutboundNumber(null);
            o.setRepairOrderType(null);
            o.setOutboundType(null);
            o.setWarehouseId(null);
            o.setOutboundDate(null);
            o.setCreateTime(null);
        });
        orderOutboundMapper.insert(dbOrderOutbound);
        // 测试 outboundNumber 不匹配
        orderOutboundMapper.insert(cloneIgnoreId(dbOrderOutbound, o -> o.setOutboundNumber(null)));
        // 测试 repairOrderType 不匹配
        orderOutboundMapper.insert(cloneIgnoreId(dbOrderOutbound, o -> o.setRepairOrderType(null)));
        // 测试 outboundType 不匹配
        orderOutboundMapper.insert(cloneIgnoreId(dbOrderOutbound, o -> o.setOutboundType(null)));
        // 测试 warehouseId 不匹配
        orderOutboundMapper.insert(cloneIgnoreId(dbOrderOutbound, o -> o.setWarehouseId(null)));
        // 测试 outboundDate 不匹配
        orderOutboundMapper.insert(cloneIgnoreId(dbOrderOutbound, o -> o.setOutboundDate(null)));
        // 测试 createTime 不匹配
        orderOutboundMapper.insert(cloneIgnoreId(dbOrderOutbound, o -> o.setCreateTime(null)));
        // 准备参数
        OrderOutboundPageReqVO reqVO = new OrderOutboundPageReqVO();
        reqVO.setOutboundNumber(null);
        reqVO.setRepairOrderType(null);
        reqVO.setOutboundType(null);
        reqVO.setWarehouseId(null);
        reqVO.setOutboundDate(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
        reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

        // 调用
        PageResult<OrderOutboundDO> pageResult = orderOutboundService.getOrderOutboundPage(reqVO);
        // 断言
        assertEquals(1, pageResult.getTotal());
        assertEquals(1, pageResult.getList().size());
        assertPojoEquals(dbOrderOutbound, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetOrderOutboundList() {
        // mock 数据
        OrderOutboundDO dbOrderOutbound = randomPojo(OrderOutboundDO.class, o -> { // 等会查询到
            o.setOutboundNumber(null);
            o.setRepairOrderType(null);
            o.setOutboundType(null);
            o.setWarehouseId(null);
            o.setOutboundDate(null);
            o.setCreateTime(null);
        });
        orderOutboundMapper.insert(dbOrderOutbound);
        // 测试 outboundNumber 不匹配
        orderOutboundMapper.insert(cloneIgnoreId(dbOrderOutbound, o -> o.setOutboundNumber(null)));
        // 测试 repairOrderType 不匹配
        orderOutboundMapper.insert(cloneIgnoreId(dbOrderOutbound, o -> o.setRepairOrderType(null)));
        // 测试 outboundType 不匹配
        orderOutboundMapper.insert(cloneIgnoreId(dbOrderOutbound, o -> o.setOutboundType(null)));
        // 测试 warehouseId 不匹配
        orderOutboundMapper.insert(cloneIgnoreId(dbOrderOutbound, o -> o.setWarehouseId(null)));
        // 测试 outboundDate 不匹配
        orderOutboundMapper.insert(cloneIgnoreId(dbOrderOutbound, o -> o.setOutboundDate(null)));
        // 测试 createTime 不匹配
        orderOutboundMapper.insert(cloneIgnoreId(dbOrderOutbound, o -> o.setCreateTime(null)));
        // 准备参数
        OrderOutboundExportReqVO reqVO = new OrderOutboundExportReqVO();
        reqVO.setOutboundNumber(null);
        reqVO.setRepairOrderType(null);
        reqVO.setOutboundType(null);
        reqVO.setWarehouseId(null);
        reqVO.setOutboundDate(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
        reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

        // 调用
        List<OrderOutboundDO> list = orderOutboundService.getOrderOutboundList(reqVO);
        // 断言
        assertEquals(1, list.size());
        assertPojoEquals(dbOrderOutbound, list.get(0));
    }

}
