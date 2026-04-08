package com.cqupt.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cqupt.dto.KhxxDTO;
import com.cqupt.pojo.Customer;
import com.cqupt.utils.ResultVo;
import com.cqupt.vo.KhxxCustomerVo;
import org.springframework.stereotype.Service;

/**
 * @Author Esther
 * @Date $2025/6/26 $10:08
 * @Version 1.0
 * @注释
 */

@Service
public interface CustomerService extends IService<Customer> {
    // 添加客户
    ResultVo addCustomer(Customer customer) throws Exception;

    // 分页查询客户信息
    ResultVo<Page<KhxxCustomerVo>> khxxFindCustomer(KhxxDTO khxxDTO) throws Exception;

    // 删除客户及其床位信息
    ResultVo removeCustomer(Integer id, Integer bedId) throws Exception;

    // 编辑客户
    ResultVo editCustomer(Customer customer) throws Exception;

}
