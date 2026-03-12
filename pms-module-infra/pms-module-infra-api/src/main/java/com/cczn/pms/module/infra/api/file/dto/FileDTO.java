package com.cczn.pms.module.infra.api.file.dto;

import java.time.LocalDateTime;
import lombok.Data;

@Data
public class FileDTO {

  //文件编号
  private Long id;

  //配置编号
  private Long configId;

  //文件路径
  private String path;

  //原文件名
  private String name;

  //文件 URL
  private String url;

  //文件MIME类型
  private String type;

  //文件大小
  private Integer size;

  //创建时间
  private LocalDateTime createTime;

  //sop文档类型
  private String sopType;

}
