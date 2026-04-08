package com.cqupt.service.Impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cqupt.mapper.NurseLevelItemMapper;
import com.cqupt.pojo.NurseContent;
import com.cqupt.pojo.NurseLevelItem;
import com.cqupt.service.NurseContentService;
import com.cqupt.service.NurseLevelItemService;
import com.cqupt.utils.ResultVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

/**
 * @Author Esther
 * @Date $2025/6/28 $10:26
 * @Version 1.0
 * @注释
 */

@Service
public class NurseLevelItemServiceImpl extends ServiceImpl<NurseLevelItemMapper, NurseLevelItem> implements NurseLevelItemService {

}
