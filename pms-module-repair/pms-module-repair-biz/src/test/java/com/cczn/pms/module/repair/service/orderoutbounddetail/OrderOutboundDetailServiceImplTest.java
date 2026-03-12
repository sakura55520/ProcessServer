package com.cczn.pms.module.repair.service.orderoutbounddetail;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.test.core.ut.BaseDbUnitTest;
import com.cczn.pms.module.repair.controller.admin.orderoutbounddetail.vo.*;
import com.cczn.pms.module.repair.dal.dataobject.orderoutbounddetail.OrderOutboundDetailDO;
import com.cczn.pms.module.repair.dal.mysql.orderoutbounddetail.OrderOutboundDetailMapper;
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
import static com.cczn.pms.module.system.enums.ErrorCodeConstants.ORDER_OUTBOUND_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link OrderOutboundDetailServiceImpl} 的单元测试类
 *
 * @author 管理员
 */
@Import(OrderOutboundDetailServiceImpl.class)
public class OrderOutboundDetailServiceImplTest extends BaseDbUnitTest {

    @Resource
    private OrderOutboundDetailServiceImpl orderOutboundDetailService;

    @Resource
    private OrderOutboundDetailMapper orderOutboundDetailMapper;

    @Test
    public void testCreateOrderOutboundDetail_success() {
        // 准备参数
        OrderOutboundDetailCreateReqVO reqVO = randomPojo(OrderOutboundDetailCreateReqVO.class);

        // 调用
        Long orderOutboundDetailId = orderOutboundDetailService.createOrderOutboundDetail(reqVO);
        // 断言
        assertNotNull(orderOutboundDetailId);
        // 校验记录的属性是否正确
        OrderOutboundDetailDO orderOutboundDetail = orderOutboundDetailMapper.selectById(orderOutboundDetailId);
        assertPojoEquals(reqVO, orderOutboundDetail);
    }

