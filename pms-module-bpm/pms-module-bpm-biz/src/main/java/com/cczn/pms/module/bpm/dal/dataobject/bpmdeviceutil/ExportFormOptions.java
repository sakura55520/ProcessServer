package com.cczn.pms.module.bpm.dal.dataobject.bpmdeviceutil;

import lombok.Data;

import java.util.List;

@Data
public class ExportFormOptions {
    public String name;
    public String label;


    public String columnWidth;
    public boolean hidden;
    public String textContent;
//    public List<Object> customClass;
    public String onCreated;
    public String onMounted;
    public String labelAlign;
    public Object defaultValue;
    public String placeholder;
    public String size;
    public Object labelWidth;
    public boolean labelHidden;
    public boolean disabled;
    public boolean clearable;
    public boolean filterable;
    public boolean allowCreate;
    public boolean remote;
    public boolean automaticDropdown;
    public boolean multiple;
    public int multipleLimit;
    public boolean dsEnabled;
    public String dsName;
    public String labelKey;
    public String valueKey;
    public List<ExportFormOptionItem> optionItems;
    public boolean required;
    public String requiredHint;
    public String validation;
    public String validationHint;
    public Object labelIconClass;
    public String labelIconPosition;
    public Object labelTooltip;
    public String onRemoteQuery;
    public String onChange;
    public String onFocus;
    public String onBlur;
    public String onValidate;
    public String dataSetName;
    public String title;
    public String type;
    public String description;
    public boolean closable;
    public String closeText;
    public boolean center;
    public boolean showIcon;
    public String effect;
    public String onClose;
    public String customRule;
    public String customRuleHint;
    public String uploadURL;
    public String uploadTip;
    public boolean withCredentials;
    public boolean multipleSelect;
    public boolean showFileList;
    public int limit;
    public int fileMaxSize;
    public List<String> fileTypes;
    public String onBeforeUpload;
    public String onUploadSuccess;
    public String onUploadError;
    public String onFileRemove;
    public String displayStyle;
    public boolean buttonStyle;
    public boolean border;
    public boolean checkStrictly;
    public String childrenKey;
}

