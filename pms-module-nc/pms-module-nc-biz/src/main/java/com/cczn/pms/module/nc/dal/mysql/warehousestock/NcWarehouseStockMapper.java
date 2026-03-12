package com.cczn.pms.module.nc.dal.mysql.warehousestock;

import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.module.nc.dal.dataobject.warehousestock.NcWarehouseStockDO;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;

/**
 * 配件所在仓库的库存量 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface NcWarehouseStockMapper extends BaseMapperX<NcWarehouseStockDO> {
    /**
     * 删除nc备件对应库存信息
     */
    @Delete("delete from repair_warehouse_stock where delete_flag = 1")
    void deleteNcStock();
}
