package com.cqupt.controller;

import com.cqupt.pojo.Room;
import com.cqupt.service.RoomService;
import com.cqupt.utils.ResultVo;
import com.cqupt.vo.CwsyBedVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Author Esther
 * @Date $2025/6/25 $14:38
 * @Version 1.0
 * @注释
 */

@RestController
@RequestMapping("/room")
@CrossOrigin
@Api(tags = "房间管理")
public class RoomController {

//    @Qualifier("roomServiceImpl")
    @Autowired
    private RoomService roomService;

    @GetMapping("/findCwsyBedVo")
    @ApiOperation("查询床位示意图视图数据")
    @ApiImplicitParams({
            @ApiImplicitParam(dataType = "String", name = "floor", value = "楼层", required = true)

    })
    private ResultVo<CwsyBedVo> findCwsyBedVo(String floor) throws Exception {
        return roomService.findCwsyBedVo(floor);
    }

    @GetMapping("/listRoom")
    @ApiOperation("查询床位列表")
    public ResultVo<List<Room>> listRoom() {
        return ResultVo.ok(roomService.list());
    }
}