package com.cczn.pms.module.system.service.factory;

import com.cczn.pms.module.system.controller.admin.factory.vo.FactoryChildrenTreesVO;
import com.cczn.pms.module.system.controller.admin.factory.vo.FactoryReqVo;
import java.util.List;

/**
 * 工厂模型 service 接口
 */
public interface FactoryService {

  /**
   * 创建
   * @param factoryReqVo
   * @return
   */
  Long addFactoryNode(FactoryReqVo factoryReqVo);

  /**
   * 更新节点信息
   * @param factoryId
   * @param factoryReqVo
   * @return
   */
  Long updateFactoryNode(Long factoryId, FactoryReqVo factoryReqVo);

  /**
   * 删除节点
   */
  void deleteFactoryNode(Long factoryId);

  /**
   * 查询工厂节点
   * @return
   */
   List<FactoryChildrenTreesVO> queryFactoryTreeModel();

  /**
   * 查询工厂节点所有设备 type 0:eqp节点 1:module节点
   * @return
   */
  List<FactoryChildrenTreesVO> queryFactoryIncludeEqpTree(int type);

 }
