package com.cczn.pms.module.system.controller.admin.eqp.vo.eqpInfo;

import lombok.Data;

import java.util.List;

@Data
public class EqpSopVO {

    /**
     * 设备id
     */
    private List<Long> eqpIds;


    /**
     * 上传文档数据
     */
    private List<EqpFileInfoVo> documentDatas;


}
