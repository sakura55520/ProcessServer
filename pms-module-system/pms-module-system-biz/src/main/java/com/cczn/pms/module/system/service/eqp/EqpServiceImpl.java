package com.cczn.pms.module.system.service.eqp;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.cczn.pms.framework.common.exception.enums.GlobalErrorCodeConstants;
import com.cczn.pms.framework.common.exception.util.ServiceExceptionUtil;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.datapermission.core.annotation.DataPermission;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.module.bpm.api.extra.BpmApi;
import com.cczn.pms.module.infra.api.file.FileApi;
import com.cczn.pms.module.infra.api.file.dto.FileDTO;
import com.cczn.pms.module.system.api.dept.DeptApi;
import com.cczn.pms.module.system.controller.admin.eqp.vo.eqpCard.EqpCardVO;
import com.cczn.pms.module.system.controller.admin.eqp.vo.eqpInfo.*;
import com.cczn.pms.module.system.controller.admin.eqp.vo.eqpInfo.EqpPageItemRespVo.Dept;
import com.cczn.pms.module.system.controller.admin.eqp.vo.eqpModule.*;
import com.cczn.pms.module.system.controller.admin.eqp.vo.toMes.EqpStatusVo;
import com.cczn.pms.module.system.controller.admin.eqp.vo.toMes.LogicStatusVo;
import com.cczn.pms.module.system.controller.admin.eqpuser.vo.EqpUserVO;
import com.cczn.pms.module.system.controller.admin.factory.vo.FactoryChildrenTreesVO;
import com.cczn.pms.module.system.convert.eqp.EqpConvert;
import com.cczn.pms.module.system.convert.eqp.EqpModuleConvert;
import com.cczn.pms.module.system.convert.eqp.EqpModuleRepairConvert;
import com.cczn.pms.module.system.convert.eqpcardconfig.EqpCardConfigConvert;
import com.cczn.pms.module.system.convert.eqpuser.EqpUserConvert;
import com.cczn.pms.module.system.dal.dataobject.eqp.EqpDO;
import com.cczn.pms.module.system.dal.dataobject.eqp.EqpModuleDO;
import com.cczn.pms.module.system.dal.dataobject.eqp.ModuleRepairDO;
import com.cczn.pms.module.system.dal.dataobject.eqp.ReportEqpStatusDO;
import com.cczn.pms.module.system.dal.dataobject.eqpcardconfig.EqpCardConfigDO;
import com.cczn.pms.module.system.dal.dataobject.eqpuser.EqpUserDO;
import com.cczn.pms.module.system.dal.dataobject.status.EqpStatusDefinitionDO;
import com.cczn.pms.module.system.dal.dataobject.status.EqpStatusModelDO;
import com.cczn.pms.module.system.dal.mysql.eqp.EqpMapper;
import com.cczn.pms.module.system.dal.mysql.eqp.EqpModuleMapper;
import com.cczn.pms.module.system.dal.mysql.eqp.EqpModuleRepairMapper;
import com.cczn.pms.module.system.dal.mysql.eqp.ReportEqpStatusMapper;
import com.cczn.pms.module.system.dal.mysql.eqpcardconfig.EqpCardConfigMapper;
import com.cczn.pms.module.system.dal.mysql.eqpuser.EqpUserMapper;
import com.cczn.pms.module.system.dal.mysql.status.EqpStatusDefinitionMapper;
import com.cczn.pms.module.system.dal.mysql.status.EqpStatusModelMapper;
import com.cczn.pms.module.system.enums.ErrorCodeConstants;
import com.cczn.pms.module.system.service.dept.DeptService;
import com.cczn.pms.module.system.service.eqpuser.EqpUserService;
import com.cczn.pms.module.system.service.status.EqpStatusModelService;
import com.cczn.pms.module.system.util.uuid.UniqueIdGeneratorUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.text.Collator;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

import static com.cczn.pms.framework.common.exception.util.ServiceExceptionUtil.exception;

@Service
@Slf4j
public class EqpServiceImpl implements EqpService {

    @Resource
    private EqpMapper eqpMapper;

    @Resource
    private EqpModuleMapper eqpModuleMapper;

    @Autowired
    private DeptApi deptApi;

    @Resource
    private DeptService deptService;

    @Autowired
    private FileApi fileApi;

    @Resource
    private EqpUserService eqpUserService;

    @Resource
    private EqpUserMapper eqpUserMapper;

    @Resource
    private BpmApi bpmApi;

    @Resource
    private ReportEqpStatusMapper reportEqpStatusMapper;

    @Resource
    private EqpModuleRepairMapper eqpModuleRepairMapper;

    @Resource
    private EqpStatusModelMapper eqpStatusModelMapper;

    @Resource
    private EqpStatusDefinitionMapper eqpStatusDefinitionMapper;

    @Resource
    @Lazy
    private EqpStatusModelService eqpStatusModelService;


    @Resource
    private EqpCardConfigMapper eqpCardConfigMapper;

    /**
     * 新增eqp 实现类
     *
     * @param eqpReqVo
     * @return
     */
    @Override
    @Transactional
    public Long createEqp(EqpReqVo eqpReqVo) {

        EqpDO eqpDO = EqpConvert.INSTANCE.convert(eqpReqVo);
        //转换文档ID
        setEqpFileInfoIds(eqpDO, eqpReqVo);
        eqpMapper.insert(eqpDO);

        List<EqpModuleVo> eqpModuleVos = eqpReqVo.getEqpModuleVos();

        if (!CollectionUtils.isEmpty(eqpModuleVos)) {
            eqpModuleVos.forEach(eqpModuleVo -> {
                addEqpModule(eqpModuleVo, eqpDO.getId());
            });
        } else {
            //存在一段特殊逻辑,新建eqp如果没有创建chamber,也没有chamber数据,默认创建一个隐藏的chamber
            List<EqpModuleDO> eqpModuleDOS = eqpModuleMapper.selectListByEqpId(eqpDO.getId());
            if (CollectionUtils.isEmpty(eqpModuleDOS)) {
                EqpModuleVo eqpModuleVo = new EqpModuleVo();
                eqpModuleVo.setModuleTypeName("main");
                eqpModuleVo.setModuleName("CHA");
                eqpModuleVo.setIsHide(true);
                addEqpModule(eqpModuleVo, eqpDO.getId());
            }
        }
        List<EqpUserVO> persons = eqpReqVo.getPersons();
        if (!CollectionUtils.isEmpty(persons)) {
            // 先删除 重新创建联系人
            eqpUserService.deleteUserByEqpId(eqpDO.getId());
            // 创建联系人
            persons.forEach(person -> {
                eqpUserService.createEqpUser(person, eqpDO.getId());
            });
        }

        return eqpDO.getId();
    }

