package com.cczn.pms.module.system.api.dept;

import com.cczn.pms.module.system.api.dept.dto.DeptRespDTO;
import com.cczn.pms.module.system.convert.dept.DeptConvert;
import com.cczn.pms.module.system.dal.dataobject.dept.DeptDO;
import com.cczn.pms.module.system.service.dept.DeptService;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import javax.annotation.Resource;

/**
 * 部门 API 实现类
 *
 * PMS
 */
@Service
public class DeptApiImpl implements DeptApi {

    @Resource
    private DeptService deptService;

    @Override
    public DeptRespDTO getDept(Long id) {
        DeptDO dept = deptService.getDept(id);
        return DeptConvert.INSTANCE.convert03(dept);
    }

    @Override
    public List<DeptRespDTO> getDeptList(Collection<Long> ids) {
        List<DeptDO> depts = deptService.getDeptList(ids);
        return DeptConvert.INSTANCE.convertList03(depts);
    }

    @Override
    public void validateDeptList(Collection<Long> ids) {
        deptService.validateDeptList(ids);
    }

}
