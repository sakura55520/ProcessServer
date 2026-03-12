package com.cczn.pms.module.bpm.parser;

import com.cczn.pms.module.bpm.dal.dataobject.bpmdeviceutil.ExportFormOptionItem;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdeviceutil.ExportFormWidget;
import com.cczn.pms.module.bpm.enums.DataTypeEnum;

import java.util.List;
import java.util.Objects;

public class CheckboxParser implements FormParser {

    @Override
    public Boolean formType(ExportFormWidget widget) {
        return "checkbox".equals(widget.getType());
    }

    @Override
    public Object parse(Object data, ExportFormWidget widget) {
        List<ExportFormOptionItem> options = widget.getOptions().getOptionItems();
        for (ExportFormOptionItem optionItem : options) {
            if (Objects.equals(optionItem.value, data)) {
                return optionItem.label;
            }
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
