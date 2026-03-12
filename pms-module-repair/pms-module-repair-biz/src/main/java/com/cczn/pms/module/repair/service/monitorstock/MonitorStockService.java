package com.cczn.pms.module.repair.service.monitorstock;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.repair.controller.admin.monitorstock.vo.MonitorStockCreateReqVO;
import com.cczn.pms.module.repair.controller.admin.monitorstock.vo.MonitorStockExportReqVO;
import com.cczn.pms.module.repair.controller.admin.monitorstock.vo.MonitorStockPageReqVO;
import com.cczn.pms.module.repair.controller.admin.monitorstock.vo.MonitorStockUpdateReqVO;
import com.cczn.pms.module.repair.dal.dataobject.monitorstock.MonitorStockDO;

import java.util.Collection;
import java.util.List;
import javax.validation.Valid;

/**
 * 仓库配件监控规则 Service 接口
 *
 * @author 管理员
 */
public interface MonitorStockService {

    /**
     * 创建仓库配件监控规则
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createMonitorStock(@Valid MonitorStockCreateReqVO createReqVO);

    /**
     * 更新仓库配件监控规则
     *
     * @param updateReqVO 更新信息
     */
    void updateMonitorStock(@Valid MonitorStockUpdateReqVO updateReqVO);

    /**
     * 删除仓库配件监控规则
     *
     * @param id 编号
     */
    void deleteMonitorStock(Long id);

    /**
     * 获得仓库配件监控规则
     *
     * @param id 编号
     * @return 仓库配件监控规则
     */
    MonitorStockDO getMonitorStock(Long id);

    /**
     * 获得仓库配件监控规则列表
     *
     * @param ids 编号
     * @return 仓库配件监控规则列表
     */
    List<MonitorStockDO> getMonitorStockList(Collection<Long> ids);

    /**
     * 获得仓库配件监控规则分页
     *
     * @param pageReqVO 分页查询
     * @return 仓库配件监控规则分页
     */
    PageResult<MonitorStockDO> getMonitorStockPage(MonitorStockPageReqVO pageReqVO);

    /**
     * 获得仓库配件监控规则列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 仓库配件监控规则列表
     */
    List<MonitorStockDO> getMonitorStockList(MonitorStockExportReqVO exportReqVO);

}
