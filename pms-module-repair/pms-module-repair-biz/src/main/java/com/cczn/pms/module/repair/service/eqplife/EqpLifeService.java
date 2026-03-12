package com.cczn.pms.module.repair.service.eqplife;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.repair.controller.admin.eqplife.vo.EqpLifeCreateReqVO;
import com.cczn.pms.module.repair.controller.admin.eqplife.vo.EqpLifeExportReqVO;
import com.cczn.pms.module.repair.controller.admin.eqplife.vo.EqpLifePageReqVO;
import com.cczn.pms.module.repair.controller.admin.eqplife.vo.EqpLifeUpdateReqVO;
import com.cczn.pms.module.repair.dal.dataobject.eqplife.EqpLifeDO;

import javax.validation.Valid;
import java.util.Collection;
import java.util.List;

/**
 * 设备寿命管理 Service 接口
 *
 * @author 管理员
 */
public interface EqpLifeService {

    /**
     * 创建设备寿命管理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createEqpLife(@Valid EqpLifeCreateReqVO createReqVO);

    /**
     * 更新设备寿命管理
     *
     * @param updateReqVO 更新信息
     */
    void updateEqpLife(@Valid EqpLifeUpdateReqVO updateReqVO);

    /**
     * 删除设备寿命管理
     *
     * @param id 编号
     */
    void deleteEqpLife(Long id);

    /**
     * 获得设备寿命管理
     *
     * @param id 编号
     * @return 设备寿命管理
     */
    EqpLifeDO getEqpLife(Long id);

    /**
     * 获得设备寿命管理列表
     *
     * @param ids 编号
     * @return 设备寿命管理列表
     */
    List<EqpLifeDO> getEqpLifeList(Collection<Long> ids);

    /**
     * 获得设备寿命管理分页
     *
     * @param pageReqVO 分页查询
     * @return 设备寿命管理分页
     */
    PageResult<EqpLifeDO> getEqpLifePage(EqpLifePageReqVO pageReqVO);

    /**
     * 获得设备寿命管理列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 设备寿命管理列表
     */
    List<EqpLifeDO> getEqpLifeList(EqpLifeExportReqVO exportReqVO);

}
