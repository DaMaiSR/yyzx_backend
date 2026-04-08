package com.cqupt.service.Impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cqupt.dto.UserDTO;
import com.cqupt.mapper.MenuMapper;
import com.cqupt.mapper.RoleMenuMapper;
import com.cqupt.mapper.UserMapper;
import com.cqupt.pojo.Menu;
import com.cqupt.pojo.RoleMenu;
import com.cqupt.pojo.User;
import com.cqupt.service.UserService;
import com.cqupt.utils.ResultVo;
import io.jsonwebtoken.JwtBuilder;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.HashMap;
import java.util.List;

/**
 * @Author Esther
 * @Date $2025/7/1 $10:04
 * @Version 1.0
 * @注释
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private MenuMapper menuMapper;

    @Autowired
    private RoleMenuMapper roleMenuMapper;

    @Override
    public ResultVo<User> login(String username, String password) throws Exception {
        QueryWrapper<User> qw = new QueryWrapper<>();
        qw.eq("username", username);
        qw.eq("password", password);
        User user = getOne(qw);
        System.out.println(user);
        if (user != null) {
            if (user.getIsDeleted() == 0) {
                // 根据用户角色获取当前用户的菜单
                // 获取用户角色对应的menu_id
                QueryWrapper listRoleQw = new QueryWrapper<>();
                listRoleQw.eq("role_id", user.getRoleId());
                listRoleQw.select("menu");
                List<Integer> menuIds = roleMenuMapper.selectObjs(listRoleQw); // 管理员 1 2 3 4 5 6
                // 根据menu_id查询一级菜单列表
                List<Menu> menus = menuMapper.selectBatchIds(menuIds); // 1床位管理 2客户管理 4 5 6
                // 查询子菜单
                for (Menu menu : menus) {
                    QueryWrapper<Menu> listMenuQw = new QueryWrapper<>();
                    listMenuQw.eq("parent_id", menu.getId()); // 1
                    menu.setChildren(menuMapper.selectList(listMenuQw));
                }
                user.setMenuList(menus);
                // 如果登录验证成功，则需要生成token（token就是按照特定规则生成的字符串）
                HashMap<String, Object> claims = new HashMap<>();
                JwtBuilder builder = Jwts.builder();
                String token = builder.setSubject(username)
                        .setIssuedAt(new Date())
                        .setId(user.getId().toString())
                        .setClaims(null)
                        .setExpiration(new Date(System.currentTimeMillis() + 24 * 60 * 60 * 1000))
                        .signWith(SignatureAlgorithm.HS256, "coupt123456")
                        .compact();
                return ResultVo.ok(user, token);
            }
            return ResultVo.fail("无权限，请联系管理员");
        }
        return ResultVo.fail("账号错误");
    }

    @Override
    public ResultVo<Page<User>> findUserPage(UserDTO userDTO) throws Exception {
        Page<User> MyPage = new Page<>(userDTO.getPageSize(),3);
        QueryWrapper qw = new QueryWrapper();
        if(userDTO.getNickname() != null && userDTO.getNickname() != ""){
            qw.like("nickname","%" + userDTO.getNickname() + "%");
        }
        qw.eq("role_id",userDTO.getRoleId());
        qw.eq("is_deleted",0);
        page(MyPage,qw);
        return ResultVo.ok(MyPage);
    }

    @Override
    public ResultVo<Page<User>> findAllUserPage(UserDTO userDTO) throws Exception {
        Page<User> MyPage = new Page<>(userDTO.getPageSize(), 3);
        QueryWrapper qw = new QueryWrapper();
        page(MyPage, qw);
        return ResultVo.ok(MyPage);
    }

    @Override
    public ResultVo addUser(User user) throws Exception {
        user.setIsDeleted(0);
        userMapper.insert(user);
        return ResultVo.ok("添加成功");    }

    @Override
    public ResultVo updateUser(User user) throws Exception {
        UpdateWrapper<User> updateWrapper = new UpdateWrapper<User>();
        updateWrapper.eq("id", user.getId());
        userMapper.update(user, updateWrapper);
        return ResultVo.ok("修改成功");    }
}
