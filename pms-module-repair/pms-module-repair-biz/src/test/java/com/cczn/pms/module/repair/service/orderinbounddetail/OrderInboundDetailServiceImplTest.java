package com.cczn.pms.module.repair.service.orderinbounddetail;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.test.core.ut.BaseDbUnitTest;
import com.cczn.pms.module.repair.controller.admin.orderinbounddetail.vo.*;
import com.cczn.pms.module.repair.dal.dataobject.orderinbounddetail.OrderInboundDetailDO;
import com.cczn.pms.module.repair.dal.mysql.orderinbounddetail.OrderInboundDetailMapper;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;

import java.util.List;
import javax.annotation.Resource;

import static com.cczn.pms.framework.common.util.object.ObjectUtils.cloneIgnoreId;
import static com.cczn.pms.framework.test.core.util.AssertUtils.assertPojoEquals;
import static com.cczn.pms.framework.test.core.util.AssertUtils.assertServiceException;
import static com.cczn.pms.framework.test.core.util.RandomUtils.randomLongId;
import static com.cczn.pms.framework.test.core.util.RandomUtils.randomPojo;
import static com.cczn.pms.module.system.enums.ErrorCodeConstants.ORDER_INBOUND_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link OrderInboundDetailServiceImpl} 的单元测试类
 *
 * @author 管理员
 */
@Import(OrderInboundDetailServiceImpl.class)
public class OrderInboundDetailServiceImplTest extends BaseDbUnitTest {

    @Resource
    private OrderInboundDetailServiceImpl orderInboundDetailService;

    @Resource
    private OrderInboundDetailMapper orderInboundDetailMapper;

    @Test
    public void testCreateOrderInboundDetail_success() {
        // 准备参数
        OrderInboundDetailCreateReqVO reqVO = randomPojo(OrderInboundDetailCreateReqVO.class);

        // 调用
        Long orderInboundDetailId = orderInboundDetailService.createOrderInboundDetail(reqVO);
        // 断言
        assertNotNull(orderInboundDetailId);
        // 校验记录的属性是否正确
        OrderInboundDetailDO orderInboundDetail = orderInboundDetailMapper.selectById(orderInboundDetailId);
        assertPojoEquals(reqVO, orderInboundDetail);
    }

