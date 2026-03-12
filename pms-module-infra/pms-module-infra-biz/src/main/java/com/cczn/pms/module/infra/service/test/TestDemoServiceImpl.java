package com.cczn.pms.module.infra.service.test;

import com.cczn.pms.framework.common.exception.util.ServiceExceptionUtil;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.infra.controller.admin.test.vo.TestDemoCreateReqVO;
import com.cczn.pms.module.infra.controller.admin.test.vo.TestDemoExportReqVO;
import com.cczn.pms.module.infra.controller.admin.test.vo.TestDemoPageReqVO;
import com.cczn.pms.module.infra.controller.admin.test.vo.TestDemoUpdateReqVO;
import com.cczn.pms.module.infra.convert.test.TestDemoConvert;
import com.cczn.pms.module.infra.dal.dataobject.test.TestDemoDO;
import com.cczn.pms.module.infra.dal.mysql.test.TestDemoMapper;
import com.cczn.pms.module.infra.enums.ErrorCodeConstants;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.Collection;
import java.util.List;
import javax.annotation.Resource;

/**
 * 字典类型 Service 实现类
 *
 * PMS
 */
@Service
@Validated
public class TestDemoServiceImpl implements TestDemoService {

    @Resource
    private TestDemoMapper testDemoMapper;

    @Override
    public Long createTestDemo(TestDemoCreateReqVO createReqVO) {
        // 插入
        TestDemoDO testDemo = TestDemoConvert.INSTANCE.convert(createReqVO);
        testDemoMapper.insert(testDemo);
        // 返回
        return testDemo.getId();
    }

    @Override
    @CacheEvict(
            value = "test",
            key = "#updateReqVO.id"
    )
    public void updateTestDemo(TestDemoUpdateReqVO updateReqVO) {
        // 校验存在
        validateTestDemoExists(updateReqVO.getId());
        // 更新
        TestDemoDO updateObj = TestDemoConvert.INSTANCE.convert(updateReqVO);
        testDemoMapper.updateById(updateObj);
    }

    @Override
    @CacheEvict(
            value = "test",
            key = "#id"
    )
    public void deleteTestDemo(Long id) {
        // 校验存在
        validateTestDemoExists(id);
        // 删除
        testDemoMapper.deleteById(id);
    }

    private void validateTestDemoExists(Long id) {
        if (testDemoMapper.selectById(id) == null) {
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.TEST_DEMO_NOT_EXISTS);
        }
    }

    @Override
    @Cacheable(
            cacheNames = "test",
            key = "#id"
    )
    public TestDemoDO getTestDemo(Long id) {
        return testDemoMapper.selectById(id);
    }

    @Override
    public List<TestDemoDO> getTestDemoList(Collection<Long> ids) {
        return testDemoMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<TestDemoDO> getTestDemoPage(TestDemoPageReqVO pageReqVO) {
//        testDemoMapper.selectList2();
        return testDemoMapper.selectPage(pageReqVO);
    }

    @Override
    public List<TestDemoDO> getTestDemoList(TestDemoExportReqVO exportReqVO) {
        return testDemoMapper.selectList(exportReqVO);
    }

}
