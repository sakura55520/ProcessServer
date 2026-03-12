package com.cczn.pms.module.system.convert.repairlife;

import java.util.*;

import com.cczn.pms.framework.common.pojo.PageResult;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import com.cczn.pms.module.system.controller.admin.repairlife.vo.*;
import com.cczn.pms.module.system.dal.dataobject.repairlife.RepairLifeDO;

/**
 * 备件寿命 Convert
 *
 * @author 管理员
 */
@Mapper
public interface RepairLifeConvert {

    RepairLifeConvert INSTANCE = Mappers.getMapper(RepairLifeConvert.class);

    RepairLifeDO convert(RepairLifeCreateReqVO bean);

    RepairLifeDO convert(RepairLifeUpdateReqVO bean);

    RepairLifeRespVO convert(RepairLifeDO bean);

    List<RepairLifeRespVO> convertList(List<RepairLifeDO> list);

    PageResult<RepairLifeRespVO> convertPage(PageResult<RepairLifeDO> page);

    List<RepairLifeExcelVO> convertList02(List<RepairLifeDO> list);

}
