package com.cqupt.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.cqupt.dto.NurseRecordDTO;
import com.cqupt.dto.OutwardDTO;
import com.cqupt.pojo.NurseRecord;
import com.cqupt.service.NurseRecordService;
import com.cqupt.service.OutwardService;
import com.cqupt.utils.ResultVo;
import com.cqupt.vo.NurseRecordsVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * @Author Esther
 * @Date $2025/6/30 $09:24
 * @Version 1.0
 * @注释
 */


@RestController
@RequestMapping("/nurserecord")
@Api(tags = "护理记录管理")
@CrossOrigin
public class NurseRecordsController {

    @Autowired
    private NurseRecordService nurseRecordService;

    @Autowired
    private OutwardService outwardService;

    @ApiOperation("添加护理记录")
    @PostMapping("/addNurseRecord")
    public ResultVo addNurseRecord(NurseRecord nurseRecord) throws Exception {
        return nurseRecordService.addNurseRecord(nurseRecord);
    }

    @ApiOperation("客户护理记录信息动态查询（分页）")
    @GetMapping("/listNurseRecordsVo")
    public ResultVo<Page<NurseRecordsVo>> listNurseRecordsVo(NurseRecordDTO nurseRecordDTO) throws Exception {
        return nurseRecordService.queryNurseRecordsVo(nurseRecordDTO);
    }

    @ApiOperation("移除护理记录")
    @GetMapping("/removeCustomerRecord")
    public ResultVo removeCustomerRecord(Integer id) throws Exception {
        NurseRecord nurseRecord = new NurseRecord();
        nurseRecord.setIsDeleted(1);
        nurseRecord.setId(id);
        nurseRecordService.updateById(nurseRecord);
        return ResultVo.ok("删除成功");
    }

    @ApiOperation("查询外出记录")
    @PostMapping("/queryOutwardVo")
    public ResultVo queryOutwardVo(OutwardDTO outwardDTO) throws Exception {
        return outwardService.queryOutwardVo(outwardDTO);
//        return null;
    }
}