package com.cczn.pms.module.repair.service.orderitem;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.test.core.ut.BaseDbUnitTest;
import com.cczn.pms.module.repair.controller.admin.orderitem.vo.OrderItemCreateReqVO;
import com.cczn.pms.module.repair.controller.admin.orderitem.vo.OrderItemPageReqVO;
import com.cczn.pms.module.repair.controller.admin.orderitem.vo.OrderItemRespVO;
import com.cczn.pms.module.repair.controller.admin.orderitem.vo.OrderItemUpdateReqVO;
import com.cczn.pms.module.repair.dal.dataobject.orderitem.OrderItemDO;
import com.cczn.pms.module.repair.dal.mysql.orderitem.OrderItemMapper;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;

import javax.annotation.Resource;

import static com.cczn.pms.framework.common.util.date.LocalDateTimeUtils.buildBetweenTime;
import static com.cczn.pms.framework.common.util.object.ObjectUtils.cloneIgnoreId;
import static com.cczn.pms.framework.test.core.util.AssertUtils.assertPojoEquals;
import static com.cczn.pms.framework.test.core.util.AssertUtils.assertServiceException;
import static com.cczn.pms.framework.test.core.util.RandomUtils.randomLongId;
import static com.cczn.pms.framework.test.core.util.RandomUtils.randomPojo;
import static com.cczn.pms.module.system.enums.ErrorCodeConstants.ORDER_ITEM_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link OrderItemServiceImpl} 的单元测试类
 *
 * @author 管理员
 */
@Import(OrderItemServiceImpl.class)
public class OrderItemServiceImplTest extends BaseDbUnitTest {

    @Resource
    private OrderItemServiceImpl orderItemService;

    @Resource
    private OrderItemMapper orderItemMapper;

    @Test
    public void testCreateOrderItem_success() {
        // 准备参数
        OrderItemCreateReqVO reqVO = randomPojo(OrderItemCreateReqVO.class);

        // 调用
        Long orderItemId = orderItemService.createOrderItem(reqVO);
        // 断言
        assertNotNull(orderItemId);
        // 校验记录的属性是否正确
        OrderItemDO orderItem = orderItemMapper.selectById(orderItemId);
        assertPojoEquals(reqVO, orderItem);
    }

