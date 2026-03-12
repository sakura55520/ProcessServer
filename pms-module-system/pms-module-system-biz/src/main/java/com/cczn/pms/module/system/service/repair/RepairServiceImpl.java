package com.cczn.pms.module.system.service.repair;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cczn.pms.framework.common.exception.enums.GlobalErrorCodeConstants;
import com.cczn.pms.framework.common.exception.util.ServiceExceptionUtil;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.module.infra.api.file.FileApi;
import com.cczn.pms.module.infra.api.file.dto.FileDTO;
import com.cczn.pms.module.system.api.repair.dto.RepairInfoDTO;
import com.cczn.pms.module.system.controller.admin.repair.vo.repair.*;
import com.cczn.pms.module.system.convert.repair.*;
import com.cczn.pms.module.system.dal.dataobject.eqp.EqpDO;
import com.cczn.pms.module.system.dal.dataobject.repair.RepairDO;
import com.cczn.pms.module.system.dal.dataobject.repair.RepairRelationCategoryDO;
import com.cczn.pms.module.system.dal.dataobject.repair.RepairRelationModuleDO;
import com.cczn.pms.module.system.dal.dataobject.repair.RepairRelationReplaceDO;
import com.cczn.pms.module.system.dal.mysql.eqp.EqpMapper;
import com.cczn.pms.module.system.dal.mysql.eqp.EqpModuleMapper;
import com.cczn.pms.module.system.dal.mysql.repair.RepairMapper;
import com.cczn.pms.module.system.dal.mysql.repair.RepairRelationCategoryMapper;
import com.cczn.pms.module.system.dal.mysql.repair.RepairRelationModuleMapper;
import com.cczn.pms.module.system.dal.mysql.repair.RepairRelationReplaceMapper;
import com.cczn.pms.module.system.enums.ErrorCodeConstants;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

import static com.cczn.pms.framework.common.exception.util.ServiceExceptionUtil.exception;

@Service
@Slf4j
public class RepairServiceImpl implements RepairService {

    @Resource
    private RepairMapper repairMapper;

    @Resource
    private RepairRelationModuleMapper repairRelationModuleMapper;

    @Resource
    private RepairRelationCategoryMapper repairRelationCategoryMapper;

    @Resource
    private RepairRelationReplaceMapper repairRelationReplaceMapper;

    @Resource
    private FileApi fileApi;

    @Resource
    private EqpMapper eqpMapper;

    @Resource
    private EqpModuleMapper eqpModuleMapper;

    /**
     * 创建配件
     *
     * @param repairVo 配件信息
     * @return 配件编号
     */
    @Override
    @Transactional
    public Long createRepair(RepairVo repairVo) {

        //新增配件
        RepairDO repairDO = RepairConvert.INSTANCE.convert(repairVo);
        setRepairFileInfoIds(repairDO, repairVo);
        repairMapper.insert(repairDO);

        //新增关联设备
        insertRepairRelationModule(repairDO.getId(), repairVo.getEqpModules());

        //新增配件类型
        insertRepairRelationCategory(repairDO.getId(), repairVo.getCategoryVos());

        //新增替代配件
        if (!CollectionUtils.isEmpty(repairVo.getReplacePartInfos())) {
            insertRepairRelationReplace(repairDO.getId(), repairVo.getReplacePartInfos());
        }

        return repairDO.getId();
    }

    //转换文档ID
    private void setRepairFileInfoIds(RepairDO repairDO, RepairVo repairVo) {

        if (!CollectionUtils.isEmpty(repairVo.getRepairPhotos())) {
            repairDO.setRepairPhoto(repairVo.getRepairPhotos().stream().map(RepairFileInfoVo::getId).collect(Collectors.toList()));
        } else {
            repairDO.setRepairPhoto(new ArrayList<>());
        }

        if (!CollectionUtils.isEmpty(repairVo.getRepairDocuments())) {
            repairDO.setRepairDocument(repairVo.getRepairDocuments().stream().map(RepairFileInfoVo::getId).collect(Collectors.toList()));
        } else {
            repairDO.setRepairDocument(new ArrayList<>());
        }

        if (!CollectionUtils.isEmpty(repairVo.getApprovalDocuments())) {
            repairDO.setApprovalDocument(repairVo.getApprovalDocuments().stream().map(RepairFileInfoVo::getId).collect(Collectors.toList()));
        } else {
            repairDO.setApprovalDocument(new ArrayList<>());
        }

    }


