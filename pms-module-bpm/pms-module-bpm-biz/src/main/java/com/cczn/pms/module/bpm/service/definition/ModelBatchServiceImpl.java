package com.cczn.pms.module.bpm.service.definition;

import cn.hutool.core.util.StrUtil;
import com.cczn.pms.module.bpm.controller.admin.definition.vo.model.BpmModelBatchUpdateRespVO;
import com.cczn.pms.module.bpm.controller.admin.definition.vo.model.BpmModelUpdateReqVO;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

@Service
public class ModelBatchServiceImpl {

    @Resource
    private BpmModelServiceImpl bpmModelService;

    @Resource
    private TransactionTemplate transactionTemplate;


    public BpmModelBatchUpdateRespVO batchDeployModel(List<BpmModelUpdateReqVO> modelList){
        // 更新总数
        Integer total = modelList.size();
        // 失败数
        Integer fail = 0;
        // 成功数
        Integer success = 0;
        List<BpmModelBatchUpdateRespVO.Item> items = new ArrayList<>();
        for (BpmModelUpdateReqVO bpmModelUpdateReqVO : modelList) {
            BpmModelBatchUpdateRespVO.Item item = new BpmModelBatchUpdateRespVO.Item();
            item.setName(bpmModelUpdateReqVO.getName());
            item.setProcessInstanceId(bpmModelUpdateReqVO.getId());
            // 发布模型 是否成功
            String resultMessage = bpmModelService.deployModelForBatch(bpmModelUpdateReqVO.getId());
            // 不为空代表有报错message
            if (StrUtil.isNotBlank(resultMessage)){
                fail++;
                // 失败原因
                item.setFailReason(resultMessage);
                items.add(item);
            }else {
                success++;
            }
        }
        return new BpmModelBatchUpdateRespVO(total,fail,success,items);
    }


    public BpmModelBatchUpdateRespVO batchUpdateModel(List<BpmModelUpdateReqVO> modelList) {
        // 更新总数
        Integer total = modelList.size();
        // 失败数
        Integer fail = 0;
        // 成功数
        Integer success = 0;
        List<BpmModelBatchUpdateRespVO.Item> items = new ArrayList<>();
        for (BpmModelUpdateReqVO bpmModelUpdateReqVO : modelList) {
            BpmModelBatchUpdateRespVO.Item item = new BpmModelBatchUpdateRespVO.Item();
            item.setName(bpmModelUpdateReqVO.getName());
            item.setProcessInstanceId(bpmModelUpdateReqVO.getId());
            // 更新模型
            String resultMessage = bpmModelService.updateModelForBatch(bpmModelUpdateReqVO);
            // 不为空代表有报错message
            if (StrUtil.isNotBlank(resultMessage)){
                fail++;
                // 失败原因
                item.setFailReason(resultMessage);
                items.add(item);
            }else {
                success++;
            }
        }
        return new BpmModelBatchUpdateRespVO(total,fail,success,items);
    }
}
