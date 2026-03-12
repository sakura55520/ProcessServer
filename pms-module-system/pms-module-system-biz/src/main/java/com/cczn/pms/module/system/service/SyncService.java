package com.cczn.pms.module.system.service;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSON;
import cn.hutool.json.JSONUtil;
import com.cczn.pms.framework.common.enums.CommonStatusEnum;
import com.cczn.pms.module.bpm.api.external.ExternalApiConfig;
import com.cczn.pms.module.system.controller.admin.dict.vo.data.DictDataExportReqVO;
import com.cczn.pms.module.system.dal.dataobject.dict.DictDataDO;
import com.cczn.pms.module.system.dal.dataobject.eqp.EqpDO;
import com.cczn.pms.module.system.dal.dataobject.status.EqpStatusDefinitionDO;
import com.cczn.pms.module.system.dal.dataobject.status.EqpStatusModelDO;
import com.cczn.pms.module.system.dal.mysql.eqp.EqpMapper;
import com.cczn.pms.module.system.dal.mysql.status.EqpStatusDefinitionMapper;
import com.cczn.pms.module.system.dal.mysql.status.EqpStatusModelMapper;
import com.cczn.pms.module.system.service.dict.DictDataService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * 异步方法编写在这
 * 返回值必须是void或者Future 否则注解会失效
 * 使用public 否则可能失效
 * static方法 会失效
 * final方法 可能失效
 */
@Service
@Slf4j
public class SyncService {

    @Resource
    private DictDataService dictDataService;

    @Resource
    private EqpMapper eqpMapper;

    @Resource
    private EqpStatusModelMapper eqpStatusModelMapper;

    @Resource
    private EqpStatusDefinitionMapper eqpStatusDefinitionMapper;

    /**
     * 异步执行
     * @param eqpId
     * @param logic
     */
    @Async
    public void noticeMesApi(Long eqpId, String logic) {
        log.info("---------通知外部系统设备状态变更----------");
        // 获取通知外部api数据
        List<DictDataDO> list = dictDataService.getDictDataList(new DictDataExportReqVO().setDictType("notice_external_api"));
        if (CollUtil.isEmpty(list)){
            log.info("未配置通知外部系统api");
            return;
        }
        EqpDO eqpDO = eqpMapper.selectById(eqpId);
        if (Objects.isNull(eqpDO)){
            log.info("未找到设备id为：【{}】的设备",eqpId);
            return;
        }
        for (DictDataDO data : list) {
            try {
                if (CommonStatusEnum.isDisable(data.getStatus())){
                    log.info("系统【{}】，未开启发送，跳过", data.getLabel());
                    continue;
                }
                String res = null;
                JSON parse = JSONUtil.parse(data.getValue());
                ExternalApiConfig config = parse.toBean(new cn.hutool.core.lang.TypeReference<ExternalApiConfig>() {
                });
                // 参数为空 下一个
                if (StrUtil.isBlank(config.getApiUrl()) || StrUtil.isBlank(config.getMethod())){
                    log.info("系统：【{}】通知参数缺失，跳过",data.getLabel());
                    continue;
                }
                // 状态模型
                EqpStatusModelDO model = eqpStatusModelMapper.selectByEqpId(eqpId);
                if (Objects.isNull(model)){
                    log.info("未找到对应设备状态模板");
                    continue;
                }
                // 状态定义
                EqpStatusDefinitionDO definitionDO = eqpStatusDefinitionMapper.selectByModelIdAndLogic(model.getId(), logic);
                if (Objects.isNull(definitionDO)){
                    log.info("未找到对应状态定义");
                    continue;
                }
                Map<String, Object> paramMap = new HashMap<>();
                paramMap.put("equipmentCode", eqpDO.getEqpNumber());
                paramMap.put("logic", logic);
                paramMap.put("statusName", definitionDO.getStatusName());
                // 连接超时2000ms直接抛异常结束
                if ("GET".equalsIgnoreCase(config.getMethod())){
                    res = HttpUtil.get(config.getApiUrl(), paramMap,2000);
                    log.info(res);
                }else if ("POST".equalsIgnoreCase(config.getMethod())){
                    HttpResponse execute = HttpUtil.createPost(config.getApiUrl())
                            .header("Content-Type","application/json")
                            .body(JSONUtil.toJsonStr(paramMap))
                            .setConnectionTimeout(2000)
                            .setReadTimeout(2000)
                            .execute();
                    if (execute.isOk()){
                        res = execute.body();
                    }
                }
                log.info("调用系统：【{}】,返回结果：{}",data.getLabel(),res);
            }catch (Exception ignored){
                log.info(ignored.getMessage());
            }
        }
    }
}