    /**
     * 新增配件与设备关系
     *
     * @param repairId
     * @param repairRelationModuleVos
     */
    private void insertRepairRelationModule(Long repairId, List<RepairRelationModuleVo> repairRelationModuleVos) {

        List<RepairRelationModuleDO> repairRelationModuleDOS = RepairRelationModuleConvert.INSTANCE.convertList(repairRelationModuleVos);
        repairRelationModuleDOS.forEach(repairRelationModuleDO -> {
            repairRelationModuleDO.setRepairId(repairId);
        });

        repairRelationModuleMapper.insertBatch(repairRelationModuleDOS);

    }

    /**
     * 新增设备 与 类型关联
     *
     * @param repairId
     * @param relationCategoryVos
     */
    private void insertRepairRelationCategory(Long repairId, List<RepairRelationCategoryVo> relationCategoryVos) {

        List<RepairRelationCategoryDO> categoryDOS = RepairRelationCategoryConvert.INSTANCE.convertList(relationCategoryVos);
        categoryDOS.forEach(repairRelationCategoryDO -> {
            repairRelationCategoryDO.setId(null);
            repairRelationCategoryDO.setRepairId(repairId);
        });
        repairRelationCategoryMapper.insertBatch(categoryDOS);

    }

    /**
     * 新增配件 对替代配件
     *
     * @param repairId
     * @param replacePartInfo
     */
    private void insertRepairRelationReplace(Long repairId, List<RepairRelationReplaceVo> replacePartInfo) {

        List<RepairRelationReplaceDO> repairRelationReplaceDOS = RepairRelationReplaceConvert.INSTANCE.convertList(replacePartInfo);
        repairRelationReplaceDOS.forEach(repairRelationReplaceDO -> {
            repairRelationReplaceDO.setRepairId(repairId);
        });
        repairRelationReplaceMapper.insertBatch(repairRelationReplaceDOS);

    }


    /**
     * 更新配件
     *
     * @param repairVo 配件信息
     */
    @Override
    @Transactional
    public Long updateRepair(Long id, RepairVo repairVo) {

        if (id <= 0 || repairMapper.selectById(id) == null) {
            throw exception(GlobalErrorCodeConstants.BAD_REQUEST);
        }

        //新增配件
        RepairDO repairDO = RepairConvert.INSTANCE.convert(repairVo);
        repairDO.setId(id);
        setRepairFileInfoIds(repairDO, repairVo);
        repairMapper.updateById(repairDO);

        //更新模块
        updateRepairRelationModule(id, repairVo.getEqpModules());

        //更新配置
        updateRepairRelationCategory(id, repairVo.getCategoryVos());

        //更新替代配件
        updateRepairRelationReplace(id, repairVo.getReplacePartInfos());

        return id;
    }


    /**
     * 更新配件与设备关系
     *
     * @param repairId
     * @param repairRelationModuleVos
     */
    private void updateRepairRelationModule(Long repairId, List<RepairRelationModuleVo> repairRelationModuleVos) {

        //需要修改列表
        List<RepairRelationModuleVo> updateModules = repairRelationModuleVos.stream().filter(f -> f.getId() != null && f.getId() != 0).collect(Collectors.toList());
        if (!CollectionUtils.isEmpty(updateModules)) {
            repairRelationModuleMapper.updateBatch(RepairRelationModuleConvert.INSTANCE.convertList(updateModules));
        }

        //需要删除列表
        List<RepairRelationModuleDO> oldRepairModules = repairRelationModuleMapper.selectListByRepairId(repairId);

        if (!CollectionUtils.isEmpty(oldRepairModules)) {
            List<RepairRelationModuleDO> deleteRepairModules = oldRepairModules.stream().filter(f -> repairRelationModuleVos.stream().noneMatch(m -> f.getId().equals(m.getId()))).collect(Collectors.toList());
            if (!CollectionUtils.isEmpty(deleteRepairModules)) {
                List<Long> ids = deleteRepairModules.stream().map(RepairRelationModuleDO::getId).collect(Collectors.toList());
                repairRelationModuleMapper.deleteBatchIds(ids);
            }
        }

        //需要新增列表
        List<RepairRelationModuleVo> addModules = repairRelationModuleVos.stream().filter(f -> f.getId() == null || f.getId() == 0).collect(Collectors.toList());
        if (!CollectionUtils.isEmpty(addModules)) {
            insertRepairRelationModule(repairId, addModules);
        }
    }

