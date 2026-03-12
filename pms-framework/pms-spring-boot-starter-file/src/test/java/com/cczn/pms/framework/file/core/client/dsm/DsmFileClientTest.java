package com.cczn.pms.framework.file.core.client.dsm;

import cn.hutool.core.io.resource.ResourceUtil;
import cn.hutool.core.util.IdUtil;
import com.cczn.pms.framework.file.core.client.db.DBFileClientConfig;
import com.cczn.pms.framework.file.core.client.ftp.FtpFileClient;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

public class DsmFileClientTest {

  @Test
  @Disabled
  public void test() throws Exception{
    DsmFileClientConfig config = new DsmFileClientConfig();

    config.setDomain("http://192.172.15.180");
    config.setHost("http://192.172.15.180");
    config.setPort(5000);
    config.setUsername("chaocai");
    config.setPassword("Mes2024.");
    config.setDestinationPath("/mes");
    config.setBucket("pms");
    config.setDestinationTempPath("/tmp");
    config.setSidRefreshInterval(3600);

    DsmFileClient client = new DsmFileClient(21L, config);

    client.init();
    // 上传文件
    String path = IdUtil.fastSimpleUUID() + ".jpg";
    byte[] content = ResourceUtil.readBytes("file/erweima.jpg");
    String fullPath = client.upload(content, path, "image/jpeg");
    System.out.println("访问地址：" + fullPath);

    if (false) {
      byte[] bytes = client.getContent(path);
      System.out.println("文件内容：" + bytes);
    }

    if (false) {
      client.delete(path);
    }

  }


  @Test
  @Disabled
  public void downloadTest() throws Exception{
    DsmFileClientConfig config = new DsmFileClientConfig();

    config.setDomain("http://192.172.15.180");
    config.setHost("http://192.172.15.180");
    config.setPort(5000);
    config.setUsername("chaocai");
    config.setPassword("Mes2024.");
    config.setDestinationPath("/mes");
    config.setBucket("pms");
    config.setDestinationTempPath("/tmp");
    config.setSidRefreshInterval(3600);

    DsmFileClient client = new DsmFileClient(21L, config);

    client.init();

    byte[] content = client.getContent("0732472afe7743d9b06a6d5f6593abe1.jpg");
    System.out.println("文件内容：" + content);
  }

}
