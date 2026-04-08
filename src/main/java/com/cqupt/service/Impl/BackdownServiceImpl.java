package com.cqupt.service.Impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cqupt.dto.BackdownDTO;
import com.cqupt.mapper.BackdownMapper;
import com.cqupt.pojo.Backdown;
import com.cqupt.pojo.Customer;
import com.cqupt.service.BackdownService;
import com.cqupt.service.BedService;
import com.cqupt.service.CustomerService;
import com.cqupt.utils.ResultVo;
import com.cqupt.vo.BackdownVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;

/**
 * @Author Esther
 * @Date $2025/6/30 $11:29
 * @Version 1.0
 * @注释
 */

@Service
public class BackdownServiceImpl extends ServiceImpl<BackdownMapper, Backdown> implements BackdownService {

    @Autowired
    private BackdownMapper backdownMapper;

    @Override
    public ResultVo<Page<BackdownVo>> listBackdownVo(BackdownDTO backdownDTO) throws Exception {
        // 实现listBackdownVo方法
        Page<BackdownVo> page = new Page<>(backdownDTO.getPageSize(), 6);
        // 检查 userId 是否为 null
        if (backdownDTO.getUserId() == null) {
            return ResultVo.fail("用户ID不能为空");
        }

        backdownMapper.selectBackdownVo(page, backdownDTO.getUserId());
        return ResultVo.ok(page);
    }

    // 审批退住申请
    @Override
    public ResultVo examineBackdown(Backdown backdown) throws Exception {
        UpdateWrapper<Backdown> updateWrapper = new UpdateWrapper<>();
        updateWrapper.eq("id",backdown.getId());
        updateWrapper.set("auditstatus",backdown.getAuditStatus());
        updateWrapper.set("audittime",backdown.getAuditTime());
        updateWrapper.set("auditsperson",backdown.getAuditPerson());
        backdownMapper.update(backdown,updateWrapper);
        return ResultVo.ok("审核成功");
    }

    // 撤回退住申请
    @Override
    public ResultVo delBackdown(Integer id) throws Exception {
        // 实现delBackdown方法
        UpdateWrapper<Backdown> updateWrapper = new UpdateWrapper<>();
        updateWrapper.eq("id", id);
        updateWrapper.set("is_deleted", 1);
        backdownMapper.update(null, updateWrapper);
        return ResultVo.ok("撤回成功");
    }
}