    /**
     * 更新设备
     *
     * @param eqpReqVo
     * @return
     */
    @Override
    @Transactional
    public Long updateEqp(EqpReqVo eqpReqVo) {

        //校验
        validateDeviceRepairExists(eqpReqVo.getId());
        EqpDO old = eqpMapper.selectById(eqpReqVo.getId());
        EqpDO eqpDO = EqpConvert.INSTANCE.convert(eqpReqVo);

        //转换文档ID
        setEqpFileInfoIds(eqpDO, eqpReqVo);
        eqpMapper.updateById(eqpDO);
        // 如果要设备名有更新
        if (!Objects.equals(old.getEqpName(),eqpDO.getEqpName())){
            bpmApi.updateModelEqpRelation(eqpDO.getId(),eqpDO.getEqpName());
        }
        LambdaUpdateWrapper<EqpDO> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.eq(EqpDO::getId,eqpDO.getId());
        updateWrapper.set(EqpDO::getPlanInspectionTime,eqpReqVo.getPlanInspectionTime());
        updateWrapper.set(EqpDO::getActualInspectionTime,eqpReqVo.getActualInspectionTime());
        eqpMapper.update(updateWrapper);

        //需要修改列表
        List<EqpModuleVo> updateModules = eqpReqVo.getEqpModuleVos().stream().filter(f -> f.getId() != null && f.getId() != 0).collect(
                Collectors.toList());
        if (!CollectionUtils.isEmpty(updateModules)) {
            updateModules.forEach(item -> {
                EqpModuleDO eqpModuleDO = EqpModuleConvert.INSTANCE.convert(item);
                eqpModuleMapper.updateById(eqpModuleDO);
                // 更新组件与备件关联
                addEqpModuleRepair(item.getRepairVos(),eqpModuleDO.getId());
            });
        }

        //需要删除列表
        List<EqpModuleDO> oldEqpModules = eqpModuleMapper.selectListByEqpId(eqpDO.getId());

        if (!CollectionUtils.isEmpty(oldEqpModules)) {
            List<EqpModuleDO> deleteEqpModules = oldEqpModules.stream().filter(f -> eqpReqVo.getEqpModuleVos().stream().noneMatch(m -> f.getId().equals(m.getId()))).collect(Collectors.toList());
            if (!CollectionUtils.isEmpty(deleteEqpModules)) {
                deleteEqpModules.forEach(item -> {
                    eqpModuleMapper.deleteById(item.getId());
                    // 删除与组件的关联
                    eqpModuleRepairMapper.deleteByModuleId(item.getId());
                });
            }
        }

        //需要新增列表
        List<EqpModuleVo> addModules = eqpReqVo.getEqpModuleVos().stream().filter(f -> f.getId() == null || f.getId() == 0).collect(Collectors.toList());
        if (!CollectionUtils.isEmpty(addModules)) {
            addModules.forEach(eqpModuleVo -> {
                addEqpModule(eqpModuleVo, eqpDO.getId());
            });
        }

        //一段特殊逻辑，如果没有创建，则默认有一个腔室
        // todo 有坑 同样的sql在sql能查出  代码查不出  SELECT id, eqp_id, module_name, module_type_name, module_number, is_hide, create_time, update_time, creator, updater, deleted FROM system_eqp_module WHERE deleted = 0 AND (eqp_id = ?)
//    List<EqpModuleDO> currentEqpModules = eqpModuleMapper.selectListByEqpId(eqpDO.getId());
//    if (CollectionUtils.isEmpty(currentEqpModules)){
//      EqpModuleVo eqpModuleVo = new EqpModuleVo();
//      eqpModuleVo.setModuleTypeName("main");
//      eqpModuleVo.setModuleName("CHA");
//      eqpModuleVo.setIsHide(true);
//      addEqpModule(eqpModuleVo, eqpDO.getId());
//    }

        List<EqpUserVO> persons = eqpReqVo.getPersons();
        // 如果不为空
        if (Objects.nonNull(persons)) {
            // 先删除 重新创建联系人
            eqpUserService.deleteUserByEqpId(eqpDO.getId());
            if (!CollectionUtils.isEmpty(persons)) {
                // 创建联系人
                persons.forEach(person -> {
                    eqpUserService.createEqpUser(person, eqpDO.getId());
                });
            }
        }
        return eqpDO.getId();
    }


    private void validateDeviceRepairExists(Long id) {
        if (eqpMapper.selectById(id) == null || id <= 0) {
            throw exception(GlobalErrorCodeConstants.BAD_REQUEST);
        }

    }

    /**
     * 删除eqp 实现
     */
    @Transactional
    public void deleteEqp(Long id) {

        //删除设备
        eqpMapper.deleteRecord(id);

        //删除关联
        List<EqpModuleDO> oldEqpModules = eqpModuleMapper.selectListByEqpId(id);
        if (!CollectionUtils.isEmpty(oldEqpModules)) {
            oldEqpModules.forEach(item -> {
                eqpModuleMapper.deleteRecord(item.getId());
                // 删除组件与备件的关联
                eqpModuleRepairMapper.deleteByModuleId(item.getId());
            });
        }
        // 流程与设备关联记录删除
        eqpModuleMapper.deleteModelModuleRelationRecord(id);
    }

    /**
     * 查询设备列表
     *
     * @param eqpPageReqVo
     * @return
     */
    @Override
    public PageResult<EqpPageItemRespVo> getDevices(EqpPageReqVo eqpPageReqVo) {

        PageResult<EqpPageItemRespVo> pageResult = new PageResult<>();

        // 根据条件获取总数
//        PageResult<EqpDO> eqpDOPageResult = eqpMapper.selectPage(eqpPageReqVo);

        // 获取符合条件的设备，获取部分信息，避免查全量
        List<EqpDO> eqpList = eqpMapper.selectSimpleInfoList(eqpPageReqVo);

        // 总数
        Long total = Convert.toLong(eqpList.size());

        // 拼音排序
        Collator collator = Collator.getInstance(Locale.CHINA);
        Comparator<String> comparator = collator::compare;
        // 页码
        long pageNo = Math.max(eqpPageReqVo.getPageNo() - 1,0);

        // 按照工序排序、拼音排序后 按照分页获取设备id集合
        List<Long> sortedEqpIds = eqpList.stream().sorted(
                Comparator.comparing(EqpDO::getProcess).thenComparing(EqpDO::getEqpName, comparator))
                .skip(pageNo * eqpPageReqVo.getPageSize())
                .limit(eqpPageReqVo.getPageSize())
                .map(EqpDO::getId)
                .collect(Collectors.toList());

        if (CollectionUtils.isEmpty(sortedEqpIds)) {
            return pageResult;
        }
        // 根据id集合获取全量信息后重新排序
        eqpList = eqpMapper.selectBatchIds(sortedEqpIds).stream().sorted(
                Comparator.comparing(EqpDO::getProcess).thenComparing(EqpDO::getEqpName, comparator))
                .collect(Collectors.toList());

        List<EqpPageItemRespVo> eqpPageRespVos = getEqpRespVos(eqpList, sortedEqpIds);

        pageResult.setList(eqpPageRespVos);
        pageResult.setTotal(total);
        return pageResult;
    }


