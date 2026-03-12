package com.cczn.pms.framework.common.util.uuid;

import java.util.UUID;

public class UniqueIdGeneratorUtils {
  public static String generate32BitUniqueId() {
    UUID uuid = UUID.randomUUID();
    String uniqueId = uuid.toString().replace("-", ""); // 去掉中间的横线
    return uniqueId;
  }

}
