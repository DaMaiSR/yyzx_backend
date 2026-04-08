package com.cqupt.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.cqupt.dto.UserDTO;
import com.cqupt.pojo.User;
import com.cqupt.service.UserService;
import com.cqupt.utils.ResultVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * @Author Esther
 * @Date $2025/7/1 $14:49
 * @Version 1.0
 * @注释
 */
@RestController
@RequestMapping("/user")
@CrossOrigin
@Api(tags = "用户管理")
public class UserController {

    @Resource
    private UserService userService;

    @ApiOperation("用户登录接口")
    @ApiImplicitParams({
            @ApiImplicitParam(dataType = "string", name = "username", value = "用户登录账号", required = true),
            @ApiImplicitParam(dataType = "string", name = "password", value = "用户登录密码", required = true)
    })
    @GetMapping("/login")
    public ResultVo<User> login(String username, String password) throws Exception {
        return userService.login(username, password);
    }

    @ApiOperation("查询系统用户-分页")
    @GetMapping("/findUserPage")
    public ResultVo<Page<User>> findUserPage(UserDTO userDTO) throws Exception {
        return userService.findUserPage(userDTO);
    }

    @ApiOperation("查询全部用户-分页")
    @GetMapping("/findAllUserPage")
    public ResultVo<Page<User>> findAllUserPage(UserDTO userDTO) throws Exception {
        return userService.findAllUserPage(userDTO);
    }

    @ApiOperation("添加用户")
    @PostMapping("/addUser")
    public ResultVo addUser(User user) throws Exception {
        return userService.addUser(user);
    }

    @ApiOperation("修改用户")
    @PostMapping("/updateUser")
    public ResultVo updateUser(User user) throws Exception {
        return userService.updateUser(user);
    }

    @ApiOperation("删除用户")
    @PostMapping("/delUser")
    public ResultVo delUser(Integer id) throws Exception {
        userService.removeById(id);
        return ResultVo.ok("删除成功");
    }
}