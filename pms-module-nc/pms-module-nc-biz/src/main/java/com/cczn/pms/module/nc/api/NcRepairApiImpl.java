package com.cczn.pms.module.nc.api;

import com.cczn.pms.module.nc.api.ncrepair.NcRepairApi;
import com.cczn.pms.module.nc.dal.dataobject.nc.ViewIcSapplyDO;
import com.cczn.pms.module.nc.dal.dataobject.nc.ViewRepairDO;
import com.cczn.pms.module.nc.dal.mysql.ncrepair.ViewRepairMapper;
import com.cczn.pms.module.nc.dal.mysql.warehousestock.NcWarehouseStockMapper;
import com.cczn.pms.module.nc.service.bpmutilservice.NcUtilService;
import com.cczn.pms.module.nc.vo.IcSapplyVO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;

@Service
public class NcRepairApiImpl implements NcRepairApi {
    @Resource
    ViewRepairMapper viewRepairMapper;

    @Value("${nc.view.prefix}")
    private String ncViewPrefix;

    @Lazy
    @Resource
    NcUtilService bpmUtilService;

    @Resource
    private NcWarehouseStockMapper ncWarehouseStockMapper;

    @Override
    public List<IcSapplyVO> getOutRepair(String outId) {
        List<IcSapplyVO> icSapplyVOS = new ArrayList<>();
        try {
            List<ViewIcSapplyDO> ncResult = viewRepairMapper.getInfoByOutId(ncViewPrefix, outId);
            for (ViewIcSapplyDO viewIcSapplyDO : ncResult) {
                IcSapplyVO icSapplyVO = new IcSapplyVO();
                icSapplyVO.setRepairName(viewIcSapplyDO.getMaterialname());
                icSapplyVO.setRepairNumber(viewIcSapplyDO.getMaterialcode());
                icSapplyVO.setNum(viewIcSapplyDO.getZnum());
                icSapplyVO.setGraphId(viewIcSapplyDO.getGraphid());
                icSapplyVOS.add(icSapplyVO);
            }
        }catch (Exception ignored){
        }
        return icSapplyVOS;
    }

    @Override
    public Double getRepairTotal(String repairNumber) {
        double stock = 0d;
        try {
            // 获取需要去nc同步的仓库
            Set<String> wareHouseKeys = bpmUtilService.getWareHouseKeys();
            if (wareHouseKeys.isEmpty()) {
                return stock;
            }
            List<ViewRepairDO> total = viewRepairMapper.getTotal(ncViewPrefix,repairNumber,wareHouseKeys);
            for (ViewRepairDO viewRepairDO : total) {
                Double nonhandnum = viewRepairDO.getNonhandnum();
                if (Objects.nonNull(nonhandnum)){
                    stock += nonhandnum;
                }
            }
        }catch (Exception ignore){
        }
        return stock;
    }
}
