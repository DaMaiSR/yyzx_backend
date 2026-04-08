package com.cqupt.service.Impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cqupt.dto.CustomerNurseItemDTO;
import com.cqupt.mapper.CustomerMapper;
import com.cqupt.mapper.CustomerNurseItemMapper;
import com.cqupt.pojo.Customer;
import com.cqupt.pojo.CustomerNurseItem;
import com.cqupt.service.CustomerNurseItemService;
import com.cqupt.utils.ResultVo;
import com.cqupt.vo.CustomerNurseItemVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @Author Esther
 * @Date $2025/6/27 $16:04
 * @Version 1.0
 * @注释
 */
@Service
public class CustomerNurseItemServiceImpl extends ServiceImpl<CustomerNurseItemMapper, CustomerNurseItem> implements CustomerNurseItemService {


    @Autowired
    private CustomerNurseItemMapper customerNurseItemsMapper;

    @Autowired
    private CustomerMapper customerMapper;

    @Override
    public ResultVo addItemToCustomer(List<CustomerNurseItem> customerNurseItems) throws Exception {
        if (customerNurseItems.size() > 0) {
            // 判断是选择级别批量添加级别的护理项目，还是单独购买护理项目
            if (customerNurseItems.get(0).getLevelId() != null) {   // 级别附带项目
                // 设置客户护理级别
                Customer customer = new Customer();
                customer.setId(customerNurseItems.get(0).getCustomerId());
                customer.setLevelId(customerNurseItems.get(0).getLevelId());
                int row1 = customerMapper.updateById(customer);
                // 批量给用户添加护理项目
                boolean temp = saveBatch(customerNurseItems);
                if (!(row1 > 0 && temp)) {
                    throw new Exception("护理项目配置失败");
                }
            } else {
                // 单独购买护理项目
                saveBatch(customerNurseItems);
            }
            return ResultVo.ok("护理项目配置成功");
        }
        return ResultVo.fail("请选择需要添加的护理项目");
    }

    @Override
    public ResultVo removeCustomerLevelAndItem(Integer levelId, Integer customerId) throws Exception {
        // 更新客户级别为null
        UpdateWrapper uw1 = new UpdateWrapper();
        uw1.set("level_id", null);
        uw1.eq("id", customerId);
        int row1 = customerMapper.update(null, uw1);


        // 删除客户当前级别的所有护理项目
        UpdateWrapper uw2 = new UpdateWrapper();
        uw2.set("level_id", null);
        uw2.eq("level_id", levelId);
        uw2.eq("custormer_id", customerId);
        int row2 = customerNurseItemsMapper.update(null, uw1);
        if(!(row1 > 0 && row2 > 0)){
            throw new Exception("护理项目配置失败");
        }
        return ResultVo.ok("护理项目配置成功");
    }

    @Override
    public ResultVo<Page<CustomerNurseItemVo>> listCustomerItem(CustomerNurseItemDTO customerNurseItemDTO) throws Exception {
        Page<CustomerNurseItemVo> page = new Page<>(customerNurseItemDTO.getPageSize(), 6);
        customerNurseItemsMapper.selectCustomerItemVo(page, customerNurseItemDTO.getCustomerId());
        return ResultVo.ok(page);
    }

    @Override
    public ResultVo renewNurseItem(CustomerNurseItem customerNurseItem) throws Exception {
        // 修改maturity_time字段, nursenumber字段，+其他配置信息
        customerNurseItemsMapper.updateById(customerNurseItem);
        return ResultVo.ok("续费成功") ;
    }


    @Override
    public ResultVo<Boolean> isIncludesItemCustomer(Integer customerId, Integer itemId) throws Exception {
        // 参数校验
        if (customerId == null || itemId == null) {
            return ResultVo.fail("用户ID和项目ID不能为空");
        }

        // 直接调用Mapper
        QueryWrapper<CustomerNurseItem> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("custormer_id", customerId)
                .eq("item_id", itemId)
                .eq("is_deleted", 0);
        int count = customerNurseItemsMapper.selectCount(queryWrapper);

        if(count > 0) {
            return ResultVo.ok("“当前用户已存在该项目");
        } else {
            return ResultVo.fail("未找到对应的护理项目");
        }
    }


    @Override
    public ResultVo removeCustomerItem(Integer id) throws Exception {
        // 参数校验
        if (id == null) {
            return ResultVo.fail("护理项目ID不能为空");
        }

        CustomerNurseItem item = customerNurseItemsMapper.selectById(id);
        if (item == null) {
            return ResultVo.fail("未找到对应的护理项目");
        }

        // update xx set is_deleted ,set item = ? where id = ?
        item.setIsDeleted(1); // 逻辑删除
        int updateResult = customerNurseItemsMapper.updateById(item);

        if (updateResult > 0) {
            return ResultVo.ok("移除成功");
        }
        return ResultVo.fail("移除失败");
    }
}
