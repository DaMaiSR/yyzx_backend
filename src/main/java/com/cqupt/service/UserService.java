package com.cqupt.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cqupt.dto.UserDTO;
import com.cqupt.pojo.User;
import com.cqupt.utils.ResultVo;

/**
 * @Author Esther
 * @Date $2025/7/1 $10:00
 * @Version 1.0
 * @注释
 */
public interface UserService extends IService<User> {
    ResultVo<User> login(String username, String password) throws Exception;

    ResultVo<Page<User>> findUserPage(UserDTO userDTO) throws Exception;

    ResultVo<Page<User>> findAllUserPage(UserDTO userDTO) throws Exception;

    ResultVo addUser(User user) throws Exception;

    ResultVo updateUser(User user) throws Exception;
}