    /**
     * 更新设备 与 类型关联
     *
     * @param repairId            配件ID
     * @param relationCategoryVos 返回配件类型
     */
    private void updateRepairRelationCategory(Long repairId, List<RepairRelationCategoryVo> relationCategoryVos) {

        //需要修改列表
        List<RepairRelationCategoryVo> updateModules = relationCategoryVos.stream().filter(f -> f.getId() != null && f.getId() != 0).collect(Collectors.toList());
        if (!CollectionUtils.isEmpty(updateModules)) {
            repairRelationCategoryMapper.updateBatch(RepairRelationCategoryConvert.INSTANCE.convertList(updateModules));
        }

        //需要删除列表
        List<RepairRelationCategoryDO> oldRepairCategory = repairRelationCategoryMapper.selectListByRepairId(repairId);

        if (!CollectionUtils.isEmpty(oldRepairCategory)) {
            List<RepairRelationCategoryDO> deleteRepairCategory = oldRepairCategory.stream().filter(f -> relationCategoryVos.stream().noneMatch(m -> f.getId().equals(m.getId()))).collect(Collectors.toList());
            if (!CollectionUtils.isEmpty(deleteRepairCategory)) {
                List<Long> ids = deleteRepairCategory.stream().map(RepairRelationCategoryDO::getId).collect(Collectors.toList());
                repairRelationCategoryMapper.deleteBatchIds(ids);
            }
        }

        //需要新增列表
        List<RepairRelationCategoryVo> addCategorys = relationCategoryVos.stream().filter(f -> f.getId() == null || f.getId() == 0).collect(Collectors.toList());
        if (!CollectionUtils.isEmpty(addCategorys)) {
            insertRepairRelationCategory(repairId, addCategorys);
        }

    }

    /**
     * 更新配件 对替代配件
     *
     * @param repairId
     * @param replacePartInfo
     */
    private void updateRepairRelationReplace(Long repairId, List<RepairRelationReplaceVo> replacePartInfo) {

        //如果替代配件为空，直接做请空操作
        if (CollectionUtils.isEmpty(replacePartInfo)) {
            List<RepairRelationReplaceDO> oldRepairReplaces = repairRelationReplaceMapper.selectListByRepairId(
                    repairId);
            if (!CollectionUtils.isEmpty(oldRepairReplaces)) {
                List<Long> ids = oldRepairReplaces.stream().map(RepairRelationReplaceDO::getId).collect(Collectors.toList());
                repairRelationReplaceMapper.deleteBatchIds(ids);
            }
            return;
        }

        //需要修改列表
        List<RepairRelationReplaceVo> updateReplaces = replacePartInfo.stream().filter(f -> f.getId() != null && f.getId() != 0).collect(Collectors.toList());

        if (!CollectionUtils.isEmpty(updateReplaces)) {
            repairRelationReplaceMapper.updateBatch(RepairRelationReplaceConvert.INSTANCE.convertList(updateReplaces));
        }

        //需要删除列表
        List<RepairRelationReplaceDO> oldRepairReplaces = repairRelationReplaceMapper.selectListByRepairId(repairId);

        if (!CollectionUtils.isEmpty(oldRepairReplaces)) {
            List<RepairRelationReplaceDO> deleteRepairReplaces = oldRepairReplaces.stream().filter(f -> replacePartInfo.stream().noneMatch(m -> f.getId().equals(m.getId()))).collect(Collectors.toList());
            if (!CollectionUtils.isEmpty(deleteRepairReplaces)) {
                List<Long> ids = deleteRepairReplaces.stream().map(RepairRelationReplaceDO::getId).collect(Collectors.toList());
                repairRelationReplaceMapper.deleteBatchIds(ids);
            }
        }

        //需要新增列表
        List<RepairRelationReplaceVo> addReplaces = replacePartInfo.stream().filter(f -> f.getId() == null || f.getId() == 0).collect(Collectors.toList());
        if (!CollectionUtils.isEmpty(addReplaces)) {
            insertRepairRelationReplace(repairId, addReplaces);
        }


    }


