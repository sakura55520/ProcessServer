package com.cczn.pms.module.bpm.parser;

import com.cczn.pms.module.bpm.dal.dataobject.bpmdeviceutil.ExportFormWidget;
import com.cczn.pms.module.bpm.enums.DataTypeEnum;

import java.util.Objects;

public class DefaultParser implements FormParser {


    @Override
    public Boolean formType(ExportFormWidget widget) {
        return true;
    }

    @Override
    public Object parse(Object data, ExportFormWidget widget) {
        if (Objects.isNull(data)){
            return "";
        }
        return String.valueOf(data);
    }

    @Override
    public DataTypeEnum type() {
        return DataTypeEnum.String;
    }
}
