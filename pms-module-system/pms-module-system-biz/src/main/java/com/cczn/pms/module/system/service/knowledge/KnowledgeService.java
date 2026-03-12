package com.cczn.pms.module.system.service.knowledge;

import java.util.*;
import javax.validation.*;

import com.cczn.pms.module.system.controller.admin.knowledge.vo.*;
import com.cczn.pms.module.system.dal.dataobject.knowledge.KnowledgeDO;
import com.cczn.pms.framework.common.pojo.PageResult;

/**
 * 知识内容 Service 接口
 *
 * @author 管理员
 */
public interface KnowledgeService {

    /**
     * 创建知识内容
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Boolean createKnowledge(@Valid List<KnowledgeCreateReqVO> createReqVO);

    /**
     * 更新知识内容
     *
     * @param updateReqVO 更新信息
     */
    void updateKnowledge(@Valid KnowledgeUpdateReqVO updateReqVO);

    /**
     * 删除知识内容
     *
     * @param id 编号
     */
    void deleteKnowledge(Long id);

    /**
     * 获得知识内容
     *
     * @return 知识内容
     */
    List<KnowledgeDO> getKnowledge(List<Long> warehouseIds, Long eqpId, List<String> keyWords);

    /**
     * 获得知识内容
     *
     * @return 知识内容
     */
    KnowledgeRespVO getKnowledge(Long knowledgeId);


    /**
     * 获得知识内容分页
     *
     * @param pageReqVO 分页查询
     * @return 知识内容分页
     */
    PageResult<KnowledgeRespVO> getKnowledgePage(KnowledgePageReqVO pageReqVO);

}
