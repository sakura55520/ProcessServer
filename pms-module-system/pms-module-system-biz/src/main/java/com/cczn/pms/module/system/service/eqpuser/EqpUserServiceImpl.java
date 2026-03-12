package com.cczn.pms.module.system.service.eqpuser;

import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import java.util.*;
import com.cczn.pms.module.system.controller.admin.eqpuser.vo.*;
import com.cczn.pms.module.system.dal.dataobject.eqpuser.EqpUserDO;
import com.cczn.pms.framework.common.pojo.PageResult;

import com.cczn.pms.module.system.convert.eqpuser.EqpUserConvert;
import com.cczn.pms.module.system.dal.mysql.eqpuser.EqpUserMapper;

import static com.cczn.pms.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.cczn.pms.module.system.enums.ErrorCodeConstants.*;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;

/**
 * 设备联系人 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
public class EqpUserServiceImpl implements EqpUserService {

    @Resource
    private EqpUserMapper eqpUserMapper;

    @Override
    public Long createEqpUser(EqpUserVO createReqVO,Long eqpId) {
        // 插入
        EqpUserDO eqpUser = EqpUserConvert.INSTANCE.convert(createReqVO);
        eqpUser.setEqpId(eqpId);
        eqpUserMapper.insert(eqpUser);
        // 返回
        return eqpUser.getId();
    }



    @Override
    public EqpUserDO getEqpUser(Long id) {
        return eqpUserMapper.selectById(id);
    }

    @Override
    public List<EqpUserDO> getEqpUserList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return ListUtil.empty();
        }
        return eqpUserMapper.selectBatchIds(ids);
    }



    @Override
    public List<EqpUserDO> getEqpUserList(EqpUserVO exportReqVO) {
        return eqpUserMapper.selectList(exportReqVO);
    }

    @Override
    public void deleteUserByEqpId(Long eqpId) {
        eqpUserMapper.delete(new LambdaQueryWrapperX<EqpUserDO>().eq(EqpUserDO::getEqpId,eqpId));
    }

}