    /**
     * 删除配件
     *
     * @param id 配件ID
     */
    @Override
    @Transactional
    public void deleteRepair(Long id) {

        //删除配件
        repairMapper.deleteRecord(id);

        //删除关联
        repairRelationModuleMapper.deleteByRepairId(id);
        repairRelationCategoryMapper.deleteByRepairId(id);
        repairRelationReplaceMapper.deleteByRepairId(id);

    }

    /**
     * 配件分页查询
     *
     * @param repairPageReqVo 条件
     * @return 分页列表
     */
    @Override
    public PageResult<RepairPageRespVo> getRepairPage(RepairPageReqVo repairPageReqVo) {

        PageResult<RepairPageRespVo> pageResult = new PageResult<>();

        PageResult<RepairDO> repairPageResult = repairMapper.selectPage(repairPageReqVo);
        if (CollectionUtils.isEmpty(repairPageResult.getList())) {
            return pageResult;
        }

        List<RepairDO> repairDos = repairPageResult.getList();
        List<RepairPageRespVo> repairPageRespVos = new ArrayList<>();


        //就不做查询优化了,一页顶多有1000条查询
        for (RepairDO repairDO : repairDos) {
            RepairPageRespVo repairPageRespVo = RepairConvert.INSTANCE.convertPageVO(repairDO);
            List<RepairRelationCategoryDO> repairRelationCategoryDOS = repairRelationCategoryMapper.selectListByRepairId(repairPageRespVo.getId());
            if (!CollectionUtils.isEmpty(repairRelationCategoryDOS)) {
                repairPageRespVo.setCategoryVos(RepairRelationCategoryConvert.INSTANCE.convertVoList(repairRelationCategoryDOS));
            }

            List<RepairRelationModuleDO> repairRelationModuleDOS = repairRelationModuleMapper.selectListByRepairId(repairPageRespVo.getId());
            if (!CollectionUtils.isEmpty(repairRelationModuleDOS)) {
                repairPageRespVo.setEqpModules(RepairRelationModuleConvert.INSTANCE.convertVoList(repairRelationModuleDOS));
            }

            List<RepairRelationReplaceDO> repairRelationReplaceDOS = repairRelationReplaceMapper.selectListByRepairId(repairPageRespVo.getId());
            if (!CollectionUtils.isEmpty(repairRelationReplaceDOS)) {
                repairPageRespVo.setReplacePartInfos(RepairRelationReplaceConvert.INSTANCE.convertVoList(repairRelationReplaceDOS));
            }

            //补充文档信息
            repairPageRespVo.setRepairDocuments(getRepairFileInfoVo(repairDO.getRepairDocument()));
            repairPageRespVo.setRepairPhotos(getRepairFileInfoVo(repairDO.getRepairPhoto()));
            repairPageRespVo.setApprovalDocuments(getRepairFileInfoVo(repairDO.getApprovalDocument()));
            repairPageRespVos.add(repairPageRespVo);
        }
        pageResult.setTotal(repairPageResult.getTotal());
        pageResult.setList(repairPageRespVos);
        return pageResult;
    }

    @Override
    public List<RepairDO> getListRepair() {
        return repairMapper.selectList();
    }

    private List<RepairFileInfoVo> getRepairFileInfoVo(List<Long> fileIds) {
        List<RepairFileInfoVo> repairFileInfoVos = new ArrayList<>();
        if (CollectionUtils.isEmpty(fileIds)) {
            return new ArrayList<>();
        }

        fileIds.forEach(fileId -> {
            FileDTO fileDTO = fileApi.findById(fileId);
            if (fileDTO != null) {
                RepairFileInfoVo repairFileInfoVo = RepairFileConvert.INSTANCE.covert(fileDTO);

//        RepairFileInfoVo repairFileInfoVo = new RepairFileInfoVo();
//        repairFileInfoVo.setId(fileDTO.getId());
//        repairFileInfoVo.setSize(fileDTO.getSize());
//        repairFileInfoVo.setType(fileDTO.getType());
//        repairFileInfoVo.setName(fileDTO.getName());
//        repairFileInfoVo.setUrl(fileDTO.getUrl());
                repairFileInfoVos.add(repairFileInfoVo);
            }
        });
        return repairFileInfoVos;
    }

