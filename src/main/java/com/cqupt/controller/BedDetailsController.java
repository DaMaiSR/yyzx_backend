package com.cqupt.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.cqupt.dto.BedDetailsDTO;
import com.cqupt.dto.ExchangeDTO;
import com.cqupt.pojo.BedDetails;
import com.cqupt.service.BedDetailsService;
import com.cqupt.utils.ResultVo;
import com.cqupt.vo.BedDetailsVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Author Esther
 * @Date $2025/6/24 $16:19
 * @Version 1.0
 * @注释
 */

@RestController
@RequestMapping("/beddetails")
@Api(tags = "床位详情管理")
@CrossOrigin
public class BedDetailsController {

    @Autowired
    private BedDetailsService bedDetailsService;

    @GetMapping("/listBedDetailsVoPage")
    @ApiOperation("床位详细列表动态查询（分页）")
    public ResultVo<Page<BedDetailsVo>> listBedDetailsVoPage(BedDetailsDTO bedDetailsDTO) throws  Exception{
        return bedDetailsService.listBedDetailsVoPage(bedDetailsDTO);
    }

    @PostMapping("/updateBedDetails")
    @ApiOperation("更新床位使用详情 - 只能修改床位使用结束时间")
    public ResultVo updateBedDetails(BedDetails bedDetails) throws Exception{
        bedDetailsService.updateById(bedDetails);
        return ResultVo.ok("编辑成功");
    }

    @PostMapping("/exchangeBed")
    @ApiOperation("床位调换")
    public ResultVo exchangeBed(ExchangeDTO exchangeDTO) throws Exception{
        return bedDetailsService.exchangeBed(exchangeDTO);
    }

    @GetMapping("/delBedDetails")
    @ApiOperation("删除记录")
    public ResultVo delBedDetails(Integer id) throws Exception{
        bedDetailsService.removeById(id);
        return ResultVo.ok("删除成功");
    }
}