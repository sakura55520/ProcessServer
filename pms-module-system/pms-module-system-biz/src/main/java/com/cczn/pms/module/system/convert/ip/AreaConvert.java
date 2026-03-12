package com.cczn.pms.module.system.convert.ip;

import com.cczn.pms.framework.ip.core.Area;
import com.cczn.pms.module.system.controller.admin.ip.vo.AreaNodeRespVO;
import com.cczn.pms.module.system.controller.app.ip.vo.AppAreaNodeRespVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface AreaConvert {

    AreaConvert INSTANCE = Mappers.getMapper(AreaConvert.class);

    List<AreaNodeRespVO> convertList(List<Area> list);

    List<AppAreaNodeRespVO> convertList3(List<Area> list);

}
