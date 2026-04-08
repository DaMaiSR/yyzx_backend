package com.cqupt.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.cqupt.pojo.CustomerNurseItem;
import com.cqupt.vo.CustomerNurseItemVo;
import org.apache.ibatis.annotations.Param;

/**
 * @Author Esther
 * @Date $2025/6/27 $14:51
 * @Version 1.0
 * @注释
 */

public interface CustomerNurseItemMapper extends BaseMapper<CustomerNurseItem> {
    Page<CustomerNurseItemVo> selectCustomerItemVo(@Param("page") Page<CustomerNurseItemVo> page,
                                                     @Param("customerId") Integer customerId) throws Exception;
}