package com.cczn.pms.framework.common.util.object;

import com.cczn.pms.framework.common.pojo.PageParam;

/**
 * {@link PageParam} 工具类
 *
 * PMS
 */
public class PageUtils {

    public static int getStart(PageParam pageParam) {
        return (pageParam.getPageNo() - 1) * pageParam.getPageSize();
    }

}
