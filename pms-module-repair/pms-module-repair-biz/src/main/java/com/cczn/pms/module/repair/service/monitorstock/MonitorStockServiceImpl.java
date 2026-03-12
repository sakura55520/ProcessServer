package com.cczn.pms.module.repair.service.monitorstock;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.repair.controller.admin.monitorstock.vo.MonitorStockCreateReqVO;
import com.cczn.pms.module.repair.controller.admin.monitorstock.vo.MonitorStockExportReqVO;
import com.cczn.pms.module.repair.controller.admin.monitorstock.vo.MonitorStockPageReqVO;
import com.cczn.pms.module.repair.controller.admin.monitorstock.vo.MonitorStockUpdateReqVO;
import com.cczn.pms.module.repair.convert.monitorstock.MonitorStockConvert;
import com.cczn.pms.module.repair.dal.dataobject.monitorstock.MonitorStockDO;
import com.cczn.pms.module.repair.dal.mysql.monitorstock.MonitorStockMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.Collection;
import java.util.List;
import javax.annotation.Resource;

import static com.cczn.pms.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.cczn.pms.module.system.enums.ErrorCodeConstants.MONITOR_STOCK_NOT_EXISTS;

/**
 * 仓库配件监控规则 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
public class MonitorStockServiceImpl implements MonitorStockService {

    @Resource
    private MonitorStockMapper monitorStockMapper;

    @Override
    public Long createMonitorStock(MonitorStockCreateReqVO createReqVO) {
        // 插入
        MonitorStockDO monitorStock = MonitorStockConvert.INSTANCE.convert(createReqVO);
        monitorStockMapper.insert(monitorStock);
        // 返回
        return monitorStock.getId();
    }

    @Override
    public void updateMonitorStock(MonitorStockUpdateReqVO updateReqVO) {
        // 校验存在
        validateMonitorStockExists(updateReqVO.getId());
        // 更新
        MonitorStockDO updateObj = MonitorStockConvert.INSTANCE.convert(updateReqVO);
        monitorStockMapper.updateById(updateObj);
    }

    @Override
    public void deleteMonitorStock(Long id) {
        // 校验存在
        validateMonitorStockExists(id);
        // 删除
        monitorStockMapper.deleteById(id);
    }

    private void validateMonitorStockExists(Long id) {
        if (monitorStockMapper.selectById(id) == null) {
            throw exception(MONITOR_STOCK_NOT_EXISTS);
        }
    }

    @Override
    public MonitorStockDO getMonitorStock(Long id) {
        return monitorStockMapper.selectById(id);
    }

    @Override
    public List<MonitorStockDO> getMonitorStockList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return ListUtil.empty();
        }
        return monitorStockMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<MonitorStockDO> getMonitorStockPage(MonitorStockPageReqVO pageReqVO) {
        return monitorStockMapper.selectPage(pageReqVO);
    }

    @Override
    public List<MonitorStockDO> getMonitorStockList(MonitorStockExportReqVO exportReqVO) {
        return monitorStockMapper.selectList(exportReqVO);
    }

}
