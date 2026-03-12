package com.cczn.pms.module.nc.controller.admin.nc;

import com.cczn.pms.framework.common.pojo.CommonResult;
import com.cczn.pms.module.nc.job.NcTranslationJob;
import com.cczn.pms.module.nc.service.ncrepair.ViewRepairService;
import com.cczn.pms.module.repair.controller.admin.orderoutbounddetail.vo.OutRepairVO;
import com.cczn.pms.module.repair.controller.admin.warehousestock.vo.WarehouseRepairVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

import java.util.List;

import static com.cczn.pms.framework.common.pojo.CommonResult.success;

@Tag(name = "NC备件数据查询Controller")
@RestController
@RequestMapping("/nc")
@Validated
public class NcController {

    @Resource
    private NcTranslationJob ncTranslationJob;

    @Resource
    private ViewRepairService viewRepairService;

    @GetMapping("/test")
    public CommonResult<String> test() {
        return success(ncTranslationJob.execute(null, ""));
    }

    @GetMapping("/get-info-byoutid")
    @Operation(summary = "出库单号集合查出库物料数据集合")
    public CommonResult<List<OutRepairVO>> getInfoByOutId(@RequestParam String outIds) {
        return success(viewRepairService.getInfoByOutId(outIds));
    }

    @PostMapping("/get-repair-total")
    @Operation(summary = "实时获得备件库存")
    public CommonResult<List<WarehouseRepairVO.Item>> getTotal(@RequestBody WarehouseRepairVO vo) {
        return success(viewRepairService.getTotal(vo.getRepairs()));
    }

}
