package com.cczn.pms.module.nc.dal.mysql.ncrepair;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.module.nc.dal.dataobject.nc.ViewIcSapplyDO;
import com.cczn.pms.module.nc.dal.dataobject.nc.ViewRepairDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Set;


@DS("nc")
@Mapper
public interface ViewRepairMapper extends BaseMapperX<ViewRepairDO> {

    @Select({
            "<script>",
            "select",
            "materialcode,nonhandnum",
            "from ${ncPrefix}.view_onhandnum_003",
            "where materialcode in",
            "<foreach collection='repairNumberList' item='repairNumber' open='(' separator=',' close=')'>",
            "#{repairNumber}",
            "</foreach>",
            "and stocode in",
            "<foreach collection='warehouseKeys' item='warehouseId' open='(' separator=',' close=')'>",
            "#{warehouseId}",
            "</foreach>",
            "and prodline in",
            "<foreach collection='prodLineKeys' item='prodLine' open='(' separator=',' close=')'>",
            "#{prodLine}",
            "</foreach>",
            "</script>"
    })
    List<ViewRepairDO> getRepair(@Param("ncPrefix") String ncPrefix, @Param("warehouseKeys") Set<String> warehouseKeys, @Param("repairNumberList") List<String> repairNumberList,@Param("prodLineKeys") Set<String> prodLineKeys);

    @Select({
            "<script>",
            "select",
            "nonhandnum",
            "from ${ncPrefix}.view_onhandnum_003",
            "where materialcode  = #{repairNumber}",
            "and stocode in",
            "<foreach collection='wareHouseKeys' item='warehouseId' open='(' separator=',' close=')'>",
            "#{warehouseId}",
            "</foreach>",
            "</script>"
    })
    List<ViewRepairDO> getTotal(@Param("ncPrefix")String ncPrefix,@Param("repairNumber")String repairNumber,@Param("wareHouseKeys") Set<String> wareHouseKeys);


    @Select({
            "<script>",
            "select",
            "materialcode,materialname,znum,graphid",
            "from ${ncPrefix}.view_ic_sapply_mes",
            "where vbillcode = #{outId}",
            "</script>"
    })
    List<ViewIcSapplyDO> getInfoByOutId(@Param("ncPrefix") String ncPrefix,@Param("outId") String outId);
}