    @Override
    public List<EqpPageItemRespVo> getEqpRespVos(List<EqpDO> eqpList, List<Long> sortedEqpIds){

        //批量获取moduleIds
        List<EqpModuleDO> eqpModuleList = eqpModuleMapper.selectListByEqpIds(sortedEqpIds);
        eqpModuleList = Optional.ofNullable(eqpModuleList).orElse(Collections.emptyList());

        Map<Long, List<EqpModuleDO>> eqpModuleMap = eqpModuleList.stream()
                .filter(module -> !module.getIsHide())
                .collect(Collectors.groupingBy(EqpModuleDO::getEqpId));
        List<Long> eqpModuleIds = eqpModuleList.stream().map(EqpModuleDO::getId).collect(Collectors.toList());
        // 获取组件的关键备件  <组件id,关键备件list>
        Map<Long, List<ModuleRepairVo>> eqpModule_repairList = selectModulesRepair(eqpModuleIds).stream()
                .collect(Collectors.groupingBy(ModuleRepairVo::getEqpModuleId));
        // <设备id, 设备联系人>
        Map<Long, List<EqpUserVO>> eqpId_userList = getPersonsByEqpIds(sortedEqpIds)
                .stream().collect(Collectors.groupingBy(EqpUserVO::getEqpId));

        // 批量获取 deptmentName
        //List<Long> departmentIds = eqpDOList.stream().map(EqpDO::getDepartmentId).collect(Collectors.toList());
        //Map<Long, DeptDO> deptMap = deptService.getDeptMap(departmentIds);

        // <eqpId,设备状态>
        Map<Long, String> eqpId_status = reportEqpStatusMapper.selectEqpIdAndStatus().stream()
                .collect(Collectors.toMap(ReportEqpStatusDO::getEqpId, ReportEqpStatusDO::getStatus, (o1, o2) -> o1));
        // <状态,颜色>
        Map<String, String> status_color = eqpStatusDefinitionMapper.selectList().stream().collect(
                Collectors.toMap(EqpStatusDefinitionDO::getStatusName, EqpStatusDefinitionDO::getColor, (o1, o2) -> o1));

        // <id,文件数据>
        Map<Long, EqpFileInfoVo> id_fileVO = new HashMap<>();
        // 构建 EqpPageRespVo 列表
        List<EqpPageItemRespVo> eqpPageRespVos = eqpList.stream()
                .map(eqpDO -> {

                    EqpPageItemRespVo eqpPageRespVo = EqpConvert.INSTANCE.convertItem(eqpDO);

                    //转换文档 或 图片
                    eqpPageRespVo.setDocumentDatas(getFileFromMap(eqpDO.getDocumentData(),id_fileVO));
                    eqpPageRespVo.setEquipmentPhotos(getFileFromMap(eqpDO.getEquipmentPhoto(),id_fileVO));

                    // 关联查询结果
                    List<EqpModuleDO> relatedModules = eqpModuleMap.get(eqpDO.getId());

                    if (!CollectionUtils.isEmpty(relatedModules)) {
                        List<EqpModuleVo> eqpModuleVos = new ArrayList<>();
                        relatedModules.forEach(eqpModuleDO -> {
                            EqpModuleVo eqpModuleVo = EqpModuleConvert.INSTANCE.convert(eqpModuleDO);
                            // 添加关键备件关联
                            eqpModuleVo.setRepairVos(eqpModule_repairList.get(eqpModuleDO.getId()));
                            eqpModuleVos.add(eqpModuleVo);
                        });

                        // 设置关联信息到 EqpPageRespVo 中
                        eqpPageRespVo.setEqpModuleVos(eqpModuleVos);
                    }

                    // 获取设备联系人
                    eqpPageRespVo.setPersons(eqpId_userList.get(eqpDO.getId()));

                    // 返回部门名称
                    //if (deptMap.containsKey(eqpDO.getDepartmentId())){
                    if (eqpDO.getDepartment() != null) {
                        EqpPageItemRespVo.Dept dept = new Dept();
                        dept.setName(eqpDO.getDepartment());
                        eqpPageRespVo.setDept(dept);
                    }
                    //eqpPageRespVo.setDept(EqpConvert.INSTANCE.convert(deptMap.get(eqpDO.getDepartmentId())));
                    //}
                    eqpPageRespVo.setReportEqpStatus(eqpId_status.get(eqpPageRespVo.getId()));
                    eqpPageRespVo.setColor(status_color.get(eqpPageRespVo.getReportEqpStatus()));
                    return eqpPageRespVo;
                }).collect(Collectors.toList());
        return eqpPageRespVos;
    }

    /**
     * 获取设备对应联系人
     * @param eqpIds
     * @return
     */
    private List<EqpUserVO> getPersonsByEqpIds(List<Long> eqpIds){
        if (eqpIds.isEmpty()){
            return Collections.emptyList();
        }
        List<EqpUserDO> result = eqpUserMapper.selectList(new LambdaQueryWrapperX<EqpUserDO>()
                .in(EqpUserDO::getEqpId, eqpIds));
        return EqpUserConvert.INSTANCE.convertList(result);
    }

    private void setStatusAndColor(EqpPageItemRespVo vo){
        ReportEqpStatusDO statusDO = reportEqpStatusMapper.selectByEqpId(vo.getId());
        if (Objects.isNull(statusDO)){
            return;
        }
        vo.setReportEqpStatus(statusDO.getStatus());
        EqpStatusModelDO model = eqpStatusModelMapper.selectByEqpId(vo.getId());
        if (Objects.isNull(model)){
            return;
        }
        EqpStatusDefinitionDO definition = eqpStatusDefinitionMapper.selectByModelIdAndName(model.getId(), statusDO.getStatus());
        if (Objects.nonNull(definition)){
            vo.setColor(definition.getColor());
        }
    }

    /**
     * 新增腔室
     *
     * @param eqpModuleVo
     */
    private void addEqpModule(EqpModuleVo eqpModuleVo, Long eqpId) {
        EqpModuleDO eqpModuleDO = EqpModuleConvert.INSTANCE.convert(eqpModuleVo);
        eqpModuleDO.setEqpId(eqpId);
        eqpModuleDO.setModuleNumber(UniqueIdGeneratorUtils.generate32BitUniqueId());
        eqpModuleMapper.insert(eqpModuleDO);
        addEqpModuleRepair(eqpModuleVo.getRepairVos(),eqpModuleDO.getId());
    }

