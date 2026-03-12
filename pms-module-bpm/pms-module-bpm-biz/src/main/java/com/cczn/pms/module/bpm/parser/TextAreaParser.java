package com.cczn.pms.module.bpm.parser;

import com.cczn.pms.module.bpm.dal.dataobject.bpmdeviceutil.ExportFormWidget;
import com.cczn.pms.module.bpm.enums.DataTypeEnum;
import lombok.Data;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@Data
public class TextAreaParser implements FormParser{
    @Override
    public Boolean formType(ExportFormWidget widget) {
        return "textarea".equals(widget.getType());
    }

    @Override
    public Object parse(Object data, ExportFormWidget widget) {
        if (data instanceof Map){
            Map<String, String> dataMap = (HashMap<String, String>) data;
            String textarea = dataMap.get("textarea");
            return Objects.isNull(textarea) ? "": textarea;
        }else {
            if (Objects.isNull(data)){
                return "";
            }
            return String.valueOf(data);
        }

    }

    @Override
    public DataTypeEnum type() {
        return DataTypeEnum.String;
    }
}
