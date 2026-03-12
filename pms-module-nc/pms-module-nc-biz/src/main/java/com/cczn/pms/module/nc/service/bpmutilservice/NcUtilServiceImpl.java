package com.cczn.pms.module.nc.service.bpmutilservice;

import com.cczn.pms.framework.datapermission.core.annotation.DataPermission;
import com.cczn.pms.module.system.dal.dataobject.dict.DictDataDO;
import com.cczn.pms.module.system.service.dict.DictDataService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * BPM 机器点检工作流 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
@Slf4j
public class NcUtilServiceImpl implements NcUtilService {

    @Resource
    private DictDataService dictDataService;

    @Override
    @DataPermission(enable = false)
    public Set<String> getWareHouseKeys() {
        List<DictDataDO> dictDataDOS =
                dictDataService.getEnabledDictDataListByType(
                        "nc_warehouse_keys");
        Set<String> jiedanKeys = new HashSet<>();
        if (dictDataDOS != null) {
            jiedanKeys = dictDataDOS.stream().map(DictDataDO::getValue).collect(Collectors.toSet());
        }
        return jiedanKeys;
    }

    @Override
    public Set<String> getProdLineKeys() {
        List<DictDataDO> dictDataDOS =
                dictDataService.getEnabledDictDataListByType(
                        "nc_prodline_keys");
        Set<String> jiedanKeys = new HashSet<>();
        if (dictDataDOS != null) {
            jiedanKeys = dictDataDOS.stream().map(DictDataDO::getValue).collect(Collectors.toSet());
        }
        return jiedanKeys;
    }
}
