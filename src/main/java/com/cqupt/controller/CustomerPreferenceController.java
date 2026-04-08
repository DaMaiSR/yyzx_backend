package com.cqupt.controller;

/*
 * @author Alec
 * @data 2025/06/27 09:34
 * @description
 */

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.cqupt.dto.CustomerPreferenceDTO;
import com.cqupt.pojo.CustomerPreference;
import com.cqupt.service.CustomerPreferenceService;
import com.cqupt.utils.ResultVo;
import com.cqupt.vo.CustomerPreferenceVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customerpreference")
@Api(tags = "客户喜好管理")
@CrossOrigin
public class CustomerPreferenceController {

    @Autowired
    private CustomerPreferenceService customerPreferenceService;

    @PostMapping("/addCustomerperference")
    @ApiOperation("为顾客单个添加喜好")
    public ResultVo addCustomerperference(CustomerPreference customerPreference) throws Exception {
        boolean saved = customerPreferenceService.save(customerPreference);
        return saved ? ResultVo.ok("添加成功") : ResultVo.fail("添加失败");
    }

    @ApiOperation("更新顾客喜好")
    @PostMapping("/updateCustomerperference")
    public ResultVo updateCustomerperference(CustomerPreference customerPreference) throws Exception {
        boolean flag = customerPreferenceService.updateById(customerPreference);
        return flag ? ResultVo.ok("添加成功") : ResultVo.fail("添加失败");
    }

    @ApiOperation("删除顾客喜好")
    @GetMapping("/removeCustomerperference")
    public ResultVo removeCustomerperference(Integer id) throws Exception {
        boolean flag = customerPreferenceService.removeById(id);
        return flag ? ResultVo.ok("添加成功") : ResultVo.fail("添加失败");
    }

    @GetMapping("/listCustomerpreferencePage")
    @ApiOperation("顾客喜好查询（分页）/可以根据顾客姓名查询")
    public ResultVo<Page<CustomerPreferenceVo>> listCustomerpreference(CustomerPreferenceDTO customerPreferenceDTO) throws Exception {
        return customerPreferenceService.listCustomerPreferenceVoPage(customerPreferenceDTO);
    }
}
