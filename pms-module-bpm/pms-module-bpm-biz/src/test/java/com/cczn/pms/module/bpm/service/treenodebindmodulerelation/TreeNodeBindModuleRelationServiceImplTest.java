package com.cczn.pms.module.bpm.service.treenodebindmodulerelation;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.mock.mockito.MockBean;

import javax.annotation.Resource;

import com.cczn.pms.framework.test.core.ut.BaseDbUnitTest;

import com.cczn.pms.module.bpm.controller.admin.treenodebindmodulerelation.vo.*;
import com.cczn.pms.module.bpm.dal.dataobject.treenodebindmodulerelation.TreeNodeBindModuleRelationDO;
import com.cczn.pms.module.bpm.dal.mysql.treenodebindmodulerelation.TreeNodeBindModuleRelationMapper;
import com.cczn.pms.framework.common.pojo.PageResult;

import javax.annotation.Resource;
import org.springframework.context.annotation.Import;
import java.util.*;
import java.time.LocalDateTime;

import static cn.hutool.core.util.RandomUtil.*;
import static com.cczn.pms.module.bpm.enums.ErrorCodeConstants.*;
import static com.cczn.pms.framework.test.core.util.AssertUtils.*;
import static com.cczn.pms.framework.test.core.util.RandomUtils.*;
import static com.cczn.pms.framework.common.util.date.LocalDateTimeUtils.*;
import static com.cczn.pms.framework.common.util.object.ObjectUtils.*;
import static com.cczn.pms.framework.common.util.date.DateUtils.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * {@link TreeNodeBindModuleRelationServiceImpl} 的单元测试类
 *
 * @author 管理员
 */
@Import(TreeNodeBindModuleRelationServiceImpl.class)
public class TreeNodeBindModuleRelationServiceImplTest extends BaseDbUnitTest {

    @Resource
    private TreeNodeBindModuleRelationServiceImpl treeNodeBindModuleRelationService;

    @Resource
    private TreeNodeBindModuleRelationMapper treeNodeBindModuleRelationMapper;

    @Test
    public void testCreateTreeNodeBindModuleRelation_success() {
        // 准备参数
        TreeNodeBindModuleRelationCreateReqVO reqVO = randomPojo(TreeNodeBindModuleRelationCreateReqVO.class);

        // 调用
        Long treeNodeBindModuleRelationId = treeNodeBindModuleRelationService.createTreeNodeBindModuleRelation(reqVO);
        // 断言
        assertNotNull(treeNodeBindModuleRelationId);
        // 校验记录的属性是否正确
        TreeNodeBindModuleRelationDO treeNodeBindModuleRelation = treeNodeBindModuleRelationMapper.selectById(treeNodeBindModuleRelationId);
        assertPojoEquals(reqVO, treeNodeBindModuleRelation);
    }

