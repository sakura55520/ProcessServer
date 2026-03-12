package com.cczn.pms.module.bpm.service.bpmprocesstree;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.mock.mockito.MockBean;

import javax.annotation.Resource;

import com.cczn.pms.framework.test.core.ut.BaseDbUnitTest;

import com.cczn.pms.module.bpm.controller.admin.bpmprocesstree.vo.*;
import com.cczn.pms.module.bpm.dal.dataobject.bpmprocesstree.BpmProcessTreeDO;
import com.cczn.pms.module.bpm.dal.mysql.bpmprocesstree.BpmProcessTreeMapper;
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
 * {@link BpmProcessTreeServiceImpl} 的单元测试类
 *
 * @author 管理员
 */
@Import(BpmProcessTreeServiceImpl.class)
public class BpmProcessTreeServiceImplTest extends BaseDbUnitTest {

    @Resource
    private BpmProcessTreeServiceImpl processTreeService;

    @Resource
    private BpmProcessTreeMapper processTreeMapper;

    @Test
    public void testCreateProcessTree_success() {
        // 准备参数
        BpmProcessTreeCreateReqVO reqVO = randomPojo(BpmProcessTreeCreateReqVO.class);

        // 调用
        Long processTreeId = processTreeService.createProcessTree(reqVO);
        // 断言
        assertNotNull(processTreeId);
        // 校验记录的属性是否正确
        BpmProcessTreeDO processTree = processTreeMapper.selectById(processTreeId);
        assertPojoEquals(reqVO, processTree);
    }

    @Test
    public void testUpdateProcessTree_success() {
        // mock 数据
        BpmProcessTreeDO dbProcessTree = randomPojo(BpmProcessTreeDO.class);
        processTreeMapper.insert(dbProcessTree);// @Sql: 先插入出一条存在的数据
        // 准备参数
        BpmProcessTreeUpdateReqVO reqVO = randomPojo(BpmProcessTreeUpdateReqVO.class, o -> {
            o.setId(dbProcessTree.getId()); // 设置更新的 ID
        });

        // 调用
        processTreeService.updateProcessTree(reqVO);
        // 校验是否更新正确
        BpmProcessTreeDO processTree = processTreeMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, processTree);
    }

    @Test
    public void testUpdateProcessTree_notExists() {
        // 准备参数
        BpmProcessTreeUpdateReqVO reqVO = randomPojo(BpmProcessTreeUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> processTreeService.updateProcessTree(reqVO), PROCESS_TREE_NOT_EXISTS);
    }

    @Test
    public void testDeleteProcessTree_success() {
        // mock 数据
        BpmProcessTreeDO dbProcessTree = randomPojo(BpmProcessTreeDO.class);
        processTreeMapper.insert(dbProcessTree);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbProcessTree.getId();

        // 调用
        processTreeService.deleteProcessTree(id);
       // 校验数据不存在了
       assertNull(processTreeMapper.selectById(id));
    }

    @Test
    public void testDeleteProcessTree_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> processTreeService.deleteProcessTree(id), PROCESS_TREE_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetProcessTreePage() {
       // mock 数据
       BpmProcessTreeDO dbProcessTree = randomPojo(BpmProcessTreeDO.class, o -> { // 等会查询到
           o.setName(null);
           o.setParentId(null);
           o.setSort(null);
           o.setStatus(null);
           o.setCreateTime(null);
           o.setDictValue(null);
           o.setDictType(null);
       });
       processTreeMapper.insert(dbProcessTree);
       // 测试 name 不匹配
       processTreeMapper.insert(cloneIgnoreId(dbProcessTree, o -> o.setName(null)));
       // 测试 parentId 不匹配
       processTreeMapper.insert(cloneIgnoreId(dbProcessTree, o -> o.setParentId(null)));
       // 测试 sort 不匹配
       processTreeMapper.insert(cloneIgnoreId(dbProcessTree, o -> o.setSort(null)));
       // 测试 status 不匹配
       processTreeMapper.insert(cloneIgnoreId(dbProcessTree, o -> o.setStatus(null)));
       // 测试 createTime 不匹配
       processTreeMapper.insert(cloneIgnoreId(dbProcessTree, o -> o.setCreateTime(null)));
       // 测试 dictValue 不匹配
       processTreeMapper.insert(cloneIgnoreId(dbProcessTree, o -> o.setDictValue(null)));
       // 测试 dictType 不匹配
       processTreeMapper.insert(cloneIgnoreId(dbProcessTree, o -> o.setDictType(null)));
       // 准备参数
       BpmProcessTreePageReqVO reqVO = new BpmProcessTreePageReqVO();
       reqVO.setName(null);
       reqVO.setParentId(null);
       reqVO.setSort(null);
       reqVO.setStatus(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setDictValue(null);
       reqVO.setDictType(null);

       // 调用
       PageResult<BpmProcessTreeDO> pageResult = processTreeService.getProcessTreePage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbProcessTree, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetProcessTreeList() {
       // mock 数据
       BpmProcessTreeDO dbProcessTree = randomPojo(BpmProcessTreeDO.class, o -> { // 等会查询到
           o.setName(null);
           o.setParentId(null);
           o.setSort(null);
           o.setStatus(null);
           o.setCreateTime(null);
           o.setDictValue(null);
           o.setDictType(null);
       });
       processTreeMapper.insert(dbProcessTree);
       // 测试 name 不匹配
       processTreeMapper.insert(cloneIgnoreId(dbProcessTree, o -> o.setName(null)));
       // 测试 parentId 不匹配
       processTreeMapper.insert(cloneIgnoreId(dbProcessTree, o -> o.setParentId(null)));
       // 测试 sort 不匹配
       processTreeMapper.insert(cloneIgnoreId(dbProcessTree, o -> o.setSort(null)));
       // 测试 status 不匹配
       processTreeMapper.insert(cloneIgnoreId(dbProcessTree, o -> o.setStatus(null)));
       // 测试 createTime 不匹配
       processTreeMapper.insert(cloneIgnoreId(dbProcessTree, o -> o.setCreateTime(null)));
       // 测试 dictValue 不匹配
       processTreeMapper.insert(cloneIgnoreId(dbProcessTree, o -> o.setDictValue(null)));
       // 测试 dictType 不匹配
       processTreeMapper.insert(cloneIgnoreId(dbProcessTree, o -> o.setDictType(null)));
       // 准备参数
       BpmProcessTreeExportReqVO reqVO = new BpmProcessTreeExportReqVO();
       reqVO.setName(null);
       reqVO.setParentId(null);
       reqVO.setSort(null);
       reqVO.setStatus(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setDictValue(null);
       reqVO.setDictType(null);

       // 调用
       List<BpmProcessTreeDO> list = processTreeService.getProcessTreeList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbProcessTree, list.get(0));
    }

}
