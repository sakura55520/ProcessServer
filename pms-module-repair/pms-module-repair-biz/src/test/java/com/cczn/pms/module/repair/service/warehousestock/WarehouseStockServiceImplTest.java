package com.cczn.pms.module.repair.service.warehousestock;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.test.core.ut.BaseDbUnitTest;
import com.cczn.pms.module.repair.controller.admin.warehousestock.vo.WarehouseStockCreateReqVO;
import com.cczn.pms.module.repair.controller.admin.warehousestock.vo.WarehouseStockPageReqVO;
import com.cczn.pms.module.repair.controller.admin.warehousestock.vo.WarehouseStockRespVO;
import com.cczn.pms.module.repair.controller.admin.warehousestock.vo.WarehouseStockUpdateReqVO;
import com.cczn.pms.module.repair.dal.dataobject.warehousestock.WarehouseStockDO;
import com.cczn.pms.module.repair.dal.mysql.warehousestock.WarehouseStockMapper;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;

import javax.annotation.Resource;

import static com.cczn.pms.framework.common.util.object.ObjectUtils.cloneIgnoreId;
import static com.cczn.pms.framework.test.core.util.AssertUtils.assertPojoEquals;
import static com.cczn.pms.framework.test.core.util.AssertUtils.assertServiceException;
import static com.cczn.pms.framework.test.core.util.RandomUtils.randomLongId;
import static com.cczn.pms.framework.test.core.util.RandomUtils.randomPojo;
import static com.cczn.pms.module.system.enums.ErrorCodeConstants.WAREHOUSE_STOCK_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link WarehouseStockServiceImpl} 的单元测试类
 *
 * @author 管理员
 */
@Import(WarehouseStockServiceImpl.class)
public class WarehouseStockServiceImplTest extends BaseDbUnitTest {

    @Resource
    private WarehouseStockServiceImpl warehouseStockService;

    @Resource
    private WarehouseStockMapper warehouseStockMapper;

    @Test
    public void testCreateWarehouseStock_success() {
        // 准备参数
        WarehouseStockCreateReqVO reqVO = randomPojo(WarehouseStockCreateReqVO.class);

        // 调用
        Long warehouseStockId = warehouseStockService.createWarehouseStock(reqVO);
        // 断言
        assertNotNull(warehouseStockId);
        // 校验记录的属性是否正确
        WarehouseStockDO warehouseStock = warehouseStockMapper.selectById(warehouseStockId);
        assertPojoEquals(reqVO, warehouseStock);
    }

    @Test
    public void testUpdateWarehouseStock_success() {
        // mock 数据
        WarehouseStockDO dbWarehouseStock = randomPojo(WarehouseStockDO.class);
        warehouseStockMapper.insert(dbWarehouseStock);// @Sql: 先插入出一条存在的数据
        // 准备参数
        WarehouseStockUpdateReqVO reqVO = randomPojo(WarehouseStockUpdateReqVO.class, o -> {
            o.setId(dbWarehouseStock.getId()); // 设置更新的 ID
        });

        // 调用
        warehouseStockService.updateWarehouseStock(reqVO);
        // 校验是否更新正确
        WarehouseStockDO warehouseStock = warehouseStockMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, warehouseStock);
    }

    @Test
    public void testUpdateWarehouseStock_notExists() {
        // 准备参数
        WarehouseStockUpdateReqVO reqVO = randomPojo(WarehouseStockUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> warehouseStockService.updateWarehouseStock(reqVO), WAREHOUSE_STOCK_NOT_EXISTS);
    }

    @Test
    public void testDeleteWarehouseStock_success() {
        // mock 数据
        WarehouseStockDO dbWarehouseStock = randomPojo(WarehouseStockDO.class);
        warehouseStockMapper.insert(dbWarehouseStock);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbWarehouseStock.getId();

        // 调用
        warehouseStockService.deleteWarehouseStock(id);
        // 校验数据不存在了
        assertNull(warehouseStockMapper.selectById(id));
    }

    @Test
    public void testDeleteWarehouseStock_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> warehouseStockService.deleteWarehouseStock(id), WAREHOUSE_STOCK_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetWarehouseStockPage() {
        // mock 数据
        WarehouseStockDO dbWarehouseStock = randomPojo(WarehouseStockDO.class, o -> { // 等会查询到
            o.setWarehouseId(null);
            o.setRepairId(null);
            o.setStock(null);
        });
        warehouseStockMapper.insert(dbWarehouseStock);
        // 测试 warehouseId 不匹配
        warehouseStockMapper.insert(cloneIgnoreId(dbWarehouseStock, o -> o.setWarehouseId(null)));
        // 测试 repairId 不匹配
        warehouseStockMapper.insert(cloneIgnoreId(dbWarehouseStock, o -> o.setRepairId(null)));
        // 测试 stock 不匹配
        warehouseStockMapper.insert(cloneIgnoreId(dbWarehouseStock, o -> o.setStock(null)));
        // 准备参数
        WarehouseStockPageReqVO reqVO = new WarehouseStockPageReqVO();
        //reqVO.setWarehouseId(null);
        reqVO.setRepairId(null);
        reqVO.setStock(null);

        // 调用
        PageResult<WarehouseStockRespVO> pageResult = warehouseStockService.getWarehouseStockPage(reqVO);
        // 断言
        assertEquals(1, pageResult.getTotal());
        assertEquals(1, pageResult.getList().size());
        assertPojoEquals(dbWarehouseStock, pageResult.getList().get(0));
    }
//
//    @Test
//    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
//    public void testGetWarehouseStockList() {
//       // mock 数据
//       WarehouseStockDO dbWarehouseStock = randomPojo(WarehouseStockDO.class, o -> { // 等会查询到
//           o.setWarehouseId(null);
//           o.setRepairId(null);
//           o.setStock(null);
//       });
//       warehouseStockMapper.insert(dbWarehouseStock);
//       // 测试 warehouseId 不匹配
//       warehouseStockMapper.insert(cloneIgnoreId(dbWarehouseStock, o -> o.setWarehouseId(null)));
//       // 测试 repairId 不匹配
//       warehouseStockMapper.insert(cloneIgnoreId(dbWarehouseStock, o -> o.setRepairId(null)));
//       // 测试 stock 不匹配
//       warehouseStockMapper.insert(cloneIgnoreId(dbWarehouseStock, o -> o.setStock(null)));
//       // 准备参数
//       WarehouseStockExportReqVO reqVO = new WarehouseStockExportReqVO();
//       reqVO.setWarehouseId(null);
//       reqVO.setRepairId(null);
//       reqVO.setStock(null);
//
//       // 调用
//       List<WarehouseStockDO> list = warehouseStockService.getWarehouseStockList(reqVO);
//       // 断言
//       assertEquals(1, list.size());
//       assertPojoEquals(dbWarehouseStock, list.get(0));
//    }

}
