package com.cczn.pms.module.bpm.dal.dataobject.bpmdeviceutil;

import lombok.Data;

import java.util.List;

@Data
public class ExportFormWidget {

    private String type;
//    private Long key;
    private String id;

    public List<ExportFormTab> tabs;
    public ExportFormOptions options;

    public List<ExportFormRow> rows;
    public List<ExportFormCol> cols;
    public List<ExportFormWidget> widgetList;
}
