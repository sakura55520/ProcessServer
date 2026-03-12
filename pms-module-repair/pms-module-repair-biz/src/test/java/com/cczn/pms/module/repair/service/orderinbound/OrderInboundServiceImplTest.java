package com.cczn.pms.module.repair.service.orderinbound;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.test.core.ut.BaseDbUnitTest;
import com.cczn.pms.module.repair.controller.admin.orderinbound.vo.OrderInboundCreateReqVO;
import com.cczn.pms.module.repair.controller.admin.orderinbound.vo.OrderInboundExportReqVO;
import com.cczn.pms.module.repair.controller.admin.orderinbound.vo.OrderInboundPageReqVO;
import com.cczn.pms.module.repair.controller.admin.orderinbound.vo.OrderInboundUpdateReqVO;
import com.cczn.pms.module.repair.dal.dataobject.orderinbound.OrderInboundDO;
import com.cczn.pms.module.repair.dal.mysql.orderinbound.OrderInboundMapper;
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
import static com.cczn.pms.module.system.enums.ErrorCodeConstants.ORDER_INBOUND_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link OrderInboundServiceImpl} 的单元测试类
 *
 * @author 管理员
 */
@Import(OrderInboundServiceImpl.class)
public class OrderInboundServiceImplTest extends BaseDbUnitTest {

    @Resource
    private OrderInboundServiceImpl orderInboundService;

    @Resource
    private OrderInboundMapper orderInboundMapper;

    @Test
    public void testCreateOrderInbound_success() {
        // 准备参数
        OrderInboundCreateReqVO reqVO = randomPojo(OrderInboundCreateReqVO.class);

        // 调用
        Long orderInboundId = orderInboundService.createOrderInbound(reqVO);
        // 断言
        assertNotNull(orderInboundId);
        // 校验记录的属性是否正确
        OrderInboundDO orderInbound = orderInboundMapper.selectById(orderInboundId);
        assertPojoEquals(reqVO, orderInbound);
    }

    @Test
    public void testUpdateOrderInbound_success() {
        // mock 数据
        OrderInboundDO dbOrderInbound = randomPojo(OrderInboundDO.class);
        orderInboundMapper.insert(dbOrderInbound);// @Sql: 先插入出一条存在的数据
        // 准备参数
        OrderInboundUpdateReqVO reqVO = randomPojo(OrderInboundUpdateReqVO.class, o -> {
            o.setId(dbOrderInbound.getId()); // 设置更新的 ID
        });

        // 调用
        //orderInboundService.updateOrderInbound(reqVO);
        // 校验是否更新正确
        OrderInboundDO orderInbound = orderInboundMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, orderInbound);
    }

    @Test
    public void testUpdateOrderInbound_notExists() {
        // 准备参数
        OrderInboundUpdateReqVO reqVO = randomPojo(OrderInboundUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> orderInboundService.closeOrderInbound(reqVO.getId()), ORDER_INBOUND_NOT_EXISTS);
    }

    @Test
    public void testDeleteOrderInbound_success() {
        // mock 数据
        OrderInboundDO dbOrderInbound = randomPojo(OrderInboundDO.class);
        orderInboundMapper.insert(dbOrderInbound);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbOrderInbound.getId();

        // 调用
        orderInboundService.closeOrderInbound(id);
        // 校验数据不存在了
        assertNull(orderInboundMapper.selectById(id));
    }

    @Test
    public void testDeleteOrderInbound_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> orderInboundService.closeOrderInbound(id), ORDER_INBOUND_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetOrderInboundPage() {
        // mock 数据
        OrderInboundDO dbOrderInbound = randomPojo(OrderInboundDO.class, o -> { // 等会查询到
            o.setInboundNumber(null);
            o.setRepairOrderType(null);
            o.setInboundType(null);
            o.setWarehouseId(null);
            o.setInBoundDate(null);
            o.setCreateTime(null);
        });
        orderInboundMapper.insert(dbOrderInbound);
        // 测试 inboundNumber 不匹配
        orderInboundMapper.insert(cloneIgnoreId(dbOrderInbound, o -> o.setInboundNumber(null)));
        // 测试 repairOrderType 不匹配
        orderInboundMapper.insert(cloneIgnoreId(dbOrderInbound, o -> o.setRepairOrderType(null)));
        // 测试 inboundType 不匹配
        orderInboundMapper.insert(cloneIgnoreId(dbOrderInbound, o -> o.setInboundType(null)));
        // 测试 warehouseId 不匹配
        orderInboundMapper.insert(cloneIgnoreId(dbOrderInbound, o -> o.setWarehouseId(null)));
        // 测试 inBoundDate 不匹配
        orderInboundMapper.insert(cloneIgnoreId(dbOrderInbound, o -> o.setInBoundDate(null)));
        // 测试 createTime 不匹配
        orderInboundMapper.insert(cloneIgnoreId(dbOrderInbound, o -> o.setCreateTime(null)));
        // 准备参数
        OrderInboundPageReqVO reqVO = new OrderInboundPageReqVO();
        reqVO.setInboundNumber(null);
        reqVO.setRepairOrderType(null);
        reqVO.setInboundType(null);
        reqVO.setWarehouseId(null);
        reqVO.setInBoundDate(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
        reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

        // 调用
        PageResult<OrderInboundDO> pageResult = orderInboundService.getOrderInboundPage(reqVO);
        // 断言
        assertEquals(1, pageResult.getTotal());
        assertEquals(1, pageResult.getList().size());
        assertPojoEquals(dbOrderInbound, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetOrderInboundList() {
        // mock 数据
        OrderInboundDO dbOrderInbound = randomPojo(OrderInboundDO.class, o -> { // 等会查询到
            o.setInboundNumber(null);
            o.setRepairOrderType(null);
            o.setInboundType(null);
            o.setWarehouseId(null);
            o.setInBoundDate(null);
            o.setCreateTime(null);
        });
        orderInboundMapper.insert(dbOrderInbound);
        // 测试 inboundNumber 不匹配
        orderInboundMapper.insert(cloneIgnoreId(dbOrderInbound, o -> o.setInboundNumber(null)));
        // 测试 repairOrderType 不匹配
        orderInboundMapper.insert(cloneIgnoreId(dbOrderInbound, o -> o.setRepairOrderType(null)));
        // 测试 inboundType 不匹配
        orderInboundMapper.insert(cloneIgnoreId(dbOrderInbound, o -> o.setInboundType(null)));
        // 测试 warehouseId 不匹配
        orderInboundMapper.insert(cloneIgnoreId(dbOrderInbound, o -> o.setWarehouseId(null)));
        // 测试 inBoundDate 不匹配
        orderInboundMapper.insert(cloneIgnoreId(dbOrderInbound, o -> o.setInBoundDate(null)));
        // 测试 createTime 不匹配
        orderInboundMapper.insert(cloneIgnoreId(dbOrderInbound, o -> o.setCreateTime(null)));
        // 准备参数
        OrderInboundExportReqVO reqVO = new OrderInboundExportReqVO();
        reqVO.setInboundNumber(null);
        reqVO.setRepairOrderType(null);
        reqVO.setInboundType(null);
        reqVO.setWarehouseId(null);
        reqVO.setInBoundDate(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
        reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

        // 调用
        List<OrderInboundDO> list = orderInboundService.getOrderInboundList(reqVO);
        // 断言
        assertEquals(1, list.size());
        assertPojoEquals(dbOrderInbound, list.get(0));
    }

}
