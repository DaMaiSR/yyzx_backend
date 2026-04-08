package com.cqupt.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cqupt.dto.CustomerPreferenceDTO;
import com.cqupt.pojo.CustomerPreference;
import com.cqupt.utils.ResultVo;
import com.cqupt.vo.CustomerPreferenceVo;
import org.springframework.stereotype.Service;

/**
 * @Author Esther
 * @Date $2025/6/27 $09:31
 * @Version 1.0
 * @注释
 */

@Service
public interface CustomerPreferenceService extends IService<CustomerPreference> {
    ResultVo<Page<CustomerPreferenceVo>> listCustomerPreferenceVoPage(CustomerPreferenceDTO customerPreferenceDTO) throws Exception;
}