    @Override
    public RepairInfoDTO getRepairDtoById(Long id) {

        RepairDO repairDO = repairMapper.selectById(id);
        if (repairDO == null) {
            return new RepairInfoDTO();
        }

        RepairInfoDTO repairInfoDTO = RepairConvert.INSTANCE.convertDTO(repairDO);

        List<RepairRelationCategoryDO> repairRelationCategoryDOS = repairRelationCategoryMapper.selectListByRepairId(id);
        if (!CollectionUtils.isEmpty(repairRelationCategoryDOS)) {
            repairInfoDTO.setCategoryVos(RepairRelationCategoryConvert.INSTANCE.convertDTOList(repairRelationCategoryDOS));
        }

        List<RepairRelationModuleDO> repairRelationModuleDOS = repairRelationModuleMapper.selectListByRepairId(id);
        if (!CollectionUtils.isEmpty(repairRelationModuleDOS)) {
            repairInfoDTO.setEqpModules(RepairRelationModuleConvert.INSTANCE.convertDTOList(repairRelationModuleDOS));
        }

        List<RepairRelationReplaceDO> repairRelationReplaceDOS = repairRelationReplaceMapper.selectListByRepairId(id);
        if (!CollectionUtils.isEmpty(repairRelationReplaceDOS)) {
            repairInfoDTO.setReplacePartInfo(RepairRelationReplaceConvert.INSTANCE.convertDTOList(repairRelationReplaceDOS));
        }

        //补充文档信息
        repairInfoDTO.setRepairDocuments(RepairFileConvert.INSTANCE.convertDTOList(getRepairFileInfoVo(repairDO.getRepairDocument())));
        repairInfoDTO.setRepairPhotos(RepairFileConvert.INSTANCE.convertDTOList(getRepairFileInfoVo(repairDO.getRepairPhoto())));
        repairInfoDTO.setApprovalDocuments(RepairFileConvert.INSTANCE.convertDTOList(getRepairFileInfoVo(repairDO.getApprovalDocument())));

        return repairInfoDTO;

    }

    public RepairInfoVo getRepairInfoVo(RepairReqVo repairReqVo) {
        RepairDO repairDO = repairMapper.selectByRepairReqpVo(repairReqVo);
        if (repairDO != null) {
            return getRepairInfo(repairDO);
        } else {
            return new RepairInfoVo();
        }
    }

    private RepairInfoVo getRepairInfo(RepairDO repairDO) {

        RepairInfoVo repairInfoVo = RepairConvert.INSTANCE.convertInfoVo(repairDO);

        List<RepairRelationCategoryDO> repairRelationCategoryDOS = repairRelationCategoryMapper.selectListByRepairId(repairDO.getId());
        if (!CollectionUtils.isEmpty(repairRelationCategoryDOS)) {
            repairInfoVo.setCategoryVos(RepairRelationCategoryConvert.INSTANCE.convertVoList(repairRelationCategoryDOS));
        }

        List<RepairRelationModuleDO> repairRelationModuleDOS = repairRelationModuleMapper.selectListByRepairId(repairDO.getId());
        if (!CollectionUtils.isEmpty(repairRelationModuleDOS)) {
            repairInfoVo.setEqpModules(RepairRelationModuleConvert.INSTANCE.convertVoList(repairRelationModuleDOS));
        }

        List<RepairRelationReplaceDO> repairRelationReplaceDOS = repairRelationReplaceMapper.selectListByRepairId(repairDO.getId());
        if (!CollectionUtils.isEmpty(repairRelationReplaceDOS)) {
            repairInfoVo.setReplacePartInfos(RepairRelationReplaceConvert.INSTANCE.convertVoList(repairRelationReplaceDOS));
        }

        //补充文档信息
        repairInfoVo.setRepairDocuments(getRepairFileInfoVo(repairDO.getRepairDocument()));
        repairInfoVo.setRepairPhotos(getRepairFileInfoVo(repairDO.getRepairPhoto()));
        repairInfoVo.setApprovalDocuments(getRepairFileInfoVo(repairDO.getApprovalDocument()));

        return repairInfoVo;
    }

