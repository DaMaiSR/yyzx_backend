package com.cqupt.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cqupt.pojo.NurseContent;
import com.cqupt.pojo.NurseLevel;
import com.cqupt.pojo.NurseLevelItem;
import com.cqupt.service.NurseContentService;
import com.cqupt.service.NurseLevelService;
import com.cqupt.service.NurseLevelItemService;
import com.cqupt.utils.ResultVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Author Esther
 * @Date $2025/6/28 $16:54
 * @Version 1.0
 * @注释
 */
@RestController
@RequestMapping("/nurselevel")
@CrossOrigin
@Api(tags = "护理级别管理")
public class NurseLevelController {

    @Autowired
    private NurseLevelService nurseLevelService;

    @Autowired
    private NurseLevelItemService nurseLevelItemService;

    @Autowired
    private NurseContentService nurseContentService;

    @ApiOperation("添加护理级别")
    @PostMapping("/addNurseLevel")
    public ResultVo addNurseLevel(NurseLevel nurseLevel) throws Exception {
        return nurseLevelService.addNurseLevel(nurseLevel);
    }

    @ApiOperation("更新护理级别")
    @PostMapping("/updateNurseLevel")
    public ResultVo updateNurseLevel(NurseLevel nurseLevel) throws Exception {
        return nurseLevelService.updateNurseLevel(nurseLevel);
    }

    @ApiOperation("删除护理级别")
    @GetMapping("/delNurseLevel")
    public ResultVo delNurseItem(Integer id) throws Exception{
        return nurseLevelService.delNurseLevel(id);
    }

    @ApiOperation("查询护理级别")
    @GetMapping("/listNurseLevel")
    public ResultVo listNurseLevel(NurseLevel nurseLevel) throws  Exception {
        QueryWrapper qw = new QueryWrapper();
        if(nurseLevel.getLevelStatus() != null) {
            qw.eq("level_status", nurseLevel.getLevelStatus());
        }
        return ResultVo.ok(nurseLevelService.list(qw));
    }

    @ApiOperation("根据护理级别查询护理项目 - 不分页")
    @GetMapping("/listNurseItemByLevel")
    public ResultVo<List<NurseContent>> listNurseItemByLevel(Integer levelId) throws Exception {
        return nurseContentService.listNurseItemByLevel(levelId);
    }

    // 护理项目的配置
    @ApiOperation("护理项目的配置")
    @PostMapping("/addItemToLevel")
    public ResultVo addItemToLevel(NurseLevelItem nurseLevelItem) throws Exception {
        // 判断当前级别是否存在相同的护理项目
        QueryWrapper qw = new QueryWrapper();
        qw.eq("level_id", nurseLevelItem.getLevelId());
        qw.eq("item_id", nurseLevelItem.getLevelId());
        int row = nurseLevelItemService.count(qw);
        if (row > 0) {
            return ResultVo.fail("当前级别已存在相同项目");
        }
        nurseLevelItemService.save(nurseLevelItem);
        return ResultVo.ok("添加成功");
    }

    @ApiOperation("删除护理等级中的护理项目")
    @GetMapping("/removeNurseLevelItem")
    public ResultVo removeNurseLevelItem(Integer levelId, Integer itemId) throws Exception {
        QueryWrapper qw = new QueryWrapper();
        qw.eq("level_id", levelId);
        qw.eq("item_id", itemId);
        nurseLevelItemService.remove(qw);
        return ResultVo.ok("删除成功");
    }

}