    @Test
    public void testUpdateTreeNodeBindModuleRelation_success() {
        // mock 数据
        TreeNodeBindModuleRelationDO dbTreeNodeBindModuleRelation = randomPojo(TreeNodeBindModuleRelationDO.class);
        treeNodeBindModuleRelationMapper.insert(dbTreeNodeBindModuleRelation);// @Sql: 先插入出一条存在的数据
        // 准备参数
        TreeNodeBindModuleRelationUpdateReqVO reqVO = randomPojo(TreeNodeBindModuleRelationUpdateReqVO.class, o -> {
            o.setId(dbTreeNodeBindModuleRelation.getId()); // 设置更新的 ID
        });

        // 调用
        treeNodeBindModuleRelationService.updateTreeNodeBindModuleRelation(reqVO);
        // 校验是否更新正确
        TreeNodeBindModuleRelationDO treeNodeBindModuleRelation = treeNodeBindModuleRelationMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, treeNodeBindModuleRelation);
    }

    @Test
    public void testUpdateTreeNodeBindModuleRelation_notExists() {
        // 准备参数
        TreeNodeBindModuleRelationUpdateReqVO reqVO = randomPojo(TreeNodeBindModuleRelationUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> treeNodeBindModuleRelationService.updateTreeNodeBindModuleRelation(reqVO), TREE_NODE_BIND_MODULE_RELATION_NOT_EXISTS);
    }

    @Test
    public void testDeleteTreeNodeBindModuleRelation_success() {
        // mock 数据
        TreeNodeBindModuleRelationDO dbTreeNodeBindModuleRelation = randomPojo(TreeNodeBindModuleRelationDO.class);
        treeNodeBindModuleRelationMapper.insert(dbTreeNodeBindModuleRelation);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbTreeNodeBindModuleRelation.getId();

        // 调用
        treeNodeBindModuleRelationService.deleteTreeNodeBindModuleRelation(id);
       // 校验数据不存在了
       assertNull(treeNodeBindModuleRelationMapper.selectById(id));
    }

    @Test
    public void testDeleteTreeNodeBindModuleRelation_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> treeNodeBindModuleRelationService.deleteTreeNodeBindModuleRelation(id), TREE_NODE_BIND_MODULE_RELATION_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetTreeNodeBindModuleRelationPage() {
       // mock 数据
       TreeNodeBindModuleRelationDO dbTreeNodeBindModuleRelation = randomPojo(TreeNodeBindModuleRelationDO.class, o -> { // 等会查询到
           o.setEqpId(null);
           o.setEqpName(null);
           o.setCreateTime(null);
           o.setTreeNodeBindId(null);
       });
       treeNodeBindModuleRelationMapper.insert(dbTreeNodeBindModuleRelation);
       // 测试 eqpId 不匹配
       treeNodeBindModuleRelationMapper.insert(cloneIgnoreId(dbTreeNodeBindModuleRelation, o -> o.setEqpId(null)));
       // 测试 eqpName 不匹配
       treeNodeBindModuleRelationMapper.insert(cloneIgnoreId(dbTreeNodeBindModuleRelation, o -> o.setEqpName(null)));
       // 测试 createTime 不匹配
       treeNodeBindModuleRelationMapper.insert(cloneIgnoreId(dbTreeNodeBindModuleRelation, o -> o.setCreateTime(null)));
       // 测试 treeNodeBindId 不匹配
       treeNodeBindModuleRelationMapper.insert(cloneIgnoreId(dbTreeNodeBindModuleRelation, o -> o.setTreeNodeBindId(null)));
       // 准备参数
       TreeNodeBindModuleRelationPageReqVO reqVO = new TreeNodeBindModuleRelationPageReqVO();
       reqVO.setEqpId(null);
       reqVO.setEqpName(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setTreeNodeBindId(null);

       // 调用
       PageResult<TreeNodeBindModuleRelationDO> pageResult = treeNodeBindModuleRelationService.getTreeNodeBindModuleRelationPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbTreeNodeBindModuleRelation, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetTreeNodeBindModuleRelationList() {
       // mock 数据
       TreeNodeBindModuleRelationDO dbTreeNodeBindModuleRelation = randomPojo(TreeNodeBindModuleRelationDO.class, o -> { // 等会查询到
           o.setEqpId(null);
           o.setEqpName(null);
           o.setCreateTime(null);
           o.setTreeNodeBindId(null);
       });
       treeNodeBindModuleRelationMapper.insert(dbTreeNodeBindModuleRelation);
       // 测试 eqpId 不匹配
       treeNodeBindModuleRelationMapper.insert(cloneIgnoreId(dbTreeNodeBindModuleRelation, o -> o.setEqpId(null)));
       // 测试 eqpName 不匹配
       treeNodeBindModuleRelationMapper.insert(cloneIgnoreId(dbTreeNodeBindModuleRelation, o -> o.setEqpName(null)));
       // 测试 createTime 不匹配
       treeNodeBindModuleRelationMapper.insert(cloneIgnoreId(dbTreeNodeBindModuleRelation, o -> o.setCreateTime(null)));
       // 测试 treeNodeBindId 不匹配
       treeNodeBindModuleRelationMapper.insert(cloneIgnoreId(dbTreeNodeBindModuleRelation, o -> o.setTreeNodeBindId(null)));
       // 准备参数
       TreeNodeBindModuleRelationExportReqVO reqVO = new TreeNodeBindModuleRelationExportReqVO();
       reqVO.setEqpId(null);
       reqVO.setEqpName(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setTreeNodeBindId(null);

       // 调用
       List<TreeNodeBindModuleRelationDO> list = treeNodeBindModuleRelationService.getTreeNodeBindModuleRelationList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbTreeNodeBindModuleRelation, list.get(0));
    }

}
