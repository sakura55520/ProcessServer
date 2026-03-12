package com.cczn.pms.module.system.dal.mysql.eqp;

import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.module.system.dal.dataobject.eqp.ReportEqpStatusDO;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ReportEqpStatusMapper extends BaseMapperX<ReportEqpStatusDO> {
    @Delete("delete from report_eqp_status where id = #{id}")
    void deleteById(Long id);

    default ReportEqpStatusDO selectByEqpId(Long eqpId){
        return selectOne(new LambdaQueryWrapperX<ReportEqpStatusDO>()
                .eq(ReportEqpStatusDO::getEqpId,eqpId).last("limit 1"));
    }

    default List<ReportEqpStatusDO> selectEqpIdAndStatus(){
        return selectList(new LambdaQueryWrapperX<ReportEqpStatusDO>().select(ReportEqpStatusDO::getEqpId,ReportEqpStatusDO::getStatus).isNotNull(ReportEqpStatusDO::getStatus));
    }
}