    @Test
    public void testUpdateOrderOutboundDetail_success() {
        // mock 数据
        OrderOutboundDetailDO dbOrderOutboundDetail = randomPojo(OrderOutboundDetailDO.class);
        orderOutboundDetailMapper.insert(dbOrderOutboundDetail);// @Sql: 先插入出一条存在的数据
        // 准备参数
        OrderOutboundDetailUpdateReqVO reqVO = randomPojo(OrderOutboundDetailUpdateReqVO.class, o -> {
            o.setId(dbOrderOutboundDetail.getId()); // 设置更新的 ID
        });

        // 调用
        orderOutboundDetailService.updateOrderOutboundDetail(reqVO);
        // 校验是否更新正确
        OrderOutboundDetailDO orderOutboundDetail = orderOutboundDetailMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, orderOutboundDetail);
    }

    @Test
    public void testUpdateOrderOutboundDetail_notExists() {
        // 准备参数
        OrderOutboundDetailUpdateReqVO reqVO = randomPojo(OrderOutboundDetailUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> orderOutboundDetailService.updateOrderOutboundDetail(reqVO), ORDER_OUTBOUND_NOT_EXISTS);
    }

    @Test
    public void testDeleteOrderOutboundDetail_success() {
        // mock 数据
        OrderOutboundDetailDO dbOrderOutboundDetail = randomPojo(OrderOutboundDetailDO.class);
        orderOutboundDetailMapper.insert(dbOrderOutboundDetail);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbOrderOutboundDetail.getId();

        // 调用
        orderOutboundDetailService.deleteOrderOutboundDetail(id);
        // 校验数据不存在了
        assertNull(orderOutboundDetailMapper.selectById(id));
    }

    @Test
    public void testDeleteOrderOutboundDetail_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> orderOutboundDetailService.deleteOrderOutboundDetail(id), ORDER_OUTBOUND_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetOrderOutboundDetailPage() {
        // mock 数据
        OrderOutboundDetailDO dbOrderOutboundDetail = randomPojo(OrderOutboundDetailDO.class, o -> { // 等会查询到
            o.setRepairOrderOutboundId(null);
            o.setRepairId(null);
            o.setRepairName(null);
            o.setRepairNumber(null);
            o.setRepairModel(null);
            o.setQuantity(null);
            o.setEqpId(null);
            o.setTaskOrderNumber(null);
            o.setReason(null);
            o.setOwner(null);
        });
        orderOutboundDetailMapper.insert(dbOrderOutboundDetail);
        // 测试 orderOutboundId 不匹配
        orderOutboundDetailMapper.insert(cloneIgnoreId(dbOrderOutboundDetail, o -> o.setRepairOrderOutboundId(null)));
        // 测试 repairId 不匹配
        orderOutboundDetailMapper.insert(cloneIgnoreId(dbOrderOutboundDetail, o -> o.setRepairId(null)));
        // 测试 repairName 不匹配
        orderOutboundDetailMapper.insert(cloneIgnoreId(dbOrderOutboundDetail, o -> o.setRepairName(null)));
        // 测试 repairNumber 不匹配
        orderOutboundDetailMapper.insert(cloneIgnoreId(dbOrderOutboundDetail, o -> o.setRepairNumber(null)));
        // 测试 repairModel 不匹配
        orderOutboundDetailMapper.insert(cloneIgnoreId(dbOrderOutboundDetail, o -> o.setRepairModel(null)));
        // 测试 quantity 不匹配
        orderOutboundDetailMapper.insert(cloneIgnoreId(dbOrderOutboundDetail, o -> o.setQuantity(null)));
        // 测试 eqpId 不匹配
        orderOutboundDetailMapper.insert(cloneIgnoreId(dbOrderOutboundDetail, o -> o.setEqpId(null)));
        // 测试 taskOrderNumber 不匹配
        orderOutboundDetailMapper.insert(cloneIgnoreId(dbOrderOutboundDetail, o -> o.setTaskOrderNumber(null)));
        // 测试 reason 不匹配
        orderOutboundDetailMapper.insert(cloneIgnoreId(dbOrderOutboundDetail, o -> o.setReason(null)));
        // 测试 owner 不匹配
        orderOutboundDetailMapper.insert(cloneIgnoreId(dbOrderOutboundDetail, o -> o.setOwner(null)));
        // 准备参数
        OrderOutboundDetailPageReqVO reqVO = new OrderOutboundDetailPageReqVO();
        reqVO.setRepairOrderOutboundId(null);
        reqVO.setRepairId(null);
        reqVO.setRepairName(null);
        reqVO.setRepairNumber(null);
        reqVO.setRepairModel(null);
        reqVO.setQuantity(null);
        reqVO.setEqpId(null);
        reqVO.setTaskOrderNumber(null);
        reqVO.setReason(null);
        reqVO.setOwner(null);

        // 调用
        PageResult<OrderOutboundDetailRespVO> pageResult = orderOutboundDetailService.getOrderOutboundDetailPage(reqVO);
        // 断言
        assertEquals(1, pageResult.getTotal());
        assertEquals(1, pageResult.getList().size());
        assertPojoEquals(dbOrderOutboundDetail, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetOrderOutboundDetailList() {
        // mock 数据
        OrderOutboundDetailDO dbOrderOutboundDetail = randomPojo(OrderOutboundDetailDO.class, o -> { // 等会查询到
            o.setRepairOrderOutboundId(null);
            o.setRepairId(null);
            o.setRepairName(null);
            o.setRepairNumber(null);
            o.setRepairModel(null);
            o.setQuantity(null);
            o.setEqpId(null);
            o.setTaskOrderNumber(null);
            o.setReason(null);
            o.setOwner(null);
        });
        orderOutboundDetailMapper.insert(dbOrderOutboundDetail);
        // 测试 orderOutboundId 不匹配
        orderOutboundDetailMapper.insert(cloneIgnoreId(dbOrderOutboundDetail, o -> o.setRepairOrderOutboundId(null)));
        // 测试 repairId 不匹配
        orderOutboundDetailMapper.insert(cloneIgnoreId(dbOrderOutboundDetail, o -> o.setRepairId(null)));
        // 测试 repairName 不匹配
        orderOutboundDetailMapper.insert(cloneIgnoreId(dbOrderOutboundDetail, o -> o.setRepairName(null)));
        // 测试 repairNumber 不匹配
        orderOutboundDetailMapper.insert(cloneIgnoreId(dbOrderOutboundDetail, o -> o.setRepairNumber(null)));
        // 测试 repairModel 不匹配
        orderOutboundDetailMapper.insert(cloneIgnoreId(dbOrderOutboundDetail, o -> o.setRepairModel(null)));
        // 测试 quantity 不匹配
        orderOutboundDetailMapper.insert(cloneIgnoreId(dbOrderOutboundDetail, o -> o.setQuantity(null)));
        // 测试 eqpId 不匹配
        orderOutboundDetailMapper.insert(cloneIgnoreId(dbOrderOutboundDetail, o -> o.setEqpId(null)));
        // 测试 taskOrderNumber 不匹配
        orderOutboundDetailMapper.insert(cloneIgnoreId(dbOrderOutboundDetail, o -> o.setTaskOrderNumber(null)));
        // 测试 reason 不匹配
        orderOutboundDetailMapper.insert(cloneIgnoreId(dbOrderOutboundDetail, o -> o.setReason(null)));
        // 测试 owner 不匹配
        orderOutboundDetailMapper.insert(cloneIgnoreId(dbOrderOutboundDetail, o -> o.setOwner(null)));
        // 准备参数
        OrderOutboundDetailExportReqVO reqVO = new OrderOutboundDetailExportReqVO();
        reqVO.setRepairOrderOutboundId(null);
        reqVO.setRepairId(null);
        reqVO.setRepairName(null);
        reqVO.setRepairNumber(null);
        reqVO.setRepairModel(null);
        reqVO.setQuantity(null);
        reqVO.setEqpId(null);
        reqVO.setTaskOrderNumber(null);
        reqVO.setReason(null);
        reqVO.setOwner(null);

        // 调用
        List<OrderOutboundDetailDO> list = orderOutboundDetailService.getOrderOutboundDetailList(reqVO);
        // 断言
        assertEquals(1, list.size());
        assertPojoEquals(dbOrderOutboundDetail, list.get(0));
    }

}
