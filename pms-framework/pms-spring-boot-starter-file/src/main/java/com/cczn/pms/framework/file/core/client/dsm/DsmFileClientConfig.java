package com.cczn.pms.framework.file.core.client.dsm;

import clients.DsmFileStationClient;
import com.cczn.pms.framework.file.core.client.FileClientConfig;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import lombok.Data;
import org.hibernate.validator.constraints.URL;

@Data
public class DsmFileClientConfig implements FileClientConfig {

  private String host;

  private int port;

  private String username;

  private String password;

  private String destinationPath;

  /**
   * 存储 Bucket
   */
  @NotNull(message = "bucket 不能为空")
  private String bucket;

  private String destinationTempPath;

  private long lastLoginTime;

  //刷新间隔时间
  private int sidRefreshInterval;

  /**
   * 自定义域名
   */
  @NotEmpty(message = "domain 不能为空")
  @URL(message = "domain 必须是 URL 格式")
  private String domain;


}
