package com.cczn.pms.module.bpm.service.checkdetail;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;

import com.cczn.pms.module.bpm.dal.mysql.checkdetail.CheckDetailMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.List;

import static com.cczn.pms.module.bpm.enums.ErrorCodeConstants.*;

/**
 * 报表——点检明细 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
public class CheckDetailServiceImpl implements CheckDetailService {

    @Resource
    private CheckDetailMapper checkDetailMapper;



}
