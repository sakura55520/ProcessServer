package com.cczn.pms.module.system.dal.mysql.repairlife;

import java.util.*;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.module.system.dal.dataobject.repairlife.RepairLifeDO;
import org.apache.ibatis.annotations.Mapper;
import com.cczn.pms.module.system.controller.admin.repairlife.vo.*;

/**
 * 备件寿命 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface RepairLifeMapper extends BaseMapperX<RepairLifeDO> {

    default PageResult<RepairLifeDO> selectPage(RepairLifePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<RepairLifeDO>()
                .eqIfPresent(RepairLifeDO::getEqpId, reqVO.getEqpId())
                .orderByAsc(RepairLifeDO::getLife)
                .orderByDesc(RepairLifeDO::getId));
    }

    default List<RepairLifeDO> selectList(RepairLifeExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<RepairLifeDO>()
                .eqIfPresent(RepairLifeDO::getRepairId, reqVO.getRepairId())
                .likeIfPresent(RepairLifeDO::getRepairName, reqVO.getRepairName())
                .eqIfPresent(RepairLifeDO::getRepairNumber, reqVO.getRepairNumber())
                .eqIfPresent(RepairLifeDO::getEqpId, reqVO.getEqpId())
                .likeIfPresent(RepairLifeDO::getEqpName, reqVO.getEqpName())
                .eqIfPresent(RepairLifeDO::getLife, reqVO.getLife())
                .betweenIfPresent(RepairLifeDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(RepairLifeDO::getId));
    }

    default RepairLifeDO selectOneByModuleAndKeyRepair(Long eqpId,String moduleName,String keyRepair,Long id){
        return selectOne(new LambdaQueryWrapperX<RepairLifeDO>()
                .eqIfPresent(RepairLifeDO::getEqpId,eqpId)
                .eqIfPresent(RepairLifeDO::getComponent,moduleName)
                .eqIfPresent(RepairLifeDO::getKeyRepair,keyRepair)
                .neIfPresent(RepairLifeDO::getId,id)
                .last("limit 1"));
    }
}
