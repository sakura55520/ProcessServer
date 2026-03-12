package com.cczn.pms.module.bpm.api.external;

import lombok.Data;

@Data
public class ExternalApiConfig {
    /**
     * 通知api地址
     */
    private String apiUrl;

    /**
     * 请求方式
     */
    private String method;

}