    private void setEqpFileInfoIds(EqpDO eqpDO, EqpReqVo eqpReqVo) {

        if (!CollectionUtils.isEmpty(eqpReqVo.getEquipmentPhotos())) {
            eqpDO.setEquipmentPhoto(eqpReqVo.getEquipmentPhotos().stream().map(EqpFileInfoVo::getId).filter(Objects::nonNull).collect(Collectors.toList()));
        } else {
            eqpDO.setEquipmentPhoto(new ArrayList<>());
        }

        if (!CollectionUtils.isEmpty(eqpReqVo.getDocumentDatas())) {
            eqpDO.setDocumentData(eqpReqVo.getDocumentDatas().stream().map(EqpFileInfoVo::getId).filter(Objects::nonNull).collect(Collectors.toList()));
        } else {
            eqpDO.setDocumentData(new ArrayList<>());
        }

    }


    private List<EqpFileInfoVo> getEqpFileInfoVo(List<Long> fileIds) {
        List<EqpFileInfoVo> eqpFileInfoVos = new ArrayList<>();
        if (CollectionUtils.isEmpty(fileIds)) {
            return new ArrayList<>();
        }

        fileIds.forEach(fileId -> {
            FileDTO fileDTO = fileApi.findById(fileId);
            if (fileDTO != null) {
                EqpFileInfoVo eqpFileInfoVo = new EqpFileInfoVo();
                eqpFileInfoVo.setId(fileDTO.getId());
                eqpFileInfoVo.setSize(fileDTO.getSize());
                eqpFileInfoVo.setType(fileDTO.getType());
                eqpFileInfoVo.setName(fileDTO.getName());
                eqpFileInfoVo.setUrl(fileDTO.getUrl());
                eqpFileInfoVo.setSopType(fileDTO.getSopType());
                eqpFileInfoVos.add(eqpFileInfoVo);
            }
        });
        return eqpFileInfoVos;
    }

    /**
     * 从map集合拿fileVO
     * @param fileIds
     * @param map
     * @return
     */
    private List<EqpFileInfoVo> getFileFromMap(List<Long> fileIds,Map<Long,EqpFileInfoVo> map) {
        List<EqpFileInfoVo> eqpFileInfoVos = new ArrayList<>();
        if (CollectionUtils.isEmpty(fileIds)) {
            return new ArrayList<>();
        }
        fileIds.forEach(fileId -> {
            EqpFileInfoVo eqpFileInfoVo = new EqpFileInfoVo();
            if (map.containsKey(fileId)){
                eqpFileInfoVo = map.get(fileId);
                eqpFileInfoVos.add(eqpFileInfoVo);
            }else {
                FileDTO fileDTO = fileApi.findById(fileId);
                if (fileDTO != null) {
                    eqpFileInfoVo.setId(fileDTO.getId());
                    eqpFileInfoVo.setSize(fileDTO.getSize());
                    eqpFileInfoVo.setType(fileDTO.getType());
                    eqpFileInfoVo.setName(fileDTO.getName());
                    eqpFileInfoVo.setUrl(fileDTO.getUrl());
                    eqpFileInfoVo.setSopType(fileDTO.getSopType());
                    eqpFileInfoVos.add(eqpFileInfoVo);
                    map.put(fileId,eqpFileInfoVo);
                }
            }
        });
        return eqpFileInfoVos;
    }


    /**
     * 构建eqp tree 不包含 module 节点
     *
     * @return
     */
    @Override
    public List<FactoryChildrenTreesVO> generateEqpTree() {

        List<FactoryChildrenTreesVO> treesRespVOS = new ArrayList<>();

        List<EqpDO> eqpDOList = eqpMapper.selectList();
        if (CollectionUtils.isEmpty(eqpDOList)) {
            return treesRespVOS;
        }


        // 构建设备节点
        for (EqpDO eqpDO : eqpDOList) {
            FactoryChildrenTreesVO eqpNode = new FactoryChildrenTreesVO();
            eqpNode.setId(eqpDO.getId());
            eqpNode.setEqpId(eqpDO.getId());
            eqpNode.setLevelName("eqp");
            eqpNode.setName(eqpDO.getEqpName());
            eqpNode.setNumber(eqpDO.getEqpNumber());
            eqpNode.setParentId(eqpDO.getTreeId());
            treesRespVOS.add(eqpNode);
        }

        return treesRespVOS;

    }

    private List<EqpInfoVo> queryEqpInfoVos() {

        List<EqpInfoVo> res = new ArrayList<>();

        List<EqpDO> eqpDOList = eqpMapper.selectList();
        if (CollectionUtils.isEmpty(eqpDOList)) {
            return res;
        }

        Map<Long, List<EqpModuleInfoVo>> moduleMap = new HashMap<>();

        List<EqpModuleDO> moduleDOList = eqpModuleMapper.selectList();
        if (!CollectionUtils.isEmpty(moduleDOList)) {
            List<EqpModuleInfoVo> moduleInfoVos = EqpModuleConvert.INSTANCE.convertEqpModuleInfoVoList(moduleDOList);
            moduleMap = moduleInfoVos.stream().collect(Collectors.groupingBy(EqpModuleInfoVo::getEqpId));
        }

        res = EqpConvert.INSTANCE.convertEqpInfoVOList(eqpDOList);
        for (EqpInfoVo eqpInfoVo : res) {
            if (moduleMap.containsKey(eqpInfoVo.getId())) {
                eqpInfoVo.setEqpModuleInfoVos(moduleMap.get(eqpInfoVo.getId()));
            }
        }

        return res;
    }


