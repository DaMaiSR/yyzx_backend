package com.cqupt.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cqupt.pojo.Room;
import com.cqupt.utils.ResultVo;
import com.cqupt.vo.CwsyBedVo;

/**
 * @Author Esther
 * @Date $2025/6/25 $14:24
 * @Version 1.0
 * @注释
 */

public interface RoomService extends IService<Room> {
    ResultVo<CwsyBedVo> findCwsyBedVo(String floor) throws Exception;
}