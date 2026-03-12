package com.cczn.pms.module.infra.convert.db;

import com.cczn.pms.module.infra.controller.admin.db.vo.DataSourceConfigCreateReqVO;
import com.cczn.pms.module.infra.controller.admin.db.vo.DataSourceConfigRespVO;
import com.cczn.pms.module.infra.controller.admin.db.vo.DataSourceConfigUpdateReqVO;
import com.cczn.pms.module.infra.dal.dataobject.db.DataSourceConfigDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 数据源配置 Convert
 *
 * PMS
 */
@Mapper
public interface DataSourceConfigConvert {

    DataSourceConfigConvert INSTANCE = Mappers.getMapper(DataSourceConfigConvert.class);

    DataSourceConfigDO convert(DataSourceConfigCreateReqVO bean);

    DataSourceConfigDO convert(DataSourceConfigUpdateReqVO bean);

    DataSourceConfigRespVO convert(DataSourceConfigDO bean);

    List<DataSourceConfigRespVO> convertList(List<DataSourceConfigDO> list);

}
