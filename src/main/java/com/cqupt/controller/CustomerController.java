package com.cqupt.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.cqupt.dto.KhxxDTO;
import com.cqupt.pojo.Customer;
import com.cqupt.service.CustomerService;
import com.cqupt.utils.ResultVo;
import com.cqupt.vo.KhxxCustomerVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Author Esther
 * @Date $2025/6/26 $16:59
 * @Version 1.0
 * @注释
 */


@RestController
@RequestMapping("/customer")
@Api(tags = "客户管理")
@CrossOrigin
public class CustomerController {
    @Autowired
    private CustomerService customerService;

    @PostMapping("/rzdj")
    @ApiOperation("入住登记")
    public ResultVo addCustomer(@ModelAttribute Customer customer) throws Exception{
        return customerService.addCustomer(customer);
    }

    @GetMapping("/listKhxxPage")
    @ApiOperation("客户信息动态查询(分页)")
    public ResultVo<Page<KhxxCustomerVo>> listKhxxPage(KhxxDTO khxxDTO) throws Exception{
        return customerService.khxxFindCustomer(khxxDTO);
    }

    @PostMapping("/remove")
    @ApiOperation("根据key删除")
    public ResultVo remove(Integer id, Integer bedId) throws Exception{
        return customerService.removeCustomer(id, bedId);
    }

    @PostMapping("/editKhxx")
    @ApiOperation("编辑客户信息")
    public ResultVo editKhxx(Customer customer) throws Exception{
        return customerService.editCustomer(customer);
    }
}