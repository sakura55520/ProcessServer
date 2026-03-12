package com.cczn.pms.module.system.service.warehouse;

import com.cczn.pms.module.system.api.warehouse.DTO.WarehouseDTO;
import com.cczn.pms.module.system.controller.admin.warehouse.vo.WarehouseChildrenTreesVO;
import com.cczn.pms.module.system.controller.admin.warehouse.vo.WarehouseReqVo;
import java.util.List;

public interface WarehouseService {


  /**
   * 创建
   * @param warehouseReqVo
   * @return
   */
  Long addWarehouseNode(WarehouseReqVo warehouseReqVo);

  /**
   * 更新节点信息
   * @param warehouseReqVo
   * @return
   */
  Long updateWarehouseNode(Long id, WarehouseReqVo warehouseReqVo);

  /**
   * 删除节点
   */
  void deleteWarehouseNode(Long warehouseId);

  /**
   * 仓库节点接口类
   * @return
   */
  List<WarehouseChildrenTreesVO> queryWarehouseTree();

  WarehouseDTO queryDTOById(Long id);

  /**
   * 获取当前节点所有节点id包括当前节点
   * @param
   * @return
   */
   List<Long> getWarehouseTree(Long parentId);

  /**
   * 查nc仓
   * @param
   * @return
   */
  WarehouseDTO queryNcDTO();


  List<WarehouseDTO> selectList();
}
