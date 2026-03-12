package com.cczn.pms.module.system.service.knowledgetree;

import com.cczn.pms.module.system.controller.admin.knowledgetree.vo.KnowledgeTreeCreateReqVO;
import com.cczn.pms.module.system.controller.admin.knowledgetree.vo.KnowledgeTreeRespVO;
import com.cczn.pms.module.system.controller.admin.knowledgetree.vo.KnowledgeTreeUpdateReqVO;

import javax.validation.Valid;
import java.util.List;

/**
 * 知识库所属树 Service 接口
 *
 * @author 管理员
 */
public interface KnowledgeTreeService {

    /**
     * 创建知识库所属树
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createKnowledgeTree(@Valid KnowledgeTreeCreateReqVO createReqVO);

    /**
     * 更新知识库所属树
     *
     * @param updateReqVO 更新信息
     */
    void updateKnowledgeTree(@Valid KnowledgeTreeUpdateReqVO updateReqVO);

    /**
     * 删除知识库所属树
     *
     * @param id 编号
     */
    void deleteKnowledgeTree(Long id);


    List<KnowledgeTreeRespVO> getKnowledgeTree();
}
