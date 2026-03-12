package com.cczn.pms.module.bpm.parser;

import com.cczn.pms.module.bpm.api.formdata.FormColumnConfig;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdeviceutil.ExportFormWidget;

import java.util.*;

public class Parse {
    private static CheckboxParser checkboxParser = new CheckboxParser();

    private static RadioParser radioParser = new RadioParser();

    private static SelectParser selectParser = new SelectParser();

    private static SubFormLabelParser subFormLabelParser = new SubFormLabelParser();

    private static GridSubFormLabelParser gridSubFormLabelParser = new GridSubFormLabelParser();

    private static DefaultParser defaultParser = new DefaultParser();

    private static TextAreaParser textAreaParser = new TextAreaParser();

    public static StaticTextParser staticTextParser = new StaticTextParser();

    public static DataRes parse(Object data, FormColumnConfig config, ExportFormWidget widget) {
        DataRes res = new DataRes();
        FormParser formParser;
        if (checkboxParser.formType(widget)) {
            formParser = checkboxParser;
        } else if (radioParser.formType(widget)) {
            formParser = radioParser;
        } else if (selectParser.formType(widget)) {
            formParser = selectParser;
        } else if (subFormLabelParser.formType(widget)) {
            formParser = subFormLabelParser;
        } else if (gridSubFormLabelParser.formType(widget)) {
            formParser = gridSubFormLabelParser;
        }else if (textAreaParser.formType(widget)){
            formParser = textAreaParser;
        } else if (staticTextParser.formType(widget)){
            formParser = staticTextParser;
        } else {
            formParser = defaultParser;
        }
        res.setData(formParser.parse(data, widget));
        res.setType(formParser.type());
        res.setWidget(widget);
        res.setColumnConfig(config);
        return res;
    }

    public static Map<String, List<DataRes>> parseExport(List<FormColumnConfig> formColumnConfigs,
                                                   Map<String, Object> datas,
                                                   Map<String, ExportFormWidget> columnWidget) {
        Map<String, List<DataRes>> res = new LinkedHashMap<>();
        formColumnConfigs.forEach(formColumnConfig -> {
            if (formColumnConfig.getCanExport() != null && formColumnConfig.getCanExport()) {
                if (!columnWidget.containsKey(formColumnConfig.getUniqueName())) {
                    return;
                }
                DataRes data = parse(datas.get(formColumnConfig.getUniqueName()), formColumnConfig,
                        columnWidget.get(formColumnConfig.getUniqueName()));
                if (res.containsKey(formColumnConfig.getNewName())){
                    res.get(formColumnConfig.getNewName()).add(data);
                }else {
                    ArrayList<DataRes> dataRes = new ArrayList<>();
                    dataRes.add(data);
                    res.put(formColumnConfig.getNewName(),dataRes);
                }

            }
        });
        return res;
    }
}
