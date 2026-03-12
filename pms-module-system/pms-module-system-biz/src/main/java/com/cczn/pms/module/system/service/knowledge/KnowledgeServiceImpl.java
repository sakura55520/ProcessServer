package com.cczn.pms.module.system.service.knowledge;

import cn.hutool.core.util.StrUtil;
import com.cczn.pms.module.system.controller.admin.knowledge.vo.KnowledgeEqpRelationBaseVO;
import com.cczn.pms.module.system.convert.knowledge.KnowledgeEqpRelationConvert;
import com.cczn.pms.module.system.dal.dataobject.eqp.EqpDO;
import com.cczn.pms.module.system.dal.dataobject.knowledge.KnowledgeEqpRelationDO;
import com.cczn.pms.module.system.dal.mysql.eqp.EqpMapper;
import com.cczn.pms.module.system.dal.mysql.knowledge.KnowledgeEqpRelationMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.*;
import java.util.stream.Collectors;

import com.cczn.pms.module.system.controller.admin.knowledge.vo.*;
import com.cczn.pms.module.system.dal.dataobject.knowledge.KnowledgeDO;
import com.cczn.pms.framework.common.pojo.PageResult;

import com.cczn.pms.module.system.convert.knowledge.KnowledgeConvert;
import com.cczn.pms.module.system.dal.mysql.knowledge.KnowledgeMapper;

import static com.cczn.pms.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.cczn.pms.module.system.enums.ErrorCodeConstants.*;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;

