package com.cczn.pms.module.bpm.service.bpmprocesstree;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.bpm.controller.admin.bpmprocesstree.vo.BpmProcessTreeCreateReqVO;
import com.cczn.pms.module.bpm.controller.admin.bpmprocesstree.vo.BpmProcessTreeExportReqVO;
import com.cczn.pms.module.bpm.controller.admin.bpmprocesstree.vo.BpmProcessTreePageReqVO;
import com.cczn.pms.module.bpm.controller.admin.bpmprocesstree.vo.BpmProcessTreeUpdateReqVO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmprocesstree.BpmProcessTreeDO;

import java.util.Collection;
import java.util.List;
import javax.validation.Valid;

/**
 * 过程分类树 Service 接口
 *
 * @author 管理员
 */
public interface BpmProcessTreeService {

    /**
     * 创建过程分类树
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createProcessTree(@Valid BpmProcessTreeCreateReqVO createReqVO);

    /**
     * 更新过程分类树
     *
     * @param updateReqVO 更新信息
     */
    void updateProcessTree(@Valid BpmProcessTreeUpdateReqVO updateReqVO);

    /**
     * 删除过程分类树
     *
     * @param id 编号
     */
    void deleteProcessTree(Long id);

    /**
     * 获得过程分类树
     *
     * @param id 编号
     * @return 过程分类树
     */
    BpmProcessTreeDO getProcessTree(Long id);

    /**
     * 获得过程分类树
     *
     * @return 过程分类树
     */
    List<BpmProcessTreeDO> getProcessAll();

    /**
     * 获得过程分类树列表
     *
     * @param ids 编号
     * @return 过程分类树列表
     */
    List<BpmProcessTreeDO> getProcessTreeList(Collection<Long> ids);

    /**
     * 获得过程分类树分页
     *
     * @param pageReqVO 分页查询
     * @return 过程分类树分页
     */
    PageResult<BpmProcessTreeDO> getProcessTreePage(BpmProcessTreePageReqVO pageReqVO);

    /**
     * 获得过程分类树列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 过程分类树列表
     */
    List<BpmProcessTreeDO> getProcessTreeList(BpmProcessTreeExportReqVO exportReqVO);

    /**
     * 获得过程分类树列表, 用于 App 常见流程
     *
     * @param exportReqVO 查询条件
     * @return 过程分类树列表
     */
    List<BpmProcessTreeDO> getAppProcessTreeList(BpmProcessTreeExportReqVO exportReqVO);

    BpmProcessTreeDO getProcessTreeNode(String dictType, String name);

    List<BpmProcessTreeDO> getProcessTreeNode(String dictType);

    List<BpmProcessTreeDO> getProcessOtherTreeList();
}
