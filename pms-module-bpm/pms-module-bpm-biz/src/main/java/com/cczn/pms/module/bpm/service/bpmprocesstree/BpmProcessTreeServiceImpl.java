package com.cczn.pms.module.bpm.service.bpmprocesstree;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.datapermission.core.annotation.DataPermission;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.module.bpm.controller.admin.bpmprocesstree.vo.BpmProcessTreeCreateReqVO;
import com.cczn.pms.module.bpm.controller.admin.bpmprocesstree.vo.BpmProcessTreeExportReqVO;
import com.cczn.pms.module.bpm.controller.admin.bpmprocesstree.vo.BpmProcessTreePageReqVO;
import com.cczn.pms.module.bpm.controller.admin.bpmprocesstree.vo.BpmProcessTreeUpdateReqVO;
import com.cczn.pms.module.bpm.controller.admin.definition.vo.model.BpmModelPageItemRespVO;
import com.cczn.pms.module.bpm.controller.admin.definition.vo.model.BpmModelPageReqVO;
import com.cczn.pms.module.bpm.convert.bpmprocesstree.BpmProcessTreeConvert;
import com.cczn.pms.module.bpm.dal.dataobject.bpmprocesstree.BpmProcessTreeDO;
import com.cczn.pms.module.bpm.dal.mysql.bpmprocesstree.BpmProcessTreeMapper;
import com.cczn.pms.module.bpm.service.definition.BpmModelService;
import com.cczn.pms.module.system.dal.dataobject.dict.DictDataDO;
import com.cczn.pms.module.system.service.dict.DictDataService;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.*;
import java.util.stream.Collectors;
import javax.annotation.Resource;

import static com.cczn.pms.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.cczn.pms.module.bpm.enums.ErrorCodeConstants.PROCESS_TREE_NOT_EXISTS;

/**
 * 过程分类树 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
public class BpmProcessTreeServiceImpl implements BpmProcessTreeService {

    @Resource
    private BpmProcessTreeMapper processTreeMapper;

    @Resource
    private BpmModelService bpmModelService;

    @Override
    public Long createProcessTree(BpmProcessTreeCreateReqVO createReqVO) {
        // 插入
        BpmProcessTreeDO processTree = BpmProcessTreeConvert.INSTANCE.convert(createReqVO);
        processTreeMapper.insert(processTree);
        // 返回
        return processTree.getId();
    }

    @Resource
    private DictDataService dictDataService;

    @DataPermission(enable = false)
    public Set<String> getFlowNames() {
        List<DictDataDO> dictDataDOS = dictDataService.getEnabledDictDataListByType("app_flow_list");
        Set<String> flowNames = new HashSet<>();
        if (dictDataDOS != null) {
            flowNames = dictDataDOS.stream().map(DictDataDO::getValue).collect(Collectors.toSet());
        }
        return flowNames;
    }

    @Override
    public void updateProcessTree(BpmProcessTreeUpdateReqVO updateReqVO) {
        // 校验存在
        validateProcessTreeExists(updateReqVO.getId());
        // 更新
        BpmProcessTreeDO updateObj = BpmProcessTreeConvert.INSTANCE.convert(updateReqVO);
        processTreeMapper.updateById(updateObj);
    }

    @Override
    public void deleteProcessTree(Long id) {
        // 校验存在
        validateProcessTreeExists(id);
        // 删除
        processTreeMapper.deleteById(id);

        // 删除分组树下的流程
//        deleteProcessInstance(id);

    }

    /**
     * 删除分组树下流程
     *
     * @param id
     */
    private void deleteProcessInstance(Long id) {
        BpmModelPageReqVO reqVO = new BpmModelPageReqVO();
        reqVO.setProcessTreeId(id);
        reqVO.setPageNo(1);
        reqVO.setPageSize(Integer.MAX_VALUE);
        // 查出所有该分组下的流程
        PageResult<BpmModelPageItemRespVO> modelPage = bpmModelService.getModelPage(reqVO);
        for (BpmModelPageItemRespVO processInstance : modelPage.getList()) {
            bpmModelService.deleteModel(processInstance.getId());
        }

    }

    private void validateProcessTreeExists(Long id) {
        if (processTreeMapper.selectById(id) == null) {
            throw exception(PROCESS_TREE_NOT_EXISTS);
        }
    }

    @Override
    public BpmProcessTreeDO getProcessTree(Long id) {
        return processTreeMapper.selectById(id);
    }

    @Override
    public List<BpmProcessTreeDO> getProcessAll() {
        return processTreeMapper.selectList();
    }

    @Override
    public List<BpmProcessTreeDO> getProcessTreeList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return ListUtil.empty();
        }
        return processTreeMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<BpmProcessTreeDO> getProcessTreePage(BpmProcessTreePageReqVO pageReqVO) {
        return processTreeMapper.selectPage(pageReqVO);
    }

    @Override
    public List<BpmProcessTreeDO> getProcessTreeList(BpmProcessTreeExportReqVO exportReqVO) {
        return processTreeMapper.selectList(exportReqVO);
    }

    @Override
    public List<BpmProcessTreeDO> getAppProcessTreeList(BpmProcessTreeExportReqVO exportReqVO) {
        Set<String> getFlowNames = getFlowNames();
        List<BpmProcessTreeDO> l = processTreeMapper.selectList(exportReqVO);
        l = l.stream().filter(x -> getFlowNames.contains(x.getName())).collect(Collectors.toList());
        return l;
    }

    @Override
    public BpmProcessTreeDO getProcessTreeNode(String dictType, String dictValue) {
        return processTreeMapper.selectByName(dictType, dictValue);
    }

    @Override
    public List<BpmProcessTreeDO> getProcessTreeNode(String dictType) {
        return processTreeMapper.selectByType(dictType);
    }

    @Override
    public List<BpmProcessTreeDO> getProcessOtherTreeList() {
        BpmProcessTreeDO treeDO = processTreeMapper.selectOne(new LambdaQueryWrapperX<BpmProcessTreeDO>().eq(BpmProcessTreeDO::getDictValue, "其他流程"));
        if (Objects.isNull(treeDO)){
            throw new NullPointerException("其他流程过程树不存在");
        }
        return processTreeMapper.selectParent(treeDO.getId());
    }
}
