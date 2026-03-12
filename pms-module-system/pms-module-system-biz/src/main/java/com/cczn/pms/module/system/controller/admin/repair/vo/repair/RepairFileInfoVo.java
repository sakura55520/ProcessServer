package com.cczn.pms.module.system.controller.admin.repair.vo.repair;

import lombok.Data;

@Data
public class RepairFileInfoVo {

  //文件编号
  private Long id;

  //原文件名
  private String name;

  //文件 URL
  private String url;

  //文件MIME类型
  private String type;

  //文件大小
  private Integer size;

}
