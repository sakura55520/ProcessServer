package com.cczn.pms.module.bpm.dal.mysql.definition;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.framework.mybatis.core.query.QueryWrapperX;
import com.cczn.pms.module.bpm.controller.admin.definition.vo.form.BpmFormPageReqVO;
import com.cczn.pms.module.bpm.dal.dataobject.definition.BpmFormDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Objects;

/**
 * 动态表单 Mapper
 *
 * @author 风里雾里
 */
@Mapper
public interface BpmFormMapper extends BaseMapperX<BpmFormDO> {

    default PageResult<BpmFormDO> selectPage(BpmFormPageReqVO reqVO) {
        return selectPage(reqVO, new QueryWrapperX<BpmFormDO>()
                .eqIfPresent("bpm_process_tree_id", reqVO.getBpmProcessTreeId())
                .likeIfPresent("name", reqVO.getName())
                .orderByDesc("id"));
    }

    default String selectFormJsonById(Long formId) {
        LambdaQueryWrapper<BpmFormDO> select = new LambdaQueryWrapperX<BpmFormDO>()
                .select(BpmFormDO::getConf)
                .eq(BpmFormDO::getId,formId);
        BpmFormDO bpmFormDO = selectOne(select);
        if (Objects.nonNull(bpmFormDO)){
            return bpmFormDO.getConf();
        }
        return null;
    }

}
