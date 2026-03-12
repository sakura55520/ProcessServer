package com.cczn.pms.module.bpm.dal.dataobject.bpmdeviceutil;

import lombok.Data;

import java.util.List;

@Data
public class ExportFormRow {
    public List<ExportFormCol> cols;
}
