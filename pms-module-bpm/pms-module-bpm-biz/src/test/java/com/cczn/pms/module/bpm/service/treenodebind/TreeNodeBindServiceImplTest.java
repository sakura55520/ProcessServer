//package com.cczn.pms.module.bpm.service.treenodebind;
//
//import org.junit.jupiter.api.Disabled;
//import org.junit.jupiter.api.Test;
//
//import javax.annotation.Resource;
//
//import com.cczn.pms.framework.test.core.ut.BaseDbUnitTest;
//
//import com.cczn.pms.module.bpm.controller.admin.treenodebind.vo.*;
//import com.cczn.pms.module.bpm.dal.dataobject.treenodebind.TreeNodeBindDO;
//import com.cczn.pms.module.bpm.dal.mysql.treenodebind.TreeNodeBindMapper;
//import com.cczn.pms.framework.common.pojo.PageResult;
//
//import org.springframework.context.annotation.Import;
//import java.util.*;
//
//import static com.cczn.pms.module.bpm.enums.ErrorCodeConstants.*;
//import static com.cczn.pms.framework.test.core.util.AssertUtils.*;
//import static com.cczn.pms.framework.test.core.util.RandomUtils.*;
//import static com.cczn.pms.framework.common.util.date.LocalDateTimeUtils.*;
//import static com.cczn.pms.framework.common.util.object.ObjectUtils.*;
//import static org.junit.jupiter.api.Assertions.*;
//
///**
// * {@link TreeNodeBindServiceImpl} 的单元测试类
// *
// * @author 管理员
// */
//@Import(TreeNodeBindServiceImpl.class)
//public class TreeNodeBindServiceImplTest extends BaseDbUnitTest {
//
//    @Resource
//    private TreeNodeBindServiceImpl treeNodeBindService;
//
//    @Resource
//    private TreeNodeBindMapper treeNodeBindMapper;
//
//    @Test
//    public void testCreateTreeNodeBind_success() {
//        // 准备参数
//        TreeNodeBindCreateReqVO reqVO = randomPojo(TreeNodeBindCreateReqVO.class);
//
//        // 调用
//        Long treeNodeBindId = treeNodeBindService.createTreeNodeBind(reqVO);
//        // 断言
//        assertNotNull(treeNodeBindId);
//        // 校验记录的属性是否正确
//        TreeNodeBindDO treeNodeBind = treeNodeBindMapper.selectById(treeNodeBindId);
//        assertPojoEquals(reqVO, treeNodeBind);
//    }
//
//    @Test
//    public void testUpdateTreeNodeBind_success() {
//        // mock 数据
//        TreeNodeBindDO dbTreeNodeBind = randomPojo(TreeNodeBindDO.class);
//        treeNodeBindMapper.insert(dbTreeNodeBind);// @Sql: 先插入出一条存在的数据
//        // 准备参数
//        TreeNodeBindUpdateReqVO reqVO = randomPojo(TreeNodeBindUpdateReqVO.class, o -> {
//            o.setId(dbTreeNodeBind.getId()); // 设置更新的 ID
//        });
//
//        // 调用
//        treeNodeBindService.updateTreeNodeBind(reqVO);
//        // 校验是否更新正确
//        TreeNodeBindDO treeNodeBind = treeNodeBindMapper.selectById(reqVO.getId()); // 获取最新的
//        assertPojoEquals(reqVO, treeNodeBind);
//    }
//
//    @Test
//    public void testUpdateTreeNodeBind_notExists() {
//        // 准备参数
//        TreeNodeBindUpdateReqVO reqVO = randomPojo(TreeNodeBindUpdateReqVO.class);
//
//        // 调用, 并断言异常
//        assertServiceException(() -> treeNodeBindService.updateTreeNodeBind(reqVO), TREE_NODE_BIND_NOT_EXISTS);
//    }
//
//    @Test
//    public void testDeleteTreeNodeBind_success() {
//        // mock 数据
//        TreeNodeBindDO dbTreeNodeBind = randomPojo(TreeNodeBindDO.class);
//        treeNodeBindMapper.insert(dbTreeNodeBind);// @Sql: 先插入出一条存在的数据
//        // 准备参数
//        Long id = dbTreeNodeBind.getId();
//
//        // 调用
//        treeNodeBindService.deleteTreeNodeBind(id);
//       // 校验数据不存在了
//       assertNull(treeNodeBindMapper.selectById(id));
//    }
//
//    @Test
//    public void testDeleteTreeNodeBind_notExists() {
//        // 准备参数
//        Long id = randomLongId();
//
//        // 调用, 并断言异常
//        assertServiceException(() -> treeNodeBindService.deleteTreeNodeBind(id), TREE_NODE_BIND_NOT_EXISTS);
//    }
//
//    @Test
//    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
//    public void testGetTreeNodeBindPage() {
//       // mock 数据
//       TreeNodeBindDO dbTreeNodeBind = randomPojo(TreeNodeBindDO.class, o -> { // 等会查询到
//           o.setName(null);
//           o.setModelKey(null);
//           o.setDescription(null);
//           o.setCreateTime(null);
//           o.setProcessTreeId(null);
//       });
//       treeNodeBindMapper.insert(dbTreeNodeBind);
//       // 测试 name 不匹配
//       treeNodeBindMapper.insert(cloneIgnoreId(dbTreeNodeBind, o -> o.setName(null)));
//       // 测试 modelId 不匹配
//       treeNodeBindMapper.insert(cloneIgnoreId(dbTreeNodeBind, o -> o.setModelKey(null)));
//       // 测试 description 不匹配
//       treeNodeBindMapper.insert(cloneIgnoreId(dbTreeNodeBind, o -> o.setDescription(null)));
//       // 测试 createTime 不匹配
//       treeNodeBindMapper.insert(cloneIgnoreId(dbTreeNodeBind, o -> o.setCreateTime(null)));
//       // 测试 bpmProcessTreeId 不匹配
//       treeNodeBindMapper.insert(cloneIgnoreId(dbTreeNodeBind, o -> o.setProcessTreeId(null)));
//       // 准备参数
//       TreeNodeBindPageReqVO reqVO = new TreeNodeBindPageReqVO();
//       reqVO.setName(null);
////       reqVO.setModelId(null);
//       reqVO.setDescription(null);
//       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
//       reqVO.setProcessTreeId(null);
//
//       // 调用
//       PageResult<TreeNodeBindRespVO> pageResult = treeNodeBindService.getTreeNodeBindPage(reqVO);
//       // 断言
//       assertEquals(1, pageResult.getTotal());
//       assertEquals(1, pageResult.getList().size());
//       assertPojoEquals(dbTreeNodeBind, pageResult.getList().get(0));
//    }
//
//    @Test
//    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
//    public void testGetTreeNodeBindList() {
//       // mock 数据
//       TreeNodeBindDO dbTreeNodeBind = randomPojo(TreeNodeBindDO.class, o -> { // 等会查询到
//           o.setName(null);
//           o.setModelKey(null);
//           o.setDescription(null);
//           o.setCreateTime(null);
//           o.setProcessTreeId(null);
//       });
//       treeNodeBindMapper.insert(dbTreeNodeBind);
//       // 测试 name 不匹配
//       treeNodeBindMapper.insert(cloneIgnoreId(dbTreeNodeBind, o -> o.setName(null)));
//       // 测试 modelId 不匹配
//       treeNodeBindMapper.insert(cloneIgnoreId(dbTreeNodeBind, o -> o.setModelKey(null)));
//       // 测试 description 不匹配
//       treeNodeBindMapper.insert(cloneIgnoreId(dbTreeNodeBind, o -> o.setDescription(null)));
//       // 测试 createTime 不匹配
//       treeNodeBindMapper.insert(cloneIgnoreId(dbTreeNodeBind, o -> o.setCreateTime(null)));
//       // 测试 bpmProcessTreeId 不匹配
//       treeNodeBindMapper.insert(cloneIgnoreId(dbTreeNodeBind, o -> o.setProcessTreeId(null)));
//       // 准备参数
//       TreeNodeBindExportReqVO reqVO = new TreeNodeBindExportReqVO();
//       reqVO.setName(null);
////       reqVO.setModelId(null);
//       reqVO.setDescription(null);
//       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
//       reqVO.setProcessTreeId(null);
//
//       // 调用
//       List<TreeNodeBindDO> list = treeNodeBindService.getTreeNodeBindList(reqVO);
//       // 断言
//       assertEquals(1, list.size());
//       assertPojoEquals(dbTreeNodeBind, list.get(0));
//    }
//
//}
