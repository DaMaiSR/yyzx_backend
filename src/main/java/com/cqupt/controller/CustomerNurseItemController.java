package com.cqupt.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.cqupt.dto.CustomerNurseItemDTO;
import com.cqupt.mapper.CustomerNurseItemMapper;
import com.cqupt.pojo.CustomerNurseItem;
import com.cqupt.service.CustomerNurseItemService;
import com.cqupt.utils.ResultVo;
import com.cqupt.vo.CustomerNurseItemVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

/**
 * @Author Esther
 * @Date $2025/6/27 $17:00
 * @Version 1.0
 * @注释
 */


@RestController
@RequestMapping("/customerNurseItem")
@Api(tags="服务关注管理")//所有的swagger都在这里
@CrossOrigin//跨域
public class CustomerNurseItemController {

    @Autowired
    private CustomerNurseItemService customerNurseItemService;

    @PostMapping("/addItemToCustomer")
    @ApiOperation("为客户单个/批量添加护理项目")
    public ResultVo addItemToCustomer(@RequestBody List<CustomerNurseItem> customerNurseItems) throws Exception {
        return customerNurseItemService.addItemToCustomer(customerNurseItems);
    }

    @GetMapping("/removeCustomerLevelAndItem")
    @ApiOperation("移除客户护理级别同时移除用户当前级别的护理项目")
    @ApiImplicitParams({
            @ApiImplicitParam(dataType = "int", name = "levelId", value = "护理级别编号", required = true),
            @ApiImplicitParam(dataType = "int", name = "customerId", value = "用户编号", required = true)})
    public ResultVo removeCustomerLevelAndItem(Integer levelId, Integer customerId) throws Exception {
        return customerNurseItemService.removeCustomerLevelAndItem(levelId, customerId);
    }


    @GetMapping("/listCustomerItem")
    @ApiOperation("查询某个客户的护理项目列表-分页")
    public ResultVo<Page<CustomerNurseItemVo>> listCustomerItem(CustomerNurseItemDTO customerNurseItemDTO) throws Exception {
        return customerNurseItemService.listCustomerItem(customerNurseItemDTO);
    }

    @PostMapping("/renewNurseItem")
    @ApiOperation("客户续费")
    public ResultVo renewNurseItem(CustomerNurseItem customerNurseItem) throws Exception {
        return customerNurseItemService.renewNurseItem(customerNurseItem);
    }

    @GetMapping("/isIncludesItemCustomer")
    @ApiOperation("判断用户是否已经配置了某个指定项目")
    @ApiImplicitParams({
            @ApiImplicitParam(dataType = "int",name = "customerId", value = "用户编号",required =true),
            @ApiImplicitParam(dataType = "int",name = "itemId", value = "护理项目编号",required =true)
    })
    public ResultVo isIncludeItemCustomer(Integer customerId, Integer itemId) {
        QueryWrapper qw = new QueryWrapper();
        qw.eq("item_id", itemId);
        qw.eq("custormer_id", customerId);
        qw.eq("is_deleted",0);
        int row = customerNurseItemService.count(qw);
        if(row > 0){
            return ResultVo.fail("当前用户已存在该项目");
        }
        return ResultVo.ok("用户不存在该项目");
    }

    @PostMapping("/removeCustomerItem")
    @ApiOperation("移除客户护理项目")
    @ApiImplicitParams({
            @ApiImplicitParam(dataType = "int",name = "id", value = "主键key",required =true),
    })
    public ResultVo removeCustomerItem(Integer id) throws Exception {
        CustomerNurseItem customerNurseItem = new CustomerNurseItem();
        customerNurseItem.setIsDeleted(1);
        customerNurseItem.setId(id);
        customerNurseItemService.updateById(customerNurseItem);
        return ResultVo.ok("删除成功");
    }
}