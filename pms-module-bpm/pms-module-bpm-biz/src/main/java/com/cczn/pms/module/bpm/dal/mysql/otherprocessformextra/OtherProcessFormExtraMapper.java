package com.cczn.pms.module.bpm.dal.mysql.otherprocessformextra;

import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.module.bpm.dal.dataobject.otherprocessformextra.OtherProcessFormExtraDO;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;

/**
 * 其他流程清洗 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface OtherProcessFormExtraMapper extends BaseMapperX<OtherProcessFormExtraDO> {

    @Delete("delete from bpm_other_process_form_extra where relation_id = #{repairId}")
    void deleteByOtherDOId(Long repairId);

}