    @Override
    public List<RepairExcelVO> getRepairExcelList(RepairReqVo reqVO) {
        // 获取所有备件
        List<RepairDO> repairs = repairMapper.selectRepairList(reqVO);
        List<RepairExcelVO> excelRepairs = new ArrayList<>(repairs.size());
        // <设备id，出厂编号>
        Map<Long, String> eqpId_factoryNumber = eqpMapper.selectList(
                        new LambdaQueryWrapperX<EqpDO>().select(EqpDO::getId, EqpDO::getEqpNumber, EqpDO::getFactoryNumber))
                .stream().collect(Collectors.toMap(EqpDO::getId, EqpDO::getFactoryNumber));
        repairs.forEach(repair -> {
            RepairExcelVO excelVO = new RepairExcelVO();
            // 属性拷贝
            BeanUtil.copyProperties(repair, excelVO);

            // 备件类型赋值
            setCategoryVosString(excelVO, repair.getId());

            // 关联设备赋值
            setEqpModulesString(excelVO, repair.getId(), eqpId_factoryNumber);

            // 代替备件赋值
            setReplacePartInfosString(excelVO, repair.getId());
            excelRepairs.add(excelVO);
        });
        return excelRepairs;
    }

    /**
     * 备件类型赋值
     *
     * @param excelVO
     * @param repairId
     */
    private void setCategoryVosString(RepairExcelVO excelVO, Long repairId) {
        // 备件类型
        List<RepairRelationCategoryDO> repairRelationCategoryDOS = repairRelationCategoryMapper.selectListByRepairId(repairId);
        // 如果不为空
        if (!CollectionUtils.isEmpty(repairRelationCategoryDOS)) {
            // 拼接备件类型字符串
            StringBuilder builder = new StringBuilder();
            for (RepairRelationCategoryDO one : repairRelationCategoryDOS) {
                builder.append(one.getCategory()).append(",");
            }
            // 去除最后的,
            if (builder.length() > 0) {
                builder.deleteCharAt(builder.length() - 1);
            }
            excelVO.setCategoryVosString(builder.toString());
        }
    }

    /**
     * 关联设备赋值
     *
     * @param excelVO
     * @param repairId
     * @param eqpId_factoryNumber
     */
    private void setEqpModulesString(RepairExcelVO excelVO, Long repairId, Map<Long, String> eqpId_factoryNumber) {
        // 关联设备
        List<RepairRelationModuleDO> repairRelationModuleDOS = repairRelationModuleMapper.selectListByRepairId(repairId);
        if (!CollectionUtils.isEmpty(repairRelationModuleDOS)) {
            // 拼接关联设备字符串
            StringBuilder builder = new StringBuilder();
            for (RepairRelationModuleDO one : repairRelationModuleDOS) {
                String factoryNumber = eqpId_factoryNumber.get(one.getEqpId());
                if (StrUtil.isNotBlank(factoryNumber)) {
                    builder.append(factoryNumber).append(",");
                }
            }
            // 去除最后的,
            if (builder.length() > 0) {
                builder.deleteCharAt(builder.length() - 1);
            }
            excelVO.setEqpModulesString(builder.toString());
        }
    }

