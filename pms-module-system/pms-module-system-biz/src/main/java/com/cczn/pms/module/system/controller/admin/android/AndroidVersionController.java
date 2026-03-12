package com.cczn.pms.module.system.controller.admin.android;

import com.cczn.pms.framework.common.pojo.CommonResult;
import com.cczn.pms.module.system.api.dict.DictDataApi;
import com.cczn.pms.module.system.api.dict.dto.DictDataRespDTO;
import io.swagger.annotations.ApiOperation;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;
import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletRequest;

import static com.cczn.pms.framework.common.pojo.CommonResult.error;
import static com.cczn.pms.framework.common.pojo.CommonResult.success;
import static com.cczn.pms.module.system.enums.ErrorCodeConstants.ANDROID_ERROR;

@RestController
@RequestMapping("android")
@Tag(name = "android端控制器")
public class AndroidVersionController {

    @Resource
    private DictDataApi dictDataApi;

    @ApiOperation(value = "android当前版本号")
    @GetMapping(value = "/version")
    @PermitAll
    @Operation(summary = "android当前版本号")
    public CommonResult<Map<String, String>> getVersion(HttpServletRequest request) {
        Map<String, String> resMap = new HashMap<>();
        try {

            {
                DictDataRespDTO dictData = dictDataApi.parseDictData("android_auto_update", "version");
                resMap.put("version", dictData.getValue());
            }
            {
                DictDataRespDTO dictData = dictDataApi.parseDictData("android_auto_update",
                        "download_url");
                resMap.put("address", dictData.getValue());
            }

            return success(resMap);
        } catch (Exception e) {
            e.printStackTrace();
            return error(ANDROID_ERROR);
        }
    }
}
