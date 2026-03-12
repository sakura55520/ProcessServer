package com.cczn.pms.module.bpm.job;

import com.cczn.pms.framework.quartz.core.handler.JobHandler;
import com.cczn.pms.framework.tenant.core.job.TenantJob;
import com.cczn.pms.module.bpm.api.formdata.FormColumnConfig;
import com.cczn.pms.module.bpm.controller.admin.bpmdevicerepair.vo.BpmDeviceRepairExportReqVO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicerepair.BpmDeviceRepairDO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdeviceutil.ExportFormWidget;
import com.cczn.pms.module.bpm.dal.dataobject.definition.BpmProcessDefinitionExtDO;
import com.cczn.pms.module.bpm.dal.dataobject.task.BpmProcessInstanceExtDO;
import com.cczn.pms.module.bpm.dal.mysql.bpmdevicerepair.BpmDeviceRepairMapper;
import com.cczn.pms.module.bpm.dal.mysql.devicerepairformextra.DeviceRepairFormExtraMapper;
import com.cczn.pms.module.bpm.dal.mysql.task.BpmProcessInstanceExtMapper;
import com.cczn.pms.module.bpm.parser.DataRes;
import com.cczn.pms.module.bpm.parser.Parse;
import com.cczn.pms.module.bpm.service.bpmdevicerepair.BpmDeviceRepairService;
import com.cczn.pms.module.bpm.service.bpmdevicerepair.BpmDeviceRepairServiceImpl;
import com.cczn.pms.module.bpm.service.bpmutilservice.BpmUtilService;
import com.cczn.pms.module.bpm.service.definition.BpmProcessDefinitionService;
import com.cczn.pms.module.bpm.service.task.BpmProcessInstanceService;
import com.cczn.pms.module.system.api.dict.DictDataApi;
import jodd.util.StringUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;
import javax.annotation.Resource;

import static com.cczn.pms.module.bpm.service.bpmutilservice.BpmUtilServiceImpl.parseData;
import static com.cczn.pms.module.bpm.service.bpmutilservice.BpmUtilServiceImpl.parseFormData;

/**
 * @author qiukeren
 */
@Component
@Slf4j
public class BpmFormFormatJob implements JobHandler {
    private static final String version = "1";

    @Resource
    private DeviceRepairFormExtraMapper deviceRepairFormExtraMapper;

    @Resource
    private BpmDeviceRepairService deviceRepairService;

    @Resource
    private BpmDeviceRepairMapper deviceRepairMapper;

    @Resource
    private BpmUtilService bpmUtilService;

    @Resource
    private DictDataApi dictDataApi;

    @Resource
    private BpmProcessInstanceExtMapper bpmProcessInstanceExtMapper;

    @Resource
    private BpmProcessDefinitionService bpmProcessDefinitionService;

    @Resource
    private BpmProcessInstanceService processInstanceService;

    @Override
    @TenantJob
    public String execute(Long jobId, String param) {


        List<BpmDeviceRepairDO> dos = deviceRepairMapper.selectList(new BpmDeviceRepairExportReqVO());

        List<FormColumnConfig> configs =
                bpmUtilService.getAllAlias(BpmDeviceRepairServiceImpl.PROCESS_KEY);
        Map<String, String> columnTypes = new HashMap<>();

        Set<String> processInstanceIds =
                dos.stream().map(BpmDeviceRepairDO::getProcessInstanceId).collect(Collectors.toSet());

        List<BpmProcessInstanceExtDO> bpmProcessInstanceExtDOS =
                bpmProcessInstanceExtMapper.selectByProcessInstanceIds(processInstanceIds);

        Set<String> processDefinitionIds =
                bpmProcessInstanceExtDOS.stream().map(BpmProcessInstanceExtDO::getProcessDefinitionId).collect(Collectors.toSet());

        List<BpmProcessDefinitionExtDO> extDOS =
                bpmProcessDefinitionService.getDefinitionByDefinitionIds(processDefinitionIds);

        dos.forEach(vo -> {
            bpmProcessInstanceExtDOS.forEach(bpmProcessInstanceExtDO -> {
                if (StringUtil.equals(bpmProcessInstanceExtDO.getProcessInstanceId(), vo.getProcessInstanceId())) {
                    extDOS.forEach(extDO -> {
                        if (StringUtil.equals(extDO.getProcessDefinitionId(),
                                bpmProcessInstanceExtDO.getProcessDefinitionId())) {
                            Map<String, ExportFormWidget> columnWidget = new HashMap<>();
                            Map<String, Object> variables =
                                    bpmProcessInstanceExtDO.getFormVariables();

                            parseFormData(
                                    extDO.getFormConf(), columnTypes, columnWidget);
                        } else {
                        }
                    });
                }
            });
        });

        return "";
    }

    public static String get(String file) throws IOException {
        final File config = new File(file);

        String v = readBigStringIn(config);
        return v;
    }

    public static String readBigStringIn(File f) throws IOException {
        BufferedReader bf = null;
        FileReader r = new FileReader(f.getCanonicalFile());
        bf = new BufferedReader(r);
        StringBuilder everything = new StringBuilder();
        String line;
        while ((line = bf.readLine()) != null) {
            everything.append(line);
        }
        r.close();
        return everything.toString();
    }


    public static void main(String[] args) throws IOException {
        String meta = get("meta.json");
        String data = get("data.json");
        Map<String, Object> dj = parseData(data);
        Map<String, String> columnTypes = new HashMap<>();
        Map<String, ExportFormWidget> columnWidget = new HashMap<>();
        parseFormData(meta, columnTypes, columnWidget);
        System.out.println(columnTypes);
        System.out.println(columnWidget);
        List<FormColumnConfig> configs = new ArrayList<>();
        {
            FormColumnConfig c = new FormColumnConfig();
            c.setCanExport(true);
            c.setLedgerPage(true);
            c.setUniqueName("备件清单2");
            c.setNewName("新名字");
            configs.add(c);
        }
        {
            FormColumnConfig c = new FormColumnConfig();
            c.setCanExport(true);
            c.setLedgerPage(true);
            c.setUniqueName("备件清单");
            c.setNewName("新名字");
            configs.add(c);
        }
        Map<String, List<DataRes>> o = Parse.parseExport(configs, dj, columnWidget);
        System.out.println(o);
    }
}