package com.cqupt.controller;

import com.cqupt.dto.OutwardDTO;
import com.cqupt.pojo.Outward;
import com.cqupt.utils.ResultVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * @Author Esther
 * @Date $2025/6/30 $21:11
 * @Version 1.0
 * @注释
 */

@RestController
@RequestMapping("/outward")
@CrossOrigin
@Api(tags = "外出管理")
public class OutwardController {

    @Autowired
    private com.cqupt.service.OutwardService outwardService;


    @ApiOperation("查询外出记录")
    @GetMapping("/queryOutwardVo")
    public ResultVo queryOutwardVo(OutwardDTO outwardDTO) throws Exception {
        return outwardService.queryOutwardVo(outwardDTO);
    }

    @ApiOperation("添加外出审批")
    @PostMapping("/addOutward")
    public ResultVo addOutward(@ModelAttribute Outward outward) throws Exception {
        boolean save = outwardService.save(outward);
        return save ? ResultVo.ok("添加成功") : ResultVo.fail("添加失败");
    }

    @ApiOperation("审批外出申请")
    @PostMapping("/examineOutward")
    public ResultVo examineOutward(@ModelAttribute Outward outward) throws Exception {
        return outwardService.examineOutward(outward);
    }

    @ApiOperation("撤回外出申请")
    @PostMapping("/delOutward")
    public ResultVo delOutward(Integer id) throws Exception {
        return outwardService.delOutward(id);
    }

    @ApiOperation("登记回院时间")
    @PostMapping("/updateBackTime")
    public ResultVo updateBackTime(@ModelAttribute Outward outward) throws Exception {
        return outwardService.updateBackTime(outward);
    }
}