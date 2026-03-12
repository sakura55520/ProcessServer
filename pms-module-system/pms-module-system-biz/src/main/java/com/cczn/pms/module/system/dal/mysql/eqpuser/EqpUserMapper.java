package com.cczn.pms.module.system.dal.mysql.eqpuser;

import java.util.*;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.module.system.dal.dataobject.eqpuser.EqpUserDO;
import org.apache.ibatis.annotations.Mapper;
import com.cczn.pms.module.system.controller.admin.eqpuser.vo.*;

/**
 * 设备联系人 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface EqpUserMapper extends BaseMapperX<EqpUserDO> {



    default List<EqpUserDO> selectList(EqpUserVO reqVO) {
        return selectList(new LambdaQueryWrapperX<EqpUserDO>()
                .eqIfPresent(EqpUserDO::getEqpId, reqVO.getEqpId())
                .likeIfPresent(EqpUserDO::getName, reqVO.getName())
                .eqIfPresent(EqpUserDO::getTel, reqVO.getTel())
                .eqIfPresent(EqpUserDO::getRemark, reqVO.getRemark())
                .orderByDesc(EqpUserDO::getId));
    }

}
