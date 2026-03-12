/**
 * There are <a href="https://github.com/ketayao/keta-custom">keta-custom</a> code generation
 */
package com.cczn.pms.module.nc.dal.dataobject.nc;

import lombok.*;

import java.io.Serializable;
import java.util.Date;

/**
 * @Author hukai
 * @Description NC配件视图
 * @Param
 * @return
 **/
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ViewRepairDO implements Serializable {

    /**
     * 公司编码
     */
    private String orgcode;

    /**
     * 公司名称
     */
    private String orgname;
    /**
     * 仓库编码
     */
    private String stocode;
    /**
     * 仓库名称
     */
    private String stoname;
    /**
     * 货位编码
     */
    private String rackcode;

    /**
     * 物料编码
     */
    private String materialcode;

    /**
     * 物料名称
     */
    private String materialname;

    /**
     * 规格
     */
    private String materialspec;

    /**
     * 型号
     */
    private String materialtype;

    /**
     * 产品线
     */
    private String prodline;

    /**
     * 主单位编码
     */
    private String meascode;

    /**
     * 主单位名称
     */
    private String measname;

    /**
     * 安全库存
     */
    private Double safetystocknum;

    /**
     * 批次号
     */
    private String vbatchcode;

    /**
     * 结存主数量
     */
    private Double nonhandnum;

}
