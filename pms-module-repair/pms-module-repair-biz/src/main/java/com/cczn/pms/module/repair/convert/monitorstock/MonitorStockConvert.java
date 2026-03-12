package com.cczn.pms.module.repair.convert.monitorstock;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.repair.controller.admin.monitorstock.vo.MonitorStockCreateReqVO;
import com.cczn.pms.module.repair.controller.admin.monitorstock.vo.MonitorStockExcelVO;
import com.cczn.pms.module.repair.controller.admin.monitorstock.vo.MonitorStockRespVO;
import com.cczn.pms.module.repair.controller.admin.monitorstock.vo.MonitorStockUpdateReqVO;
import com.cczn.pms.module.repair.dal.dataobject.monitorstock.MonitorStockDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 仓库配件监控规则 Convert
 *
 * @author 管理员
 */
@Mapper
public interface MonitorStockConvert {

    MonitorStockConvert INSTANCE = Mappers.getMapper(MonitorStockConvert.class);

    MonitorStockDO convert(MonitorStockCreateReqVO bean);

    MonitorStockDO convert(MonitorStockUpdateReqVO bean);

    MonitorStockRespVO convert(MonitorStockDO bean);

    List<MonitorStockRespVO> convertList(List<MonitorStockDO> list);

    PageResult<MonitorStockRespVO> convertPage(PageResult<MonitorStockDO> page);

    List<MonitorStockExcelVO> convertList02(List<MonitorStockDO> list);

}
