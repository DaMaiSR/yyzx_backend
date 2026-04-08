package com.cqupt.service.Impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cqupt.mapper.NurseLevelItemMapper;
import com.cqupt.mapper.NurseLevelMapper;
import com.cqupt.pojo.NurseContent;
import com.cqupt.pojo.NurseLevel;
import com.cqupt.pojo.NurseLevelItem;
import com.cqupt.service.NurseContentService;
import com.cqupt.service.NurseLevelService;
import com.cqupt.utils.ResultVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @Author Esther
 * @Date $2025/6/28 $16:52
 * @Version 1.0
 * @注释
 */
@Service
public class NurseLevelServiceImpl extends ServiceImpl<NurseLevelMapper, NurseLevel> implements NurseLevelService {

    @Autowired
    private NurseLevelMapper nurseLevelMapper;

    @Autowired
    private NurseLevelItemMapper nurseLevelItemMapper;

    @Autowired
    private NurseContentService nurseContentService;

    @Override
    public ResultVo addNurseLevel(NurseLevel nurseLevel) {
        // 检查是否存在相同级别名称
        QueryWrapper<NurseLevel> qw = new QueryWrapper<>();
        qw.eq("level_name", nurseLevel.getLevelName());
        Integer count = nurseLevelMapper.selectCount(qw);
        if (count > 0) {
            return ResultVo.fail("已存在相同名称的护理级别");
        }
        boolean success = save(nurseLevel);
        return success ? ResultVo.ok("添加成功") : ResultVo.fail("添加失败");
    }

    @Override
    public ResultVo updateNurseLevel(NurseLevel nurseLevel) {
        // 如果修改状态为停用, 需要移除该级别下所有项目关联
        if (nurseLevel.getLevelStatus() != null && nurseLevel.getLevelStatus() == 2) {
            QueryWrapper<NurseLevelItem> qw = new QueryWrapper<>();
            qw.eq("level_id", nurseLevel.getId());
            nurseLevelItemMapper.delete(qw);
        }
        boolean success = updateById(nurseLevel);
        return success ? ResultVo.ok("更新成功") : ResultVo.fail("更新失败");
    }

    @Override
    public ResultVo delNurseLevel(Integer id) throws Exception {
        // 先删除该级别下所有项目关联
        QueryWrapper<NurseLevelItem> qw = new QueryWrapper<>();
        qw.eq("level_id", id);
        nurseLevelItemMapper.delete(qw);
        // 再删除级别
        boolean success = removeById(id);
        return success ? ResultVo.ok("删除成功") : ResultVo.fail("删除失败");

    }

//    @Override
//    public ResultVo  save(NurseLevelItem nurseLevelItem) throws Exception {
//
//        // 验证护理级别ID和护理项目ID是否存在
//        if (nurseLevelItem.getLevelId() == null || nurseLevelItem.getItemId() == null) {
//            throw new IllegalArgumentException("护理级别ID和护理项目ID不能为空");
//        }
//
//        // 检查护理项目是否存在且可用
//        NurseContent content = nurseContentService.getById(nurseLevelItem.getItemId());
//        if (content == null) {
//            throw new IllegalArgumentException("护理项目不存在");
//        }
//
//        if (content.getStatus() != 1) { // 假设1为可用状态
//            throw new IllegalArgumentException("护理项目状态不可用");
//        }
//
//        // 检查是否已存在相同的级别-项目关联
//        QueryWrapper queryWrapper = new QueryWrapper();
//        queryWrapper.eq("level_id", nurseLevelItem.getLevelId())
//                .eq("item_id", nurseLevelItem.getItemId());
//
//        if (count(queryWrapper) > 0) {
//            throw new IllegalArgumentException("该护理级别已关联此项目");
//        }
//
//        // 保存关联记录
//        boolean success = super.save(nurseLevelItem);
//        // 如果保存失败，抛出异常
//        if (!success) {
//            ResultVo.fail("保存失败");
//        }
//        return ResultVo.ok("保存成功");
//    }
}