    /**
     * 代替备件赋值
     *
     * @param excelVO
     * @param repairId
     */
    private void setReplacePartInfosString(RepairExcelVO excelVO, Long repairId) {
        // 代替配件
        List<RepairRelationReplaceDO> repairRelationReplaceDOS = repairRelationReplaceMapper.selectListByRepairId(repairId);
        if (!CollectionUtils.isEmpty(repairRelationReplaceDOS)) {
            // 拼接关联设备字符串
            StringBuilder builder = new StringBuilder();
            for (RepairRelationReplaceDO one : repairRelationReplaceDOS) {
                if (StrUtil.isNotBlank(one.getReplaceName())) {
                    builder.append(one.getReplaceName()).append(",");
                }
            }
            // 去除最后的,
            if (builder.length() > 0) {
                builder.deleteCharAt(builder.length() - 1);
            }
            excelVO.setReplacePartInfosString(builder.toString());
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class) // 添加事务，异常则回滚所有导入
    public RepairExcelRespVO importRepairList(List<RepairExcelVO> importRepairs, Boolean updateSupport) {
        AtomicReference<Integer> insert = new AtomicReference<>(0);
        AtomicReference<Integer> update = new AtomicReference<>(0);
        AtomicReference<Integer> skip = new AtomicReference<>(0);
        List<RepairFailVO> failList = new ArrayList<>();
        if (CollUtil.isEmpty(importRepairs)) {
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.REPAIR_IMPORT_LIST_IS_EMPTY);
        }
        // <备件编号，备件id>
        Map<String, Long> repairNumber_o = repairMapper.selectList(new LambdaQueryWrapperX<RepairDO>().select(RepairDO::getId, RepairDO::getRepairNumber))
                .stream().collect(Collectors.toMap(RepairDO::getRepairNumber, RepairDO::getId, (o1, o2) -> o2));
        // <出厂编号，设备集合>
        Map<String, List<EqpDO>> factoryNumber_list = eqpMapper.selectList(new LambdaQueryWrapperX<EqpDO>().select(EqpDO::getId, EqpDO::getEqpNumber, EqpDO::getDepartment, EqpDO::getFactoryNumber))
                .stream().collect(Collectors.groupingBy(EqpDO::getFactoryNumber));
        importRepairs.forEach(importRepair -> {
            RepairVo repairVo = new RepairVo();
            // 属性拷贝
            BeanUtil.copyProperties(importRepair, repairVo);
            // 备件类型赋值
            setCategory(repairVo, importRepair.getCategoryVosString());
            // 代替备件赋值
            setReplace(repairVo, importRepair.getReplacePartInfosString(), repairNumber_o);
            // 关联设备赋值
            setEqpModule(repairVo, importRepair.getEqpModulesString(), factoryNumber_list);
            // 校验，判断是否有不符合的原因
            String failReason = validateRepairData(repairVo);
            // 如果失败 添加到集合 继续下一条
            if (StrUtil.isNotBlank(failReason)) {
                RepairFailVO repairFailVO = new RepairFailVO();
                BeanUtils.copyProperties(importRepair, repairFailVO);
                repairFailVO.setFailReason(failReason);
                failList.add(repairFailVO);
                return;
            }
            // 如果数据库存在该备件
            if (repairNumber_o.containsKey(repairVo.getRepairNumber())) {
                // 如果支持修改
                if (Objects.nonNull(updateSupport) && updateSupport) {
                    Long repairId = repairNumber_o.get(repairVo.getRepairNumber());
                    // 修改备件
                    updateRepair(repairId, repairVo);
                    // 更新数量++
                    update.getAndSet(update.get() + 1);
                    return;
                }
                // 跳过数量++
                skip.getAndSet(skip.get() + 1);
            } else {// 不存在就创建备件
                createRepair(repairVo);
                // 插入数量++
                insert.getAndSet(insert.get() + 1);
            }
        });

        return new RepairExcelRespVO(insert.get(), update.get(), skip.get(), failList);
    }


    private String validateRepairData(RepairVo repairVo) {
        // 校验备件名称
        if (StrUtil.isBlank(repairVo.getRepairName())) {
//      throw ServiceExceptionUtil.exception(ErrorCodeConstants.REPAIR_NAME_IS_EMPTY);
            return ErrorCodeConstants.REPAIR_NAME_IS_EMPTY.getMsg();
        }
        repairVo.setRepairName(repairVo.getRepairName().trim());
        // 校验物料编号
        if (StrUtil.isBlank(repairVo.getRepairNumber())) {
//      throw ServiceExceptionUtil.exception(ErrorCodeConstants.REPAIR_NUMBER_IS_EMPTY);
            return ErrorCodeConstants.REPAIR_NUMBER_IS_EMPTY.getMsg();
        }
        repairVo.setRepairNumber(repairVo.getRepairNumber().trim());
        // 校验备件类型
        if (CollectionUtils.isEmpty(repairVo.getCategoryVos())) {
//      throw ServiceExceptionUtil.exception(ErrorCodeConstants.REPAIR_CATEGORY_IS_EMPTY);
            return ErrorCodeConstants.REPAIR_CATEGORY_IS_EMPTY.getMsg();
        }
        // 检验规格类型
        if (StrUtil.isBlank(repairVo.getRepairModel())) {
//      throw ServiceExceptionUtil.exception(ErrorCodeConstants.REPAIR_MODEL_IS_EMPTY);
            return ErrorCodeConstants.REPAIR_MODEL_IS_EMPTY.getMsg();
        }
        repairVo.setRepairModel(repairVo.getRepairModel().trim());
        // 检验生产厂家
        if (StrUtil.isBlank(repairVo.getManufacturer())) {
//      throw ServiceExceptionUtil.exception(ErrorCodeConstants.REPAIR_MANUFACTURER_IS_EMPTY);
            return ErrorCodeConstants.REPAIR_MANUFACTURER_IS_EMPTY.getMsg();
        }
        repairVo.setManufacturer(repairVo.getManufacturer().trim());
        // 检验关联设备
        if (CollectionUtils.isEmpty(repairVo.getEqpModules())) {
//      throw ServiceExceptionUtil.exception(ErrorCodeConstants.REPAIR_EQP_MODULES_IS_EMPTY);
            return ErrorCodeConstants.REPAIR_EQP_MODULES_IS_EMPTY.getMsg();
        }
        // 检验配件单位
        if (StrUtil.isBlank(repairVo.getRepairUnit())) {
//      throw ServiceExceptionUtil.exception(ErrorCodeConstants.REPAIR_UNIT_IS_EMPTY);
            return ErrorCodeConstants.REPAIR_UNIT_IS_EMPTY.getMsg();
        }
        repairVo.setRepairUnit(repairVo.getRepairUnit().trim());
        return null;
    }

