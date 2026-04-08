package com.cqupt.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cqupt.dto.CustomerNurseItemDTO;
import com.cqupt.pojo.CustomerNurseItem;
import com.cqupt.utils.ResultVo;
import com.cqupt.vo.CustomerNurseItemVo;

import java.util.List;

/**
 * @Author Esther
 * @Date $2025/6/27 $14:53
 * @Version 1.0
 * @注释
 */

public interface CustomerNurseItemService extends IService<CustomerNurseItem> {
    ResultVo addItemToCustomer(List<CustomerNurseItem> customerNurseItems) throws Exception;
    ResultVo removeCustomerLevelAndItem(Integer levelId, Integer customerId) throws Exception;
    ResultVo<Page<CustomerNurseItemVo>> listCustomerItem(CustomerNurseItemDTO customerNurseItemDTO) throws Exception;

    ResultVo renewNurseItem(CustomerNurseItem customerNurseItem) throws Exception;

    //    @Override
    //    public ResultVo enewNurseItem(CustomerNurseItem customerNurseItem) throws Exception {
    //        return null;
    //    }
    //
    ResultVo<Boolean> isIncludesItemCustomer(Integer customerId, Integer itemId) throws Exception;

    ResultVo removeCustomerItem(Integer id) throws Exception;
}
