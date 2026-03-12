package com.cczn.pms.module.system.service.eqpuser;

import java.util.*;
import javax.validation.*;
import com.cczn.pms.module.system.controller.admin.eqpuser.vo.*;
import com.cczn.pms.module.system.dal.dataobject.eqpuser.EqpUserDO;
import com.cczn.pms.framework.common.pojo.PageResult;

/**
 * 设备联系人 Service 接口
 *
 * @author 管理员
 */
public interface EqpUserService {

    /**
     * 创建设备联系人
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createEqpUser(@Valid EqpUserVO createReqVO,Long eqpId);


    /**
     * 获得设备联系人
     *
     * @param id 编号
     * @return 设备联系人
     */
    EqpUserDO getEqpUser(Long id);

    /**
     * 获得设备联系人列表
     *
     * @param ids 编号
     * @return 设备联系人列表
     */
    List<EqpUserDO> getEqpUserList(Collection<Long> ids);



    /**
     * 获得设备联系人列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 设备联系人列表
     */
    List<EqpUserDO> getEqpUserList(EqpUserVO exportReqVO);

    void deleteUserByEqpId(Long eqpId);
}