    /**
     * 备件类型赋值
     *
     * @param repairVo
     * @param categoryVosString
     */
    private void setCategory(RepairVo repairVo, String categoryVosString) {
        // 备件类型
        if (StrUtil.isNotBlank(categoryVosString)) {
            List<RepairRelationCategoryVo> categoryList = new ArrayList<>();
            for (String categoryName : StrUtil.split(categoryVosString, ",")) {
                RepairRelationCategoryVo categoryVO = new RepairRelationCategoryVo();
                categoryVO.setCategory(categoryName);
                categoryList.add(categoryVO);
            }
            repairVo.setCategoryVos(categoryList);
        } else {
            repairVo.setCategoryVos(new ArrayList<>());
        }
    }

    /**
     * 设备代替备件
     *
     * @param repairVo
     * @param replacePartInfosString
     */
    private void setReplace(RepairVo repairVo, String replacePartInfosString, Map<String, Long> repairNumber_o) {
        if (StrUtil.isNotBlank(replacePartInfosString)) {
            List<RepairRelationReplaceVo> replaceList = new ArrayList<>();
            // 分隔字符串获取代替备件名
            for (String replaceName : StrUtil.split(replacePartInfosString, ",")) {
                Long replaceId = repairNumber_o.get(replaceName);
                // 如果为空代表没有该备件 跳过
                if (Objects.isNull(replaceId)) {
                    continue;
                }
                RepairRelationReplaceVo replaceVo = new RepairRelationReplaceVo();
                replaceVo.setReplaceId(replaceId);
                replaceVo.setReplaceName(replaceName);
                replaceList.add(replaceVo);
            }
            repairVo.setReplacePartInfos(replaceList);
        } else {
            repairVo.setReplacePartInfos(new ArrayList<>());
        }
    }

    /**
     * 设备关联设备
     *
     * @param repairVo
     * @param eqpModulesString
     * @param factoryNumber_list
     */
    private void setEqpModule(RepairVo repairVo, String eqpModulesString, Map<String, List<EqpDO>> factoryNumber_list) {
        if (StrUtil.isNotBlank(eqpModulesString)) {
            List<RepairRelationModuleVo> eqpList = new ArrayList<>();
            // 分隔字符串获取出厂编号
            for (String factoryNumber : StrUtil.split(eqpModulesString, ",")) {
                // 根据出厂编号获取设备集合 循环
                List<EqpDO> eqpDOS = factoryNumber_list.get(factoryNumber);
                // 如果找到对应出厂编号
                if (!CollectionUtils.isEmpty(eqpDOS)) {
                    EqpDO eqpDO = eqpDOS.get(0);
                    RepairRelationModuleVo eqpVO = new RepairRelationModuleVo();
                    eqpVO.setEqpId(eqpDO.getId());
                    eqpList.add(eqpVO);
                }
            }
            repairVo.setEqpModules(eqpList);
        } else {
            repairVo.setEqpModules(new ArrayList<>());
        }
    }
}