    /**
     * 构建eqp tree 包含 module 节点
     *
     * @return List<FactoryChildrenTreesVO>
     */
    @Override
    public List<FactoryChildrenTreesVO> generateEqpWithModuleTree() {

        Map<Long, FactoryChildrenTreesVO> eqpMap = new HashMap<>();
        List<FactoryChildrenTreesVO> treesRespVOS = new ArrayList<>();

        List<EqpInfoVo> eqpInfoVos = queryEqpInfoVos();

        // 构建设备节点
        for (EqpInfoVo eqpInfoVo : eqpInfoVos) {
            FactoryChildrenTreesVO eqpNode = new FactoryChildrenTreesVO();
            eqpNode.setId(eqpInfoVo.getId());
            eqpNode.setEqpId(eqpInfoVo.getId());
            eqpNode.setLevelName("eqp");
            eqpNode.setName(eqpInfoVo.getEqpName());
            eqpNode.setNumber(eqpInfoVo.getEqpNumber());
            eqpNode.setParentId(eqpInfoVo.getTreeId());
            eqpMap.put(eqpNode.getId(), eqpNode);
        }

        // 构建模块节点
        for (EqpInfoVo eqpInfoVo : eqpInfoVos) {
            FactoryChildrenTreesVO eqpNode = eqpMap.get(eqpInfoVo.getId());
            if (eqpNode != null && !CollectionUtils.isEmpty(eqpInfoVo.getEqpModuleInfoVos())) {
                List<FactoryChildrenTreesVO> moduleNodes = new ArrayList<>();
                for (EqpModuleInfoVo eqpModuleInfoVo : eqpInfoVo.getEqpModuleInfoVos()) {
                    FactoryChildrenTreesVO moduleNode = new FactoryChildrenTreesVO();
                    moduleNode.setId(eqpModuleInfoVo.getId());
                    moduleNode.setModuleId(eqpModuleInfoVo.getId());
                    moduleNode.setLevelName("chamber");
                    moduleNode.setName(eqpModuleInfoVo.getModuleName());
                    moduleNode.setNumber(eqpModuleInfoVo.getModuleNumber());
                    moduleNode.setParentId(eqpInfoVo.getId());
                    moduleNodes.add(moduleNode);
                }
                eqpNode.setChildrenTrees(moduleNodes);
            }
        }

        // 找出根节点并构建树
        for (FactoryChildrenTreesVO eqpNode : eqpMap.values()) {
//      if (eqpNode.getParentId() == null) {
            treesRespVOS.add(eqpNode);
//      } else {
//        FactoryChildrenTreesVO parentNode = eqpMap.get(eqpNode.getParentId());
//        if (parentNode != null) {
//          if (parentNode.getChildrenTrees() == null) {
//            parentNode.setChildrenTrees(new ArrayList<>());
//          }
//          parentNode.getChildrenTrees().add(eqpNode);
//        }
//      }
        }

        return treesRespVOS;

    }

    @Override
    public EqpPageItemRespVo getDeviceItem(EqpReqVo eqpReqVo) {

        EqpDO eqpDO = eqpMapper.selectByReqVo(eqpReqVo);

        // 获取查询到的设备ID列表
        if (eqpDO == null) {
            return new EqpPageItemRespVo();
        }

        EqpPageItemRespVo eqpPageRespVo = EqpConvert.INSTANCE.convertItem(eqpDO);


        //批量获取moduleIds
        List<EqpModuleDO> eqpModuleList = eqpModuleMapper.selectListByEqpIds(Collections.singletonList(eqpDO.getId()));

        // 批量获取 deptmentName
        //Map<Long, DeptDO> deptMap = deptService.getDeptMap(Collections.singletonList(eqpDO.getDepartment()));

        //转换文档 或 图片
        eqpPageRespVo.setDocumentDatas(getEqpFileInfoVo(eqpDO.getDocumentData()));
        eqpPageRespVo.setEquipmentPhotos(getEqpFileInfoVo(eqpDO.getEquipmentPhoto()));

        // 关联查询结果
        if (!CollectionUtils.isEmpty(eqpModuleList)) {
            List<EqpModuleVo> eqpModuleVos = new ArrayList<>();
            eqpModuleList.forEach(eqpModuleDO -> {
                EqpModuleVo eqpModuleVo = EqpModuleConvert.INSTANCE.convert(eqpModuleDO);
                // 组件添加关键备件关联
                eqpModuleVo.setRepairVos(selectModuleRepair(eqpModuleDO.getId()));
                eqpModuleVos.add(eqpModuleVo);
            });

            // 设置关联信息到 EqpPageRespVo 中
            eqpPageRespVo.setEqpModuleVos(eqpModuleVos);

        }
        // 初始化一个空数组 如果为null 前端设备添加联系人报错
        eqpPageRespVo.setPersons(new ArrayList<>());
        // 获取设备对应联系人
        List<EqpUserDO> result = eqpUserMapper.selectList(new LambdaQueryWrapperX<EqpUserDO>().eq(EqpUserDO::getEqpId, eqpDO.getId()));
        if (!CollectionUtils.isEmpty(result)) {
            List<EqpUserVO> persons = new ArrayList<>();
            result.forEach(res -> {
                EqpUserVO person = EqpUserConvert.INSTANCE.convert(res);
                persons.add(person);
            });
            eqpPageRespVo.setPersons(persons);
        }
        // 返回部门名称
        if (eqpDO.getDepartment() != null) {
            EqpPageItemRespVo.Dept dept = new Dept();
            dept.setName(eqpDO.getDepartment());
            eqpPageRespVo.setDept(dept);
        }
//
//    if (deptMap.containsKey(eqpDO.getDepartmentId())){
//      eqpPageRespVo.setDept(EqpConvert.INSTANCE.convert(deptMap.get(eqpDO.getDepartmentId())));
//    }
        eqpPageRespVo.setLife(getEqpLife(eqpPageRespVo.getManufactureDate(),eqpPageRespVo.getExpiryPeriod(),eqpPageRespVo.getExpiryPeriodUnit()));
        // 设备状态和颜色
        setStatusAndColor(eqpPageRespVo);
        return eqpPageRespVo;

    }

    private Long getEqpLife(LocalDateTime manufactureDate, Integer expiryPeriod, String expiryPeriodUnit){
        if ( Objects.nonNull(manufactureDate) || Objects.nonNull(expiryPeriod) || StrUtil.isNotBlank(expiryPeriodUnit)) {
            // 入厂时间
            switch (expiryPeriodUnit) {
                case "天":
                    manufactureDate = manufactureDate.plusDays(Convert.toLong(expiryPeriod));
                    break;
                case "月":
                    manufactureDate = manufactureDate.plusMonths(Convert.toLong(expiryPeriod));
                    break;
                case "年":
                    manufactureDate = manufactureDate.plusYears(Convert.toLong(expiryPeriod));
                    break;
            }
            // 当前时间跟过期时间间隔时长
            Duration between = LocalDateTimeUtil.between(LocalDateTime.now(), manufactureDate);
            // 剩余天数
            return between.toDays();
        }
        return null;
    }

    public List<EqpDO> selectList(EqpExportReqVo eqpExportReqVo) {
        return eqpMapper.selectEqpList(eqpExportReqVo);
    }


    @Override
    public List<EqpExcelVO> getEqpExcelList(EqpExportReqVo reqVO) {
        // 获得设备列表
        List<EqpDO> eqps = selectList(reqVO);
        List<EqpExcelVO> excelEqps = new ArrayList<>(eqps.size());
        eqps.forEach(eqpDO -> {
            EqpExcelVO excelVO = EqpConvert.INSTANCE.convert01(eqpDO);
            excelEqps.add(excelVO);
        });
        return excelEqps;
    }

