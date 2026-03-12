package com.cczn.pms.module.system.service.knowledgewarehouse;

import java.util.*;
import javax.validation.*;

import com.cczn.pms.module.system.controller.admin.knowledgewarehouse.vo.*;
import com.cczn.pms.module.system.dal.dataobject.knowledgewarehouse.KnowledgeWarehouseDO;
import com.cczn.pms.framework.common.pojo.PageResult;

/**
 * 知识库 Service 接口
 *
 * @author 管理员
 */
public interface KnowledgeWarehouseService {

    /**
     * 创建知识库
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createKnowledgeWarehouse(@Valid KnowledgeWarehouseCreateReqVO createReqVO);

    /**
     * 更新知识库
     *
     * @param updateReqVO 更新信息
     */
    void updateKnowledgeWarehouse(@Valid KnowledgeWarehouseUpdateReqVO updateReqVO);

    /**
     * 删除知识库
     *
     * @param id 编号
     */
    void deleteKnowledgeWarehouse(Long id);


    /**
     * 获得知识库列表
     *
     * @return 知识库列表
     */
    List<KnowledgeWarehouseDO> getKnowledgeWarehouseList(Long eqpId);

    /**
     * 获得知识库分页
     *
     * @param pageReqVO 分页查询
     * @return 知识库分页
     */
    PageResult<KnowledgeWarehouseRespVO> getKnowledgeWarehousePage(KnowledgeWarehousePageReqVO pageReqVO);

    Boolean changeStatus(Long warehouseId, Integer status);
}
