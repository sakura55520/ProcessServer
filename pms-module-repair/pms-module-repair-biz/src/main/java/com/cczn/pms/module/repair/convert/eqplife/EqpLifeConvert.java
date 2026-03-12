package com.cczn.pms.module.repair.convert.eqplife;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.repair.controller.admin.eqplife.vo.EqpLifeCreateReqVO;
import com.cczn.pms.module.repair.controller.admin.eqplife.vo.EqpLifeExcelVO;
import com.cczn.pms.module.repair.controller.admin.eqplife.vo.EqpLifeRespVO;
import com.cczn.pms.module.repair.controller.admin.eqplife.vo.EqpLifeUpdateReqVO;
import com.cczn.pms.module.repair.dal.dataobject.eqplife.EqpLifeDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 设备寿命管理 Convert
 *
 * @author 管理员
 */
@Mapper
public interface EqpLifeConvert {

    EqpLifeConvert INSTANCE = Mappers.getMapper(EqpLifeConvert.class);

    EqpLifeDO convert(EqpLifeCreateReqVO bean);

    EqpLifeDO convert(EqpLifeUpdateReqVO bean);

    EqpLifeRespVO convert(EqpLifeDO bean);

    List<EqpLifeRespVO> convertList(List<EqpLifeDO> list);

    PageResult<EqpLifeRespVO> convertPage(PageResult<EqpLifeDO> page);

    List<EqpLifeExcelVO> convertList02(List<EqpLifeDO> list);

}
