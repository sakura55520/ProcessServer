package com.cczn.pms.module.bpm.parser;

import com.cczn.pms.module.bpm.dal.dataobject.bpmdeviceutil.ExportFormOptions;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdeviceutil.ExportFormWidget;
import com.cczn.pms.module.bpm.enums.DataTypeEnum;

import java.util.Objects;

public class StaticTextParser implements FormParser{
    @Override
    public Boolean formType(ExportFormWidget widget) {
        return "static-text".equals(widget.getType());
    }

    @Override
    public Object parse(Object data, ExportFormWidget widget) {
        ExportFormOptions options = widget.getOptions();
        if (Objects.nonNull(options)){
            return options.getTextContent();
        }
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