    @Test
    public void testUpdateOrderItem_success() {
        // mock 数据
        OrderItemDO dbOrderItem = randomPojo(OrderItemDO.class);
        orderItemMapper.insert(dbOrderItem);// @Sql: 先插入出一条存在的数据
        // 准备参数
        OrderItemUpdateReqVO reqVO = randomPojo(OrderItemUpdateReqVO.class, o -> {
            o.setId(dbOrderItem.getId()); // 设置更新的 ID
        });

        // 调用
        orderItemService.updateOrderItem(reqVO);
        // 校验是否更新正确
        OrderItemDO orderItem = orderItemMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, orderItem);
    }

    @Test
    public void testUpdateOrderItem_notExists() {
        // 准备参数
        OrderItemUpdateReqVO reqVO = randomPojo(OrderItemUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> orderItemService.updateOrderItem(reqVO), ORDER_ITEM_NOT_EXISTS);
    }

    @Test
    public void testDeleteOrderItem_success() {
        // mock 数据
        OrderItemDO dbOrderItem = randomPojo(OrderItemDO.class);
        orderItemMapper.insert(dbOrderItem);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbOrderItem.getId();

        // 调用
        orderItemService.deleteOrderItem(id);
        // 校验数据不存在了
        assertNull(orderItemMapper.selectById(id));
    }

    @Test
    public void testDeleteOrderItem_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> orderItemService.deleteOrderItem(id), ORDER_ITEM_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetOrderItemPage() {
        // mock 数据
        OrderItemDO dbOrderItem = randomPojo(OrderItemDO.class, o -> { // 等会查询到
            o.setNumber(null);
            o.setRepairName(null);
            o.setQuantity(null);
            o.setRepairOrderType(null);
            o.setType(null);
            o.setWarehouse(null);
            o.setDate(null);
            o.setTaskOrderNumber(null);
            o.setCreateTime(null);
        });
        orderItemMapper.insert(dbOrderItem);
        // 测试 number 不匹配
        orderItemMapper.insert(cloneIgnoreId(dbOrderItem, o -> o.setNumber(null)));
        // 测试 repairName 不匹配
        orderItemMapper.insert(cloneIgnoreId(dbOrderItem, o -> o.setRepairName(null)));
        // 测试 quantity 不匹配
        orderItemMapper.insert(cloneIgnoreId(dbOrderItem, o -> o.setQuantity(null)));
        // 测试 repairOrderType 不匹配
        orderItemMapper.insert(cloneIgnoreId(dbOrderItem, o -> o.setRepairOrderType(null)));
        // 测试 type 不匹配
        orderItemMapper.insert(cloneIgnoreId(dbOrderItem, o -> o.setType(null)));
        // 测试 warehouse 不匹配
        orderItemMapper.insert(cloneIgnoreId(dbOrderItem, o -> o.setWarehouse(null)));
        // 测试 date 不匹配
        orderItemMapper.insert(cloneIgnoreId(dbOrderItem, o -> o.setDate(null)));
        // 测试 taskOrderNumber 不匹配
        orderItemMapper.insert(cloneIgnoreId(dbOrderItem, o -> o.setTaskOrderNumber(null)));
        // 测试 createTime 不匹配
        orderItemMapper.insert(cloneIgnoreId(dbOrderItem, o -> o.setCreateTime(null)));
        // 准备参数
        OrderItemPageReqVO reqVO = new OrderItemPageReqVO();
        reqVO.setNumber(null);
//       reqVO.setRepairName(null);
        reqVO.setQuantity(null);
        reqVO.setRepairOrderType(null);
        reqVO.setType(null);
//       reqVO.setWarehouse(null);
        reqVO.setDate(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
        reqVO.setTaskOrderNumber(null);
        reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

        // 调用
        PageResult<OrderItemRespVO> pageResult = orderItemService.getOrderItemPage(reqVO);
        // 断言
        assertEquals(1, pageResult.getTotal());
        assertEquals(1, pageResult.getList().size());
        assertPojoEquals(dbOrderItem, pageResult.getList().get(0));
    }
//
//    @Test
//    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
//    public void testGetOrderItemList() {
//       // mock 数据
//       OrderItemDO dbOrderItem = randomPojo(OrderItemDO.class, o -> { // 等会查询到
//           o.setNumber(null);
//           o.setRepairName(null);
//           o.setQuantity(null);
//           o.setRepairOrderType(null);
//           o.setType(null);
//           o.setWarehouse(null);
//           o.setDate(null);
//           o.setTaskOrderNumber(null);
//           o.setCreateTime(null);
//       });
//       orderItemMapper.insert(dbOrderItem);
//       // 测试 number 不匹配
//       orderItemMapper.insert(cloneIgnoreId(dbOrderItem, o -> o.setNumber(null)));
//       // 测试 repairName 不匹配
//       orderItemMapper.insert(cloneIgnoreId(dbOrderItem, o -> o.setRepairName(null)));
//       // 测试 quantity 不匹配
//       orderItemMapper.insert(cloneIgnoreId(dbOrderItem, o -> o.setQuantity(null)));
//       // 测试 repairOrderType 不匹配
//       orderItemMapper.insert(cloneIgnoreId(dbOrderItem, o -> o.setRepairOrderType(null)));
//       // 测试 type 不匹配
//       orderItemMapper.insert(cloneIgnoreId(dbOrderItem, o -> o.setType(null)));
//       // 测试 warehouse 不匹配
//       orderItemMapper.insert(cloneIgnoreId(dbOrderItem, o -> o.setWarehouse(null)));
//       // 测试 date 不匹配
//       orderItemMapper.insert(cloneIgnoreId(dbOrderItem, o -> o.setDate(null)));
//       // 测试 taskOrderNumber 不匹配
//       orderItemMapper.insert(cloneIgnoreId(dbOrderItem, o -> o.setTaskOrderNumber(null)));
//       // 测试 createTime 不匹配
//       orderItemMapper.insert(cloneIgnoreId(dbOrderItem, o -> o.setCreateTime(null)));
//       // 准备参数
//       OrderItemExportReqVO reqVO = new OrderItemExportReqVO();
//       reqVO.setNumber(null);
//       reqVO.setRepairName(null);
//       reqVO.setQuantity(null);
//       reqVO.setRepairOrderType(null);
//       reqVO.setType(null);
//       reqVO.setWarehouse(null);
//       reqVO.setDate(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
//       reqVO.setTaskOrderNumber(null);
//       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
//
//       // 调用
//       List<OrderItemDO> list = orderItemService.getOrderItemList(reqVO);
//       // 断言
//       assertEquals(1, list.size());
//       assertPojoEquals(dbOrderItem, list.get(0));
//    }

}
