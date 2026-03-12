package com.cczn.pms.module.system.api.dept;

import com.cczn.pms.module.system.service.dept.PostService;
import org.springframework.stereotype.Service;

import java.util.Collection;
import javax.annotation.Resource;

/**
 * 岗位 API 实现类
 *
 * PMS
 */
@Service
public class PostApiImpl implements PostApi {

    @Resource
    private PostService postService;

    @Override
    public void validPostList(Collection<Long> ids) {
        postService.validatePostList(ids);
    }

}
