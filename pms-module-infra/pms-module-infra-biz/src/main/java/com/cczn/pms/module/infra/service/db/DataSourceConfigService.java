package com.cczn.pms.module.infra.service.db;

import com.cczn.pms.module.infra.controller.admin.db.vo.DataSourceConfigCreateReqVO;
import com.cczn.pms.module.infra.controller.admin.db.vo.DataSourceConfigUpdateReqVO;
import com.cczn.pms.module.infra.dal.dataobject.db.DataSourceConfigDO;

import java.util.List;
import javax.validation.Valid;

/**
 * 数据源配置 Service 接口
 *
 * PMS
 */
public interface DataSourceConfigService {

    /**
     * 创建数据源配置
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createDataSourceConfig(@Valid DataSourceConfigCreateReqVO createReqVO);

    /**
     * 更新数据源配置
     *
     * @param updateReqVO 更新信息
     */
    void updateDataSourceConfig(@Valid DataSourceConfigUpdateReqVO updateReqVO);

    /**
     * 删除数据源配置
     *
     * @param id 编号
     */
    void deleteDataSourceConfig(Long id);

    /**
     * 获得数据源配置
     *
     * @param id 编号
     * @return 数据源配置
     */
    DataSourceConfigDO getDataSourceConfig(Long id);

    /**
     * 获得数据源配置列表
     *
     * @return 数据源配置列表
     */
    List<DataSourceConfigDO> getDataSourceConfigList();

}
