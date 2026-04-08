package com.cqupt.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cqupt.dto.BedDetailsDTO;
import com.cqupt.dto.ExchangeDTO;
import com.cqupt.pojo.BedDetails;
import com.cqupt.utils.ResultVo;
import com.cqupt.vo.BedDetailsVo;

/**
 * @Author Esther
 * @Date $2025/6/24 $15:16
 * @Version 1.0
 * @注释
 */


public interface BedDetailsService extends IService<BedDetails> {
    ResultVo<Page<BedDetailsVo>> listBedDetailsVoPage(BedDetailsDTO bedDetailsDTO) throws Exception;

    ResultVo exchangeBed(ExchangeDTO exchangeDTO) throws Exception;
}