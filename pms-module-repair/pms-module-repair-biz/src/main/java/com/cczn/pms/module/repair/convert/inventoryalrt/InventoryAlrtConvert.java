package com.cczn.pms.module.repair.convert.inventoryalrt;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.repair.controller.admin.inventoryalrt.vo.InventoryAlrtCreateReqVO;
import com.cczn.pms.module.repair.controller.admin.inventoryalrt.vo.InventoryAlrtExcelVO;
import com.cczn.pms.module.repair.controller.admin.inventoryalrt.vo.InventoryAlrtRespVO;
import com.cczn.pms.module.repair.controller.admin.inventoryalrt.vo.InventoryAlrtUpdateReqVO;
import com.cczn.pms.module.repair.dal.dataobject.inventoryalrt.InventoryAlrtDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 备件库存预警 Convert
 *
 * @author 管理员
 */
@Mapper
public interface InventoryAlrtConvert {

    InventoryAlrtConvert INSTANCE = Mappers.getMapper(InventoryAlrtConvert.class);

    InventoryAlrtDO convert(InventoryAlrtCreateReqVO bean);

    InventoryAlrtDO convert(InventoryAlrtUpdateReqVO bean);

    InventoryAlrtRespVO convert(InventoryAlrtDO bean);

    List<InventoryAlrtRespVO> convertList(List<InventoryAlrtDO> list);

    PageResult<InventoryAlrtRespVO> convertPage(PageResult<InventoryAlrtDO> page);

    List<InventoryAlrtExcelVO> convertList02(List<InventoryAlrtDO> list);

}
