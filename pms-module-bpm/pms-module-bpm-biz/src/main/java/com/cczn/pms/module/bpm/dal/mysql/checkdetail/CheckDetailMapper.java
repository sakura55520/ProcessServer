package com.cczn.pms.module.bpm.dal.mysql.checkdetail;

import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.module.bpm.dal.dataobject.checkdetail.CheckDetailDO;
import org.apache.ibatis.annotations.Mapper;


/**
 * 报表——点检明细 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface CheckDetailMapper extends BaseMapperX<CheckDetailDO> {


    default CheckDetailDO selectByDisplayNameAndEqpIdAndMonth(String displayName, Long eqpId, String month){
        return selectOne(new LambdaQueryWrapperX<CheckDetailDO>()
                .eq(CheckDetailDO::getCheckItem,displayName)
                .eq(CheckDetailDO::getEqpId,eqpId)
                .eq(CheckDetailDO::getMonth,month));
    }
}
