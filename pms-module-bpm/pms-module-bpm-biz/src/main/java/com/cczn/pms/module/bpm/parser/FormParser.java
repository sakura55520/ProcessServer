package com.cczn.pms.module.bpm.parser;

import com.cczn.pms.module.bpm.dal.dataobject.bpmdeviceutil.ExportFormWidget;
import com.cczn.pms.module.bpm.enums.DataTypeEnum;

public interface FormParser {
    Boolean formType(ExportFormWidget widget);

    Object parse(Object data, ExportFormWidget widget);

    public DataTypeEnum type();
}
