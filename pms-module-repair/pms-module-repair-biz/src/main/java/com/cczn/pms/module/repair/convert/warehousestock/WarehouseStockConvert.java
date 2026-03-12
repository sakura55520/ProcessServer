package com.cczn.pms.module.repair.convert.warehousestock;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.repair.controller.admin.inventoryalrt.vo.RepairStockVO;
import com.cczn.pms.module.repair.controller.admin.warehousestock.vo.WarehouseStockCreateReqVO;
import com.cczn.pms.module.repair.controller.admin.warehousestock.vo.WarehouseStockExcelVO;
import com.cczn.pms.module.repair.controller.admin.warehousestock.vo.WarehouseStockRespVO;
import com.cczn.pms.module.repair.controller.admin.warehousestock.vo.WarehouseStockUpdateReqVO;
import com.cczn.pms.module.repair.dal.dataobject.warehousestock.WarehouseStockDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 配件所在仓库的库存量 Convert
 *
 * @author 管理员
 */
@Mapper
public interface WarehouseStockConvert {

    WarehouseStockConvert INSTANCE = Mappers.getMapper(WarehouseStockConvert.class);

    WarehouseStockDO convert(WarehouseStockCreateReqVO bean);

    WarehouseStockDO convert(WarehouseStockUpdateReqVO bean);

    WarehouseStockRespVO convert(WarehouseStockDO bean);

    WarehouseStockUpdateReqVO convertUpdate(WarehouseStockDO bean);

    List<WarehouseStockRespVO> convertList(List<WarehouseStockDO> list);

    List<RepairStockVO> convertList1(List<WarehouseStockDO> list);

    PageResult<WarehouseStockRespVO> convertPage(PageResult<WarehouseStockDO> page);

    List<WarehouseStockExcelVO> convertList02(List<WarehouseStockDO> list);

}
