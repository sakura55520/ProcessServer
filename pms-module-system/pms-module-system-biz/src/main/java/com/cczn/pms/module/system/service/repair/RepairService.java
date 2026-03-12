package com.cczn.pms.module.system.service.repair;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.system.api.repair.dto.RepairInfoDTO;
import com.cczn.pms.module.system.controller.admin.repair.vo.repair.*;
import com.cczn.pms.module.system.dal.dataobject.repair.RepairDO;

import java.util.List;

public interface RepairService {

  /**
   * 创建配件 接口类
   *
   * @param repairVo 配件信息
   * @return 配件编号
   */
  Long createRepair(RepairVo repairVo);

  /**
   * 更新配件 接口类
   *
   * @param repairVo 配件信息
   */
  Long updateRepair(Long id, RepairVo repairVo);

  /**
   * 删除配件 接口类
   *
   * @param id 配件ID
   */
  void deleteRepair(Long id);

  /**
   * repair 翻页查询 接口类
   * @param repairPageReqVo 分页条件
   * @return 分页列表
   */
  PageResult<RepairPageRespVo> getRepairPage(RepairPageReqVo repairPageReqVo);

  RepairInfoDTO getRepairDtoById(Long id);

  /**
   * 查询单个RepairVo
   * @param repairReqVo
   * @return
   */
  RepairInfoVo getRepairInfoVo(RepairReqVo repairReqVo);

  List<RepairExcelVO> getRepairExcelList(RepairReqVo reqVO);

  RepairExcelRespVO importRepairList(List<RepairExcelVO> importRepairs, Boolean updateSupport);

  /**
   * 获取所有备件信息（不携带关联信息）
   * @return
   */
  List<RepairDO> getListRepair();
}
