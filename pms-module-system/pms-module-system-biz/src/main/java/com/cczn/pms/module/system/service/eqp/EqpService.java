package com.cczn.pms.module.system.service.eqp;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.system.controller.admin.eqp.vo.eqpCard.EqpCardVO;
import com.cczn.pms.module.system.controller.admin.eqp.vo.eqpInfo.*;
import com.cczn.pms.module.system.controller.admin.eqp.vo.eqpModule.EqpModuleRepairIdVO;
import com.cczn.pms.module.system.controller.admin.eqp.vo.eqpModule.EqpModuleRepairSimpleVO;
import com.cczn.pms.module.system.controller.admin.eqp.vo.eqpModule.ModuleRepairVo;
import com.cczn.pms.module.system.controller.admin.eqp.vo.toMes.EqpStatusVo;
import com.cczn.pms.module.system.controller.admin.eqp.vo.toMes.LogicStatusVo;
import com.cczn.pms.module.system.controller.admin.factory.vo.FactoryChildrenTreesVO;
import com.cczn.pms.module.system.dal.dataobject.eqp.EqpDO;

import java.util.List;
import java.util.Map;
import java.util.Set;

public interface EqpService {

  /**
   * 新增eqp 接口类
   * @param eqpReqVo
   * @return
   */
  Long createEqp(EqpReqVo eqpReqVo);

  /**
   * 更新接口
   * @param eqpReqVo
   * @return
   */
  Long updateEqp(EqpReqVo eqpReqVo);

  /**
   * 删除设备
   */
  void deleteEqp(Long id);

  /**
   * 翻页查询设备列表
   * @param eqpPageReqVo
   * @return
   */
  PageResult<EqpPageItemRespVo> getDevices(EqpPageReqVo eqpPageReqVo);

  /**
   * 返回eqp节点 接口
   * @return
   */
  List<FactoryChildrenTreesVO> generateEqpWithModuleTree();


  List<EqpPageItemRespVo> getEqpRespVos(List<EqpDO> eqpList, List<Long> sortedEqpIds);

  /**
   * 返回eqp 节点 和 moduel节点 接口
   * @return
   */
  List<FactoryChildrenTreesVO> generateEqpTree();


  EqpPageItemRespVo getDeviceItem(EqpReqVo eqpReqVo);


  /**
   * 获取设备导出列表
   * @param reqVO
   * @return
   */
  List<EqpExcelVO> getEqpExcelList(EqpExportReqVo reqVO);


  EqpExcelRespVO importEqpList(List<EqpExcelVO> importEqps, Boolean updateSupport,Long treeId);

  /**
   * 批量保存sop文档
   * @param eqpReqVo
   * @return
   */
  Boolean uploadSop(EqpSopVO eqpReqVo);

  /**
   * 获取文档
   * @param eqpId
   * @param sopType
   * @return
   */
  List<EqpFileInfoVo> getSop(Long eqpId, String sopType);

  /**
   * 根据设备编号 使用部门获取对应设备
   * @return
   */
  EqpInfoVo getDeviceItemByName(EqpReqVo eqpReqVo);

  Map<String, List<EqpDO>> getEqpsByDepartment();

  List<EqpModuleRepairSimpleVO> getKeySpare(Long eqpId);

  List<EqpModuleRepairIdVO> getKeySpareAndRepairId(Long eqpId);

  /**
   * 更新设备状态
   * @param eqpNumber
   * @param logic
   * @return
   */
  Boolean changeStatus(String eqpNumber, String logic);

  /**
   * 获取所有设备状态名
   * @return
   */
  Set<String> getAllStatus();


  /**
   * 获取设备卡状态
   * @return
   */
  List<EqpCardVO> getEqpCardConfig();


  /**
   * 更新设备卡片
   * @param list
   * @return
   */
  Boolean updateCardConfig(List<EqpCardVO> list);


  /**
   * 对外设备列表
   * @return
   */
  List<EqpOuterVO> getEqpSimpleList();

  /**
   * 获取设备状态逻辑名与name
   * @return
   */
  List<LogicStatusVo> getStatusLogicList();

  /**
   * 获取设备状态
   * @param eqpNumber
   * @return
   */
  List<EqpStatusVo> getEqpStatus(String eqpNumber);
}
