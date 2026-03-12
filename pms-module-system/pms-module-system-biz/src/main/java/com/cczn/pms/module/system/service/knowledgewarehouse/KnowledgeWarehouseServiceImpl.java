package com.cczn.pms.module.system.service.knowledgewarehouse;

import cn.hutool.core.convert.Convert;
import com.cczn.pms.module.system.controller.admin.knowledge.vo.KnowledgeMapperFindVO;
import com.cczn.pms.module.system.dal.dataobject.knowledge.KnowledgeDO;
import com.cczn.pms.module.system.dal.mysql.knowledge.KnowledgeMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import org.springframework.validation.annotation.Validated;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

import com.cczn.pms.module.system.controller.admin.knowledgewarehouse.vo.*;
import com.cczn.pms.module.system.dal.dataobject.knowledgewarehouse.KnowledgeWarehouseDO;
import com.cczn.pms.framework.common.pojo.PageResult;

import com.cczn.pms.module.system.convert.knowledgewarehouse.KnowledgeWarehouseConvert;
import com.cczn.pms.module.system.dal.mysql.knowledgewarehouse.KnowledgeWarehouseMapper;

import static com.cczn.pms.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.cczn.pms.module.system.enums.ErrorCodeConstants.*;

import cn.hutool.core.collection.CollUtil;

/**
 * 知识库 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
public class KnowledgeWarehouseServiceImpl implements KnowledgeWarehouseService {

    @Resource
    private KnowledgeWarehouseMapper knowledgeWarehouseMapper;

    @Resource
    private KnowledgeMapper knowledgeMapper;

    @Override
    public Long createKnowledgeWarehouse(KnowledgeWarehouseCreateReqVO createReqVO) {
        // 插入
        KnowledgeWarehouseDO knowledgeWarehouse = KnowledgeWarehouseConvert.INSTANCE.convert(createReqVO);
        knowledgeWarehouseMapper.insert(knowledgeWarehouse);
        // 返回
        return knowledgeWarehouse.getId();
    }

    @Override
    public void updateKnowledgeWarehouse(KnowledgeWarehouseUpdateReqVO updateReqVO) {
        // 校验存在
        validateKnowledgeWarehouseExists(updateReqVO.getId());
        // 更新
        KnowledgeWarehouseDO updateObj = KnowledgeWarehouseConvert.INSTANCE.convert(updateReqVO);
        updateObj.setModifyTime(LocalDateTime.now());
        knowledgeWarehouseMapper.updateById(updateObj);
    }

    @Override
    public void deleteKnowledgeWarehouse(Long id) {
        // 校验存在
        validateKnowledgeWarehouseExists(id);

        // 删除
        knowledgeWarehouseMapper.deleteById(id);
    }

    private void validateKnowledgeWarehouseExists(Long id) {
        if (knowledgeWarehouseMapper.selectById(id) == null) {
            throw exception(KNOWLEDGE_WAREHOUSE_NOT_EXISTS);
        }
    }

    @Override
    public List<KnowledgeWarehouseDO> getKnowledgeWarehouseList(Long eqpId) {
        if (Objects.isNull(eqpId)) {
            return Collections.emptyList();
        }
        // 根据设备找关联知识
        KnowledgeMapperFindVO reqVO = new KnowledgeMapperFindVO().setEqpId(eqpId);
        List<KnowledgeDO> knowledgeDOS = knowledgeMapper.selectWithoutContent(reqVO);
        List<Long> knowledgeIds = knowledgeDOS.stream().map(KnowledgeDO::getId).collect(Collectors.toList());
        if (CollUtil.isEmpty(knowledgeIds)) {
            return Collections.emptyList();
        }
        return knowledgeWarehouseMapper.selectByKnowledgeIds(knowledgeIds);
    }

    @Override
    public PageResult<KnowledgeWarehouseRespVO> getKnowledgeWarehousePage(KnowledgeWarehousePageReqVO pageReqVO) {
        PageResult<KnowledgeWarehouseDO> pageResult = knowledgeWarehouseMapper.selectPage(pageReqVO);
        PageResult<KnowledgeWarehouseRespVO> res = KnowledgeWarehouseConvert.INSTANCE.convertPage(pageResult);
        // 填充知识数量
        res.getList().forEach(this::fillCount);
        return res;
    }

    private void fillCount(KnowledgeWarehouseRespVO vo) {
        Long count = knowledgeMapper.selectCountByWarehouseId(vo.getId());
        vo.setKnowledgeCount(Convert.toInt(count));

    }

    @Override
    public Boolean changeStatus(Long warehouseId, Integer status) {
        KnowledgeWarehouseDO find = knowledgeWarehouseMapper.selectById(warehouseId);
        find.setStatus(status);
        knowledgeWarehouseMapper.updateById(find);
        return true;
    }
}
