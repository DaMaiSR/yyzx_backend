package com.cqupt.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.cqupt.pojo.NurseContent;
import com.cqupt.vo.NurseRecordsVo;
import org.apache.ibatis.annotations.Param;

/**
 * @Author Esther
 * @Date $2025/6/28 $09:44
 * @Version 1.0
 * @注释
 */

public interface NurseContentMapper extends BaseMapper<NurseContent> {
    Page<NurseContent> selectNurseContent(@Param("page") Page<NurseContent> page,
                                              @Param("ItemName") String itemName);
}
