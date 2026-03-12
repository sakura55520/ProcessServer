package com.cczn.pms.module.bpm.parser;


import com.cczn.pms.module.bpm.api.formdata.FormColumnConfig;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdeviceutil.ExportFormWidget;
import com.cczn.pms.module.bpm.enums.DataTypeEnum;
import lombok.Data;

@Data
public class DataRes {
    private Object data;
    private DataTypeEnum type;

    private ExportFormWidget widget;
    private FormColumnConfig columnConfig;
}
