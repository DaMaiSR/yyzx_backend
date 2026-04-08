package com.cqupt.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cqupt.dto.NurseItemDTO;
import com.cqupt.pojo.NurseContent;
import com.cqupt.utils.ResultVo;

import java.util.List;

/**
 * @Author Esther
 * @Date $2025/6/28 $10:11
 * @Version 1.0
 * @注释
 */

public interface NurseContentService extends IService<NurseContent> {
    ResultVo<List<NurseContent>> listNurseItemByLevel(Integer levelId) throws Exception;
    ResultVo updateNurseItem(NurseContent nurseContent) throws Exception;
    ResultVo delNurseItem(Integer id) throws Exception;

    ResultVo<Page<NurseContent>> listNurseContentPage(NurseItemDTO nurseItemDTO) throws Exception;
}