    @Override
    @Transactional(rollbackFor = Exception.class) // 添加事务，异常则回滚所有导入
    public EqpExcelRespVO importEqpList(List<EqpExcelVO> importEqps, Boolean updateSupport, Long treeId) {
        AtomicReference<Integer> insert = new AtomicReference<>(0);
        AtomicReference<Integer> update = new AtomicReference<>(0);
        AtomicReference<Integer> skip = new AtomicReference<>(0);
        List<EqpFailVO> eqpFailList = new ArrayList<>();
        if (CollUtil.isEmpty(importEqps)) {
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.EQP_IMPORT_LIST_IS_EMPTY);
        }
        // <设备编号，设备集合>
        Map<String, List<EqpDO>> eqpNumber_list = eqpMapper.selectList(new LambdaQueryWrapperX<EqpDO>().select(EqpDO::getId, EqpDO::getEqpNumber, EqpDO::getDepartment))
                .stream().collect(Collectors.groupingBy(EqpDO::getEqpNumber));
        importEqps.forEach(importEqp -> {
            EqpReqVo eqpReqVo = EqpConvert.INSTANCE.convert(importEqp);
            eqpReqVo.setTreeId(treeId);
            // 校验，判断是否有不符合的原因
            String failReason = validateEqpData(eqpReqVo);
            // 如果失败 添加到集合 继续下一条
            if (StrUtil.isNotBlank(failReason)) {
                EqpFailVO eqpFailVO = new EqpFailVO();
                BeanUtils.copyProperties(importEqp, eqpFailVO);
                eqpFailVO.setFailReason(failReason);
                eqpFailList.add(eqpFailVO);
                return;
            }
            EqpDO eqpDO = null;
            if (eqpNumber_list.containsKey(eqpReqVo.getEqpNumber())) {
                // 获取相同设备编号的设备
                List<EqpDO> eqpList = eqpNumber_list.get(eqpReqVo.getEqpNumber());
                if (eqpList.size() == 1) {
                    eqpDO = eqpList.get(0);
                } else if (eqpList.size() > 1) {
                    // 如果设备编号重复 比较设备的使用部门
                    for (EqpDO eqp : eqpList) {
                        if (Objects.equals(eqp.getDepartment(), eqpReqVo.getDepartment())) {
                            eqpDO = eqp;
                        }
                    }
                }
            }
            // 如果数据库存在该设备
            if (Objects.nonNull(eqpDO)) {
                // 如果支持修改
                if (Objects.nonNull(updateSupport) && updateSupport) {
                    Long eqpId = eqpDO.getId();
                    eqpReqVo.setId(eqpId);
                    // 修改方法此值为空 报错
                    eqpReqVo.setEqpModuleVos(new ArrayList<>());
                    // 修改设备编号
                    updateEqp(eqpReqVo);
                    // 插入数量++
                    update.getAndSet(update.get() + 1);
                    return;
                }
                // 跳过数量++
                skip.getAndSet(skip.get() + 1);
            } else {// 不存在就创建设备
                createEqp(eqpReqVo);
                // 插入数量++
                insert.getAndSet(insert.get() + 1);
            }
        });
        return new EqpExcelRespVO(insert.get(), update.get(), skip.get(), eqpFailList);
    }

    /**
     * 校验数据非空
     *
     * @param eqpReqVo
     */
    private String validateEqpData(EqpReqVo eqpReqVo) {
        // 校验设备名称
        if (StrUtil.isBlank(eqpReqVo.getEqpName())) {
//      throw ServiceExceptionUtil.exception(ErrorCodeConstants.EQP_NAME_IS_EMPTY);
            return ErrorCodeConstants.EQP_NAME_IS_EMPTY.getMsg();
        }
        eqpReqVo.setEqpName(eqpReqVo.getEqpName().trim());
        // 校验设备编号
        if (StrUtil.isBlank(eqpReqVo.getEqpNumber())) {
//      throw ServiceExceptionUtil.exception(ErrorCodeConstants.EQP_NAME_IS_EMPTY);
            return ErrorCodeConstants.EQP_NAME_IS_EMPTY.getMsg();
        }
        eqpReqVo.setEqpNumber(eqpReqVo.getEqpNumber().trim());
        // 校验设备类别
        if (StrUtil.isBlank(eqpReqVo.getCategory())) {
//      throw ServiceExceptionUtil.exception(ErrorCodeConstants.EQP_CATEGORY_IS_EMPTY);
            return ErrorCodeConstants.EQP_CATEGORY_IS_EMPTY.getMsg();
        }
        eqpReqVo.setCategory(eqpReqVo.getCategory().trim());
        // 检验层级
        if (Objects.isNull(eqpReqVo.getTreeId())) {
//      throw ServiceExceptionUtil.exception(ErrorCodeConstants.EQP_TREEID_IS_EMPTY);
            return ErrorCodeConstants.EQP_TREEID_IS_EMPTY.getMsg();
        }
        // 检验规格类型
        if (StrUtil.isBlank(eqpReqVo.getEqpModel())) {
//      throw ServiceExceptionUtil.exception(ErrorCodeConstants.EQP_MODEL_IS_EMPTY);
            return ErrorCodeConstants.EQP_MODEL_IS_EMPTY.getMsg();
        }
        eqpReqVo.setEqpModel(eqpReqVo.getEqpModel().trim());
        // 检验生产厂家
        if (StrUtil.isBlank(eqpReqVo.getManufacturer())) {
//      throw ServiceExceptionUtil.exception(ErrorCodeConstants.EQP_MANUFACTURER_IS_EMPTY);
            return ErrorCodeConstants.EQP_MANUFACTURER_IS_EMPTY.getMsg();
        }
        eqpReqVo.setManufacturer(eqpReqVo.getManufacturer().trim());
        // 检验入厂时间
        if (Objects.isNull(eqpReqVo.getManufactureDate())) {
//      throw ServiceExceptionUtil.exception(ErrorCodeConstants.EQP_DATE_IS_EMPTY);
            return ErrorCodeConstants.EQP_DATE_IS_EMPTY.getMsg();
        }
        // 检验使用期限
        if (Objects.isNull(eqpReqVo.getExpiryPeriod())) {
//      throw ServiceExceptionUtil.exception(ErrorCodeConstants.EQP_EXPIRE_IS_EMPTY);
            return ErrorCodeConstants.EQP_EXPIRE_IS_EMPTY.getMsg();
        }
        // 检验使用期限单位
        if (StrUtil.isBlank(eqpReqVo.getExpiryPeriodUnit())) {
//      throw ServiceExceptionUtil.exception(ErrorCodeConstants.EQP_EXPIREUNIT_IS_EMPTY);
            return ErrorCodeConstants.EQP_EXPIREUNIT_IS_EMPTY.getMsg();
        }
        eqpReqVo.setExpiryPeriodUnit(eqpReqVo.getExpiryPeriodUnit().trim());
        // 检验使用部门
        if (StrUtil.isBlank(eqpReqVo.getDepartment())) {
//      throw ServiceExceptionUtil.exception(ErrorCodeConstants.EQP_DEPARTMENT_IS_EMPTY);
            return ErrorCodeConstants.EQP_DEPARTMENT_IS_EMPTY.getMsg();
        }
        eqpReqVo.setDepartment(eqpReqVo.getDepartment().trim());
        return null;
    }


    /**
     * 批量上传sop文档
     *
     * @param eqpReqVo
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean uploadSop(EqpSopVO eqpReqVo) {
        // 如果设备id不为空
        if (!CollectionUtils.isEmpty(eqpReqVo.getEqpIds())) {
            // 如果上传的sop文档不为空
            if (!CollectionUtils.isEmpty(eqpReqVo.getDocumentDatas())) {
                LambdaQueryWrapperX<EqpDO> wrapperX = new LambdaQueryWrapperX<>();
                wrapperX.inIfPresent(EqpDO::getId, eqpReqVo.getEqpIds());
                wrapperX.select(EqpDO::getId, EqpDO::getDocumentData);
                // 获取对应设备 修改属性
                List<EqpDO> eqpDOS = eqpMapper.selectList(wrapperX);
                for (EqpDO eqpDO : eqpDOS) {
                    // 文档ids
                    List<Long> documentDataIds = eqpReqVo.getDocumentDatas().stream().map(EqpFileInfoVo::getId)
                            .filter(Objects::nonNull).collect(Collectors.toList());
                    if (CollectionUtils.isEmpty(eqpDO.getDocumentData())) {
                        eqpDO.setDocumentData(documentDataIds);
                    } else {
                        List<Long> documentData = eqpDO.getDocumentData();
                        documentData.addAll(documentDataIds);
                    }
                }
                // 更新
                eqpMapper.updateBatch(eqpDOS);
            }
        }
        return true;
    }

    @Override
    public List<EqpFileInfoVo> getSop(Long eqpId, String sopType) {
        EqpDO eqpDO = eqpMapper.selectById(eqpId);
        if (Objects.nonNull(eqpDO)) {
            List<EqpFileInfoVo> sops = getEqpFileInfoVo(eqpDO.getDocumentData());
            // 移除文档类型不相同的文档
            sops.removeIf(sop -> !Objects.equals(sop.getSopType(), sopType));
            return sops;
        }
        return Collections.emptyList();
    }

    /**
     * 根据设备名跟使用部门获取相关信息
     *
     * @param eqpReqVo
     * @return
     */
    @Override
    public EqpInfoVo getDeviceItemByName(EqpReqVo eqpReqVo) {
        // 获取设备编号使用部门查设备
        EqpDO eqpDO = eqpMapper.selectByReqVo(eqpReqVo);


        if (eqpDO == null) {
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.EQP_NULL);
        }

        EqpInfoVo result = EqpConvert.INSTANCE.convertToInfoVO(eqpDO);


        //批量获取moduleIds
        List<EqpModuleDO> eqpModuleList = eqpModuleMapper.selectListByEqpIds(Collections.singletonList(eqpDO.getId()));


        //转换文档 或 图片
        result.setDocumentDatas(getEqpFileInfoVo(eqpDO.getDocumentData()));
        result.setEquipmentPhotos(getEqpFileInfoVo(eqpDO.getEquipmentPhoto()));

        if (!CollectionUtils.isEmpty(eqpModuleList)) {
            List<EqpModuleInfoVo> eqpModuleInfoVos = EqpModuleConvert.INSTANCE.convertEqpModuleInfoVoList(eqpModuleList);
            result.setEqpModuleInfoVos(eqpModuleInfoVos);

        }
        // 初始化一个空数组 如果为null 前端设备添加联系人报错
        result.setPersons(new ArrayList<>());
        // 获取设备对应联系人
        List<EqpUserDO> personDOs = eqpUserMapper.selectList(new LambdaQueryWrapperX<EqpUserDO>().eq(EqpUserDO::getEqpId, eqpDO.getId()));
        if (!CollectionUtils.isEmpty(personDOs)) {
            List<EqpUserVO> persons = new ArrayList<>();
            personDOs.forEach(res -> {
                EqpUserVO person = EqpUserConvert.INSTANCE.convert(res);
                persons.add(person);
            });
            result.setPersons(persons);
        }

        return result;
    }

    @Override
    public Map<String, List<EqpDO>> getEqpsByDepartment() {
        Map<String, List<EqpDO>> res = new HashMap<>();
        List<EqpDO> eqps = eqpMapper.selectList();
        eqps.forEach(eqp -> {
            res.put(eqp.getDepartment(), new ArrayList<>());
        });
        eqps.forEach(eqp -> {
            res.get(eqp.getDepartment()).add(eqp);
        });
        res.forEach((dept, values) -> {
            values.sort(Comparator.comparing(EqpDO::getEqpName));
            res.put(dept, values);
        });
        return res;

    }

    /**
     * 删除后新增关键备件关联
     * @param repairVos
     * @param eqpModuleId
     */
    private void addEqpModuleRepair(List<ModuleRepairVo> repairVos,Long eqpModuleId){
        eqpModuleRepairMapper.deleteByModuleId(eqpModuleId);
        if (CollUtil.isEmpty(repairVos)){
            return;
        }
        for (ModuleRepairVo repairVo : repairVos) {
            ModuleRepairDO moduleRepairDO = EqpModuleRepairConvert.INSTANCE.convert(repairVo);
            moduleRepairDO.setEqpModuleId(eqpModuleId);
            eqpModuleRepairMapper.insert(moduleRepairDO);
        }
    }

    private List<ModuleRepairVo> selectModuleRepair(Long eqpModuleId){
        List<ModuleRepairDO> moduleRepairDOS = eqpModuleRepairMapper.selectByModuleId(eqpModuleId);
        return EqpModuleRepairConvert.INSTANCE.convertList(moduleRepairDOS);
    }

    private List<ModuleRepairVo> selectModulesRepair(List<Long> eqpModuleIds){
        if (eqpModuleIds.isEmpty()){
            return Collections.emptyList();
        }
        List<ModuleRepairDO> moduleRepairDOS = eqpModuleRepairMapper.selectByModuleIds(eqpModuleIds);
        return EqpModuleRepairConvert.INSTANCE.convertList(moduleRepairDOS);
    }

    @Override
    public List<EqpModuleRepairSimpleVO> getKeySpare(Long eqpId) {
        List<EqpModuleRepairSimpleVO>  res = new ArrayList<>();
        if (Objects.isNull( eqpId)){
            return res;
        }
        List<EqpModuleDO> eqpModuleDOS = eqpModuleMapper.selectListByEqpId(eqpId);
        for (EqpModuleDO eqpModuleDO : eqpModuleDOS) {
            List<ModuleRepairDO> moduleRepairDOS = eqpModuleRepairMapper.selectByModuleId(eqpModuleDO.getId());
            for (ModuleRepairDO moduleRepairDO : moduleRepairDOS) {
                res.add(new EqpModuleRepairSimpleVO(eqpModuleDO.getModuleName(),moduleRepairDO.getDisplayName()));
            }
        }
        return res;
    }

    @Override
    public List<EqpModuleRepairIdVO> getKeySpareAndRepairId(Long eqpId) {
        List<EqpModuleRepairIdVO>  res = new ArrayList<>();
        if (Objects.isNull( eqpId)){
            return res;
        }
        List<EqpModuleDO> eqpModuleDOS = eqpModuleMapper.selectListByEqpId(eqpId);
        for (EqpModuleDO eqpModuleDO : eqpModuleDOS) {
            List<ModuleRepairDO> moduleRepairDOS = eqpModuleRepairMapper.selectByModuleId(eqpModuleDO.getId());
            for (ModuleRepairDO moduleRepairDO : moduleRepairDOS) {
                res.add(new EqpModuleRepairIdVO(eqpModuleDO.getModuleName(),moduleRepairDO.getDisplayName(),moduleRepairDO.getRepairIds()));
            }
        }
        return res;
    }

    @Override
    @DataPermission(enable = false)
    public Boolean changeStatus(String eqpNumber, String logic) {
        if (StrUtil.isBlank(eqpNumber) || StrUtil.isBlank(logic)){
            return false;
        }
        EqpDO eqpDO = eqpMapper.selectByReqVo(new EqpReqVo().setEqpNumber(eqpNumber));
        if (Objects.isNull(eqpDO)){
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.EQP_NULL);
        }
        eqpStatusModelService.changeStatusByLogic(eqpDO.getId(),logic);
        return true;
    }

    @Override
    public Set<String> getAllStatus() {
        return eqpStatusDefinitionMapper.selectList().stream().map(EqpStatusDefinitionDO::getStatusName).collect(Collectors.toSet());
    }

    @Override
    public List<EqpCardVO> getEqpCardConfig() {
        return EqpCardConfigConvert.INSTANCE.convertList(eqpCardConfigMapper.selectList());
    }


    @Override
    @Transactional
    public Boolean updateCardConfig(List<EqpCardVO> list) {
        List<EqpCardConfigDO> updateList = EqpCardConfigConvert.INSTANCE.convertList01(list);
        int sort = 1;
        // 排序
        for (EqpCardConfigDO entity : updateList) {
            entity.setSort(sort);
            sort++;
        }
        eqpCardConfigMapper.updateBatch(updateList);
        return true;
    }

    @Override
    public List<EqpOuterVO> getEqpSimpleList() {
        List<EqpDO> list = eqpMapper.selectList(new LambdaQueryWrapperX<EqpDO>().select(EqpDO::getId, EqpDO::getEqpName,
                EqpDO::getEqpNumber, EqpDO::getInstallLocation, EqpDO::getCategory,EqpDO::getFactoryNumber).orderByAsc(EqpDO::getEqpName));
        List<ReportEqpStatusDO> statusList = reportEqpStatusMapper.selectList(new LambdaQueryWrapperX<ReportEqpStatusDO>()
                .select(ReportEqpStatusDO::getEqpId, ReportEqpStatusDO::getStatus).isNotNull(ReportEqpStatusDO::getStatus));
        Map<Long, String> eqpId_status = statusList.stream().collect(Collectors.toMap(ReportEqpStatusDO::getEqpId, ReportEqpStatusDO::getStatus,(o1,o2)->o1));
        List<EqpOuterVO> resList = new ArrayList<>();
        for (EqpDO eqpDO : list) {
            EqpOuterVO eqpOuterVO = EqpConvert.INSTANCE.convertSimple(eqpDO);
            eqpOuterVO.setStatus(eqpId_status.get(eqpDO.getId()));
            resList.add(eqpOuterVO);
        }
        return resList;
    }

    @Override
    public List<LogicStatusVo> getStatusLogicList() {
        return eqpStatusDefinitionMapper.selectList().stream().map(o->{
            LogicStatusVo logicStatusVo = new LogicStatusVo();
            logicStatusVo.setLogic(o.getLogic());
            logicStatusVo.setName(o.getStatusName());
            return logicStatusVo;
        }).collect(Collectors.toList());
    }

    @Override
    public List<EqpStatusVo> getEqpStatus(String eqpNumber) {
        if (StrUtil.isNotBlank(eqpNumber)){
            EqpDO eqpDO = eqpMapper.selectByReqVo(new EqpReqVo().setEqpNumber(eqpNumber));
            if (Objects.nonNull(eqpDO)){
                EqpStatusVo eqpStatusVo = new EqpStatusVo();
                eqpStatusVo.setEqpNumber(eqpDO.getEqpNumber());
                ReportEqpStatusDO eqpStatusDO = reportEqpStatusMapper.selectByEqpId(eqpDO.getId());
                if (Objects.nonNull(eqpStatusDO)){
                    eqpStatusVo.setStatus(eqpStatusDO.getStatus());
                }
                return Collections.singletonList(eqpStatusVo);
            }else {
                throw new RuntimeException("未找到设备编号为："+eqpNumber+"的设备信息");
            }
        }else {
            List<EqpStatusVo> res = new ArrayList<>();
            List<EqpDO> eqpDOList = eqpMapper.selectList(new LambdaQueryWrapperX<EqpDO>().select(EqpDO::getId, EqpDO::getEqpNumber));
            Map<Long, String> eqpId_status = reportEqpStatusMapper.selectList(new LambdaQueryWrapperX<ReportEqpStatusDO>()
                    .select(ReportEqpStatusDO::getEqpId, ReportEqpStatusDO::getStatus)).stream().peek(o->{
                        if (StrUtil.isBlank(o.getStatus())){
                            o.setStatus("");
                        }
                    })
                    .collect(Collectors.toMap(ReportEqpStatusDO::getEqpId, ReportEqpStatusDO::getStatus, (o1, o2) -> o1));
            for (EqpDO eqpDO : eqpDOList) {
                EqpStatusVo eqpStatusVo = new EqpStatusVo();
                eqpStatusVo.setEqpNumber(eqpDO.getEqpNumber());
                eqpStatusVo.setStatus(eqpId_status.getOrDefault(eqpDO.getId(),null));
                res.add(eqpStatusVo);
            }
            return res;
        }
    }
}