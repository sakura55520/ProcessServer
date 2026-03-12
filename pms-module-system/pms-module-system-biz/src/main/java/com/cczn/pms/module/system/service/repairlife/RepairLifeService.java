package com.cczn.pms.module.system.service.repairlife;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.system.controller.admin.repairlife.vo.*;
import com.cczn.pms.module.system.dal.dataobject.repairlife.RepairLifeDO;

import javax.validation.Valid;
import java.util.List;

/**
 * 备件寿命 Service 接口
 *
 * @author 管理员
 */
public interface RepairLifeService {

    /**
     * 创建备件寿命
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createRepairLife(@Valid RepairLifeCreateReqVO createReqVO);

    /**
     * 更新备件寿命
     *
     * @param updateReqVO 更新信息
     */
    void updateRepairLife(@Valid RepairLifeUpdateReqVO updateReqVO);

    /**
     * 删除备件寿命
     *
     * @param id 编号
     */
    void deleteRepairLife(Long id);

    /**
     * 获得备件寿命
     *
     * @param id 编号
     * @return 备件寿命
     */
    RepairLifeDO getRepairLife(Long id);


    /**
     * 获得备件寿命分页
     *
     * @param pageReqVO 分页查询
     * @return 备件寿命分页
     */
    PageResult<RepairLifeRespVO> getRepairLifePage(RepairLifePageReqVO pageReqVO);


    /**
     * 计算备件剩余寿命
     * @param eqpId
     * @param repairId
     * @return
     */
    Integer countLife(Long eqpId, Long repairId);

    LifeExcelRespVO importLifeList(List<RepairLifeExcelVO> importLifes, Long eqpId);
}
