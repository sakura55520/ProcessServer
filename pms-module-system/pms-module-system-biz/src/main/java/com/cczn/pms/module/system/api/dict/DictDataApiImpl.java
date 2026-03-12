package com.cczn.pms.module.system.api.dict;

import com.cczn.pms.module.system.api.dict.dto.DictDataRespDTO;
import com.cczn.pms.module.system.convert.dict.DictDataConvert;
import com.cczn.pms.module.system.dal.dataobject.dict.DictDataDO;
import com.cczn.pms.module.system.service.dict.DictDataService;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import javax.annotation.Resource;

/**
 * 字典数据 API 实现类
 * <p>
 * PMS
 */
@Service
public class DictDataApiImpl implements DictDataApi {

    @Resource
    private DictDataService dictDataService;

    @Override
    public void validateDictDataList(String dictType, Collection<String> values) {
        dictDataService.validateDictDataList(dictType, values);
    }

    @Override
    public DictDataRespDTO getDictData(String dictType, String value) {
        DictDataDO dictData = dictDataService.getDictData(dictType, value);
        return DictDataConvert.INSTANCE.convert02(dictData);
    }

    @Override
    public DictDataRespDTO parseDictData(String dictType, String label) {
        DictDataDO dictData = dictDataService.parseDictData(dictType, label);
        return DictDataConvert.INSTANCE.convert02(dictData);
    }

    @Override
    public List<DictDataRespDTO> getEnabledDictDataListByType(String dictType) {
        return dictDataService.getEnabledDictDataListByType(dictType).stream().sorted(Comparator.comparing(DictDataDO::getSort)).map(DictDataConvert.INSTANCE::convert02).collect(Collectors.toList());
    }
}
