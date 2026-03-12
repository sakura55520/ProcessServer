package com.cczn.pms.module.repair.service.monitorstock;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.test.core.ut.BaseDbUnitTest;
import com.cczn.pms.module.repair.controller.admin.monitorstock.vo.MonitorStockCreateReqVO;
import com.cczn.pms.module.repair.controller.admin.monitorstock.vo.MonitorStockExportReqVO;
import com.cczn.pms.module.repair.controller.admin.monitorstock.vo.MonitorStockPageReqVO;
import com.cczn.pms.module.repair.controller.admin.monitorstock.vo.MonitorStockUpdateReqVO;
import com.cczn.pms.module.repair.dal.dataobject.monitorstock.MonitorStockDO;
import com.cczn.pms.module.repair.dal.mysql.monitorstock.MonitorStockMapper;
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
import static com.cczn.pms.module.system.enums.ErrorCodeConstants.MONITOR_STOCK_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link MonitorStockServiceImpl} 的单元测试类
 *
 * @author 管理员
 */
@Import(MonitorStockServiceImpl.class)
public class MonitorStockServiceImplTest extends BaseDbUnitTest {

    @Resource
    private MonitorStockServiceImpl monitorStockService;

    @Resource
    private MonitorStockMapper monitorStockMapper;

    @Test
    public void testCreateMonitorStock_success() {
        // 准备参数
        MonitorStockCreateReqVO reqVO = randomPojo(MonitorStockCreateReqVO.class);

        // 调用
        Long monitorStockId = monitorStockService.createMonitorStock(reqVO);
        // 断言
        assertNotNull(monitorStockId);
        // 校验记录的属性是否正确
        MonitorStockDO monitorStock = monitorStockMapper.selectById(monitorStockId);
        assertPojoEquals(reqVO, monitorStock);
    }

    @Test
    public void testUpdateMonitorStock_success() {
        // mock 数据
        MonitorStockDO dbMonitorStock = randomPojo(MonitorStockDO.class);
        monitorStockMapper.insert(dbMonitorStock);// @Sql: 先插入出一条存在的数据
        // 准备参数
        MonitorStockUpdateReqVO reqVO = randomPojo(MonitorStockUpdateReqVO.class, o -> {
            o.setId(dbMonitorStock.getId()); // 设置更新的 ID
        });

        // 调用
        monitorStockService.updateMonitorStock(reqVO);
        // 校验是否更新正确
        MonitorStockDO monitorStock = monitorStockMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, monitorStock);
    }

    @Test
    public void testUpdateMonitorStock_notExists() {
        // 准备参数
        MonitorStockUpdateReqVO reqVO = randomPojo(MonitorStockUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> monitorStockService.updateMonitorStock(reqVO), MONITOR_STOCK_NOT_EXISTS);
    }

    @Test
    public void testDeleteMonitorStock_success() {
        // mock 数据
        MonitorStockDO dbMonitorStock = randomPojo(MonitorStockDO.class);
        monitorStockMapper.insert(dbMonitorStock);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbMonitorStock.getId();

        // 调用
        monitorStockService.deleteMonitorStock(id);
        // 校验数据不存在了
        assertNull(monitorStockMapper.selectById(id));
    }

    @Test
    public void testDeleteMonitorStock_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> monitorStockService.deleteMonitorStock(id), MONITOR_STOCK_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetMonitorStockPage() {
        // mock 数据
        MonitorStockDO dbMonitorStock = randomPojo(MonitorStockDO.class, o -> { // 等会查询到
            o.setRepairWarehouseStockId(null);
            o.setStockUpperLimit(null);
        });
        monitorStockMapper.insert(dbMonitorStock);
        // 测试 repairWarehouseStockId 不匹配
        monitorStockMapper.insert(cloneIgnoreId(dbMonitorStock, o -> o.setRepairWarehouseStockId(null)));
        // 测试 stockUpperLimit 不匹配
        monitorStockMapper.insert(cloneIgnoreId(dbMonitorStock, o -> o.setStockUpperLimit(null)));
        // 准备参数
        MonitorStockPageReqVO reqVO = new MonitorStockPageReqVO();
        reqVO.setRepairWarehouseStockId(null);
        reqVO.setStockUpperLimit(null);

        // 调用
        PageResult<MonitorStockDO> pageResult = monitorStockService.getMonitorStockPage(reqVO);
        // 断言
        assertEquals(1, pageResult.getTotal());
        assertEquals(1, pageResult.getList().size());
        assertPojoEquals(dbMonitorStock, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetMonitorStockList() {
        // mock 数据
        MonitorStockDO dbMonitorStock = randomPojo(MonitorStockDO.class, o -> { // 等会查询到
            o.setRepairWarehouseStockId(null);
            o.setStockUpperLimit(null);
        });
        monitorStockMapper.insert(dbMonitorStock);
        // 测试 repairWarehouseStockId 不匹配
        monitorStockMapper.insert(cloneIgnoreId(dbMonitorStock, o -> o.setRepairWarehouseStockId(null)));
        // 测试 stockUpperLimit 不匹配
        monitorStockMapper.insert(cloneIgnoreId(dbMonitorStock, o -> o.setStockUpperLimit(null)));
        // 准备参数
        MonitorStockExportReqVO reqVO = new MonitorStockExportReqVO();
        reqVO.setRepairWarehouseStockId(null);
        reqVO.setStockUpperLimit(null);

        // 调用
        List<MonitorStockDO> list = monitorStockService.getMonitorStockList(reqVO);
        // 断言
        assertEquals(1, list.size());
        assertPojoEquals(dbMonitorStock, list.get(0));
    }

}
