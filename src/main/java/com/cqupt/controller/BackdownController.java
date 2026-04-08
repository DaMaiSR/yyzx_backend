package com.cqupt.controller;

import com.cqupt.dto.BackdownDTO;
import com.cqupt.pojo.Backdown;
import com.cqupt.pojo.Bed;
import com.cqupt.pojo.Customer;
import com.cqupt.service.BackdownService;
import com.cqupt.service.BedService;
import com.cqupt.service.CustomerService;
import com.cqupt.utils.ResultVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * @Author Esther
 * @Date $2025/6/30 $19:48
 * @Version 1.0
 * @注释
 */

@RestController
@RequestMapping("/backdown")
@Api(tags = "退住管理")
@CrossOrigin
public class BackdownController {

    @Autowired
    private BackdownService backdownService;

    @Autowired
    private BedService bedService;

    @Autowired
    private CustomerService customerService;

    // 查询退住信息
    @GetMapping("/listBackdown")
    @ApiOperation("查询退住信息")
    public ResultVo listBackdown(BackdownDTO backdownDTO) throws Exception {
        return backdownService.listBackdownVo(backdownDTO);
    }

    // 添加退住申请
    @PostMapping("/addBackdown")
    @ApiOperation("添加退住申请")
    public ResultVo addBackdown(Backdown backdown) throws Exception {
        backdownService.save(backdown);
        return ResultVo.ok("添加成功");
    }

    // 审批退住申请
    @PostMapping("/examineBackdown")
    @ApiOperation("审批退住申请")
    public Object examineBackdown(Backdown backdown) throws Exception{
        Backdown bd = backdownService.getById(backdown.getId());
        // 审批通过
        if (bd.getAuditStatus() == 1) {
            // 修改床铺记录，对应床铺状态改为空闲
            Customer cs = customerService.getById(bd.getCustomerId());
            Bed bed = new Bed();
            bed.setId(cs.getBedId());
            bed.setBedStatus(1);
            bedService.updateById(bed);
        }
        return backdownService.examineBackdown(bd);
    }

    // 撤回退住申请
    @PostMapping("/delBackdown")
    @ApiOperation("撤回退住申请")
    public ResultVo delBackdown(Integer id) throws Exception {
        backdownService.delBackdown(id);
        return ResultVo.ok("撤回成功");
    }
}