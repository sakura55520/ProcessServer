package com.cczn.pms.module.bpm.parser;

import com.cczn.pms.module.bpm.dal.dataobject.bpmdeviceutil.ExportFormWidget;
import com.cczn.pms.module.bpm.enums.DataTypeEnum;

import java.util.Objects;

public class GridSubFormLabelParser implements FormParser {


    @Override
    public Boolean formType(ExportFormWidget widget) {
        return "grid-sub-form".equals(widget.getType());
    }

    @Override
    public Object parse(Object data, ExportFormWidget widget) {
        if (Objects.isNull(data)){
            return "";
        }
        return data;
    }

    @Override
    public DataTypeEnum type() {
        return DataTypeEnum.Json;
    }
}