/**
 * 知识内容 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
public class KnowledgeServiceImpl implements KnowledgeService {

    @Resource
    private KnowledgeMapper knowledgeMapper;

    @Resource
    private KnowledgeEqpRelationMapper knowledgeEqpRelationMapper;

    @Resource
    private EqpMapper eqpMapper;

    @Override
    @Transactional
    public Boolean createKnowledge(List<KnowledgeCreateReqVO> vo) {
        if (CollUtil.isEmpty(vo)) {
            return true;
        }
        Long warehouseId = vo.get(0).getWarehouseId();
        for (KnowledgeCreateReqVO createReqVO : vo) {
            // 插入
            KnowledgeDO knowledge = KnowledgeConvert.INSTANCE.convert(createReqVO);
            knowledgeMapper.insert(knowledge);
            // 保存知识与设备的关联
            saveKnowledgeEqpRelation(createReqVO.getEqpRelationList(), knowledge.getId());
        }

        // 以下逻辑用来判断设备与关键词是否唯一确定一条知识  不能就抛错

        KnowledgeMapperFindVO reqVO = new KnowledgeMapperFindVO().setWarehouseId(warehouseId);
        // 获取该知识库下所有的知识
        List<KnowledgeDO> knowledgeDOS = knowledgeMapper.selectWithoutContent(reqVO);
        for (KnowledgeCreateReqVO createReqVO : vo) {
            List<Long> eqpIds = createReqVO.getEqpRelationList().stream()
                    .map(KnowledgeEqpRelationBaseVO::getEqpId).collect(Collectors.toList());
            // 确认设备与关键词的唯一性
            validEqpKeyWordsUnique(createReqVO.getKeyWord(), eqpIds, knowledgeDOS);
        }
        return true;
    }

    /**
     * 校验设备与关键词的唯一性
     *
     * @param keyWord      关键词
     * @param eqpIds       设备
     * @param knowledgeDOS 某知识库下的所有知识
     */
    private void validEqpKeyWordsUnique(String keyWord, List<Long> eqpIds, List<KnowledgeDO> knowledgeDOS) {
        // <知识id,对象>
        Map<Long, KnowledgeDO> knowLedgeId_o = knowledgeDOS.stream().collect(Collectors.toMap(KnowledgeDO::getId, o -> o));
        List<Long> knowledgeIds = new ArrayList<>();
        // 获取与当前新增或修改知识同关键词的知识
        for (KnowledgeDO knowledgeDO : knowledgeDOS) {
            List<String> keyWords = StrUtil.split(keyWord, ",");
            // 关键词相同
            if (isSame(knowledgeDO.getKeyWord(), keyWords)) {
                knowledgeIds.add(knowledgeDO.getId());
            }
        }
        KnowledgeEqpRelationMapperFindVO relationReqVo = new KnowledgeEqpRelationMapperFindVO()
                .setKnowledgeIds(knowledgeIds).setEqpIds(eqpIds);
        // 获取该知识关联的设备与当前关键词存在关联的所有记录
        Map<Long, List<KnowledgeEqpRelationDO>> eqpId_relation = knowledgeEqpRelationMapper.selectList(relationReqVo)
                .stream().collect(Collectors.groupingBy(KnowledgeEqpRelationDO::getEqpId));
        for (Map.Entry<Long, List<KnowledgeEqpRelationDO>> longListEntry : eqpId_relation.entrySet()) {
            // 如果大于1  代表当前设备通过关键词能获取到两个知识 报错
            if (longListEntry.getValue().size() > 1) {
                Long knowledgeId = longListEntry.getValue().get(0).getKnowledgeId();
                String eqpName = longListEntry.getValue().get(0).getEqpName();
                KnowledgeDO knowledgeDO = knowLedgeId_o.get(knowledgeId);
                throw exception(KNOWLEDGE_NOT_UNIQUE, eqpName, knowledgeDO.getKeyWord());
            }
        }
    }

    /**
     * 设备与知识的关联
     *
     * @param eqpInfoList
     * @param knowledgeId
     */
    private void saveKnowledgeEqpRelation(List<KnowledgeEqpRelationBaseVO> eqpInfoList, Long knowledgeId) {
        if (CollUtil.isEmpty(eqpInfoList)) {
            throw exception(KNOWLEDGE_EQP_RELATION_NOT_EXISTS);
        }
        // 删除后新增
        knowledgeEqpRelationMapper.deleteByKnowledgeId(knowledgeId);
        for (KnowledgeEqpRelationBaseVO eqpInfo : eqpInfoList) {
            eqpInfo.setKnowledgeId(knowledgeId);
        }
        List<KnowledgeEqpRelationDO> relationDOS = KnowledgeEqpRelationConvert.INSTANCE.convertList01(eqpInfoList);
        knowledgeEqpRelationMapper.insertBatch(relationDOS);
    }

    @Override
    @Transactional
    public void updateKnowledge(KnowledgeUpdateReqVO updateReqVO) {
        // 校验存在
        validateKnowledgeExists(updateReqVO.getId());

        // 更新知识与设备的关联
        saveKnowledgeEqpRelation(updateReqVO.getEqpRelationList(), updateReqVO.getId());

        // 更新
        KnowledgeDO updateObj = KnowledgeConvert.INSTANCE.convert(updateReqVO);
        knowledgeMapper.updateById(updateObj);

        // 以下逻辑用来判断设备与关键词是否唯一确定一条知识  不能就抛错

        KnowledgeMapperFindVO reqVO = new KnowledgeMapperFindVO().setWarehouseId(updateObj.getWarehouseId());
        // 获取该知识库下所有的知识
        List<KnowledgeDO> knowledgeDOS = knowledgeMapper.selectWithoutContent(reqVO);
        List<Long> eqpIds = updateReqVO.getEqpRelationList().stream()
                .map(KnowledgeEqpRelationBaseVO::getEqpId).collect(Collectors.toList());
        // 确认设备与关键词的唯一性
        validEqpKeyWordsUnique(updateReqVO.getKeyWord(), eqpIds, knowledgeDOS);
    }

    @Override
    public void deleteKnowledge(Long id) {
        // 校验存在
        validateKnowledgeExists(id);

        // 删除
        knowledgeMapper.deleteById(id);
        // 删除关联
        knowledgeEqpRelationMapper.deleteByKnowledgeId(id);
    }

    private void validateKnowledgeExists(Long id) {
        if (knowledgeMapper.selectById(id) == null) {
            throw exception(KNOWLEDGE_NOT_EXISTS);
        }
    }

    @Override
    public List<KnowledgeDO> getKnowledge(List<Long> warehouseIds, Long eqpId, List<String> keyWords) {
        if (CollUtil.isEmpty(warehouseIds) || Objects.isNull(eqpId)) {
            return null;
        }
        KnowledgeMapperFindVO reqVO = new KnowledgeMapperFindVO().setEqpId(eqpId).setWarehouseIds(warehouseIds);
        // 获取所有知识后字符串匹配
        List<KnowledgeDO> knowledgeDOS = knowledgeMapper.selectWithoutContent(reqVO);
        // 匹配到关键词的知识id
        List<Long> matchKnowledgeIdList = new ArrayList<>();
        for (KnowledgeDO knowledgeDO : knowledgeDOS) {
            // 判断知识的关键词是否相同
            if (isSame(knowledgeDO.getKeyWord(), keyWords)) {
                matchKnowledgeIdList.add(knowledgeDO.getId());
            }
        }
        if (CollUtil.isEmpty(matchKnowledgeIdList)) {
            return null;
        }
//        // 根据知识库、设备、关键词找到多条知识 抛错
//        if (matchKnowledgeIdList.size() > 1) {
//            EqpDO eqpDO = eqpMapper.selectById(eqpId);
//            throw exception(KNOWLEDGE_NOT_UNIQUE, eqpDO.getEqpName(), keyWords);
//        }
        return knowledgeMapper.selectBatchIds(matchKnowledgeIdList);
    }

    /**
     * 判断关键词是否相同
     *
     * @param findKeyWord
     * @param keyWords
     * @return
     */
    private Boolean isSame(String findKeyWord, List<String> keyWords) {
        // 如果没有关键词 默认当作相同
        if (CollUtil.isEmpty(keyWords)){
            return true;
        }
        List<String> findKeyWords = StrUtil.split(findKeyWord, ",");
        findKeyWords.sort(Comparator.comparingLong(String::hashCode));
        keyWords.sort(Comparator.comparingLong(String::hashCode));
        // 排序后转字符串比较
        return keyWords.toString().equals(findKeyWords.toString());
    }


    @Override
    public PageResult<KnowledgeRespVO> getKnowledgePage(KnowledgePageReqVO pageReqVO) {
        PageResult<KnowledgeDO> pageRes = knowledgeMapper.selectPage(pageReqVO);
        PageResult<KnowledgeRespVO> res = KnowledgeConvert.INSTANCE.convertPage(pageRes);
        res.getList().parallelStream().forEach(this::fillEqpInfo);
        return res;
    }

    private void fillEqpInfo(KnowledgeRespVO vo) {
        KnowledgeEqpRelationMapperFindVO findVO = new KnowledgeEqpRelationMapperFindVO()
                .setKnowledgeIds(Collections.singletonList(vo.getId()));
        List<KnowledgeEqpRelationDO> relationDOList = knowledgeEqpRelationMapper.selectList(findVO);
        List<KnowledgeEqpRelationBaseVO> eqpInfo = KnowledgeEqpRelationConvert.INSTANCE.convertList02(relationDOList);
        vo.setEqpRelationList(eqpInfo);
    }

    @Override
    public KnowledgeRespVO getKnowledge(Long knowledgeId) {
        validateKnowledgeExists(knowledgeId);
        KnowledgeRespVO respVO = KnowledgeConvert.INSTANCE.convert(knowledgeMapper.selectById(knowledgeId));
        fillEqpInfo(respVO);
        return respVO;
    }
}
