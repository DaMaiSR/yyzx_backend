package com.cqupt.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cqupt.dto.BackdownDTO;
import com.cqupt.pojo.Backdown;
import com.cqupt.utils.ResultVo;
import com.cqupt.vo.BackdownVo;

/**
 * @Author Esther
 * @Date $2025/6/30 $11:28
 * @Version 1.0
 * @注释
 */
public interface BackdownService extends IService<Backdown> {
    ResultVo<Page<BackdownVo>> listBackdownVo(BackdownDTO backdownDTO) throws Exception;
    ResultVo examineBackdown(Backdown backdown) throws Exception;
    ResultVo delBackdown(Integer id) throws Exception;
}