    @Test
    public void testUpdateOrderInboundDetail_success() {
        // mock 数据
        OrderInboundDetailDO dbOrderInboundDetail = randomPojo(OrderInboundDetailDO.class);
        orderInboundDetailMapper.insert(dbOrderInboundDetail);// @Sql: 先插入出一条存在的数据
        // 准备参数
        OrderInboundDetailUpdateReqVO reqVO = randomPojo(OrderInboundDetailUpdateReqVO.class, o -> {
            o.setId(dbOrderInboundDetail.getId()); // 设置更新的 ID
        });

        // 调用
        orderInboundDetailService.updateOrderInboundDetail(reqVO);
        // 校验是否更新正确
        OrderInboundDetailDO orderInboundDetail = orderInboundDetailMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, orderInboundDetail);
    }

    @Test
    public void testUpdateOrderInboundDetail_notExists() {
        // 准备参数
        OrderInboundDetailUpdateReqVO reqVO = randomPojo(OrderInboundDetailUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> orderInboundDetailService.updateOrderInboundDetail(reqVO), ORDER_INBOUND_NOT_EXISTS);
    }

    @Test
    public void testDeleteOrderInboundDetail_success() {
        // mock 数据
        OrderInboundDetailDO dbOrderInboundDetail = randomPojo(OrderInboundDetailDO.class);
        orderInboundDetailMapper.insert(dbOrderInboundDetail);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbOrderInboundDetail.getId();

        // 调用
        orderInboundDetailService.deleteOrderInboundDetail(id);
        // 校验数据不存在了
        assertNull(orderInboundDetailMapper.selectById(id));
    }

    @Test
    public void testDeleteOrderInboundDetail_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> orderInboundDetailService.deleteOrderInboundDetail(id), ORDER_INBOUND_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetOrderInboundDetailPage() {
        // mock 数据
        OrderInboundDetailDO dbOrderInboundDetail = randomPojo(OrderInboundDetailDO.class, o -> { // 等会查询到
            o.setRepairId(null);
            o.setRepairNumber(null);
            o.setRepairName(null);
            o.setRepairModel(null);
            o.setQuantity(null);
        });
        orderInboundDetailMapper.insert(dbOrderInboundDetail);
        // 测试 repairId 不匹配
        orderInboundDetailMapper.insert(cloneIgnoreId(dbOrderInboundDetail, o -> o.setRepairId(null)));
        // 测试 repairNumber 不匹配
        orderInboundDetailMapper.insert(cloneIgnoreId(dbOrderInboundDetail, o -> o.setRepairNumber(null)));
        // 测试 repairName 不匹配
        orderInboundDetailMapper.insert(cloneIgnoreId(dbOrderInboundDetail, o -> o.setRepairName(null)));
        // 测试 repairModel 不匹配
        orderInboundDetailMapper.insert(cloneIgnoreId(dbOrderInboundDetail, o -> o.setRepairModel(null)));
        // 测试 quantity 不匹配
        orderInboundDetailMapper.insert(cloneIgnoreId(dbOrderInboundDetail, o -> o.setQuantity(null)));
        // 准备参数
        OrderInboundDetailPageReqVO reqVO = new OrderInboundDetailPageReqVO();
        reqVO.setRepairId(null);
        reqVO.setRepairNumber(null);
        reqVO.setRepairName(null);
        reqVO.setRepairModel(null);
        reqVO.setQuantity(null);

        // 调用
        PageResult<OrderInboundDetailRespVO> pageResult = orderInboundDetailService.getOrderInboundDetailPage(reqVO);
        // 断言
        assertEquals(1, pageResult.getTotal());
        assertEquals(1, pageResult.getList().size());
        assertPojoEquals(dbOrderInboundDetail, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetOrderInboundDetailList() {
        // mock 数据
        OrderInboundDetailDO dbOrderInboundDetail = randomPojo(OrderInboundDetailDO.class, o -> { // 等会查询到
            o.setRepairId(null);
            o.setRepairNumber(null);
            o.setRepairName(null);
            o.setRepairModel(null);
            o.setQuantity(null);
        });
        orderInboundDetailMapper.insert(dbOrderInboundDetail);
        // 测试 repairId 不匹配
        orderInboundDetailMapper.insert(cloneIgnoreId(dbOrderInboundDetail, o -> o.setRepairId(null)));
        // 测试 repairNumber 不匹配
        orderInboundDetailMapper.insert(cloneIgnoreId(dbOrderInboundDetail, o -> o.setRepairNumber(null)));
        // 测试 repairName 不匹配
        orderInboundDetailMapper.insert(cloneIgnoreId(dbOrderInboundDetail, o -> o.setRepairName(null)));
        // 测试 repairModel 不匹配
        orderInboundDetailMapper.insert(cloneIgnoreId(dbOrderInboundDetail, o -> o.setRepairModel(null)));
        // 测试 quantity 不匹配
        orderInboundDetailMapper.insert(cloneIgnoreId(dbOrderInboundDetail, o -> o.setQuantity(null)));
        // 准备参数
        OrderInboundDetailExportReqVO reqVO = new OrderInboundDetailExportReqVO();
        reqVO.setRepairId(null);
        reqVO.setRepairNumber(null);
        reqVO.setRepairName(null);
        reqVO.setRepairModel(null);
        reqVO.setQuantity(null);

        // 调用
        List<OrderInboundDetailDO> list = orderInboundDetailService.getOrderInboundDetailList(reqVO);
        // 断言
        assertEquals(1, list.size());
        assertPojoEquals(dbOrderInboundDetail, list.get(0));
    }

}
