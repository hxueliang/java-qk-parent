package com.hxl.service.impl;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.hxl.common.PageBean;
import com.hxl.dto.UserDTO;
import com.hxl.mapper.RoleMapper;
import com.hxl.mapper.UserMapper;
import com.hxl.pojo.User;
import com.hxl.service.UserService;
import com.hxl.utils.JWTUtils;
import com.hxl.vo.LoginVO;
import io.micrometer.common.util.StringUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Slf4j
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {
    // @Autowired
    // @Lazy // 临时处理 UserServiceImpl 和 RoleServiceImpl 双向依赖环的问题
    // private RoleService roleService;

    @Autowired
    private RoleMapper roleMapper;

    @Autowired
    private JWTUtils jwtUtils;

    @Override
    public LoginVO login(User loginUser) {
        // 用户名null
        if (StringUtils.isEmpty(loginUser.getUsername())) {
            throw new RuntimeException("用户名不能为空~");
        }

        // 密码null
        if (StringUtils.isEmpty(loginUser.getPassword())) {
            throw new RuntimeException("密码不能为空~");
        }

        // 用户不存在
        // User dbUser = getOne(Wrappers.lambdaQuery(User.class).eq(User::getUsername, loginUser.getUsername()));
        User dbUser = getBaseMapper().findByUsername(loginUser.getUsername());
        if (dbUser == null) {
            throw new RuntimeException("用户不存在~");
        }

        // 密码错误
        String loginPwdHex = DigestUtils.md5DigestAsHex((loginUser.getPassword()).getBytes());
        String dbPwdHex = dbUser.getPassword();
        log.info("getPassword(): {}", loginUser.getPassword());
        log.info("loginPwdHex: {}", loginPwdHex);
        log.info("dbPwdHex: {}", dbPwdHex);
        if (!loginPwdHex.equals(dbPwdHex)) {
            throw new RuntimeException("用户名或密码错误~");
        }

        // 禁用
        if (dbUser.getStatus().equals(0)) {
            throw new RuntimeException("该用户被禁用~");
        }

        // 获取RoleLabel
        // Role role = roleMapper.selectById(dbUser.getRoleId());

        // 获取token
        Map<String, Object> claims = new HashMap<>();
        claims.put("id", dbUser.getId());
        claims.put("name", dbUser.getName());
        String token = jwtUtils.createToken(claims);

        LoginVO loginVO = LoginVO.builder()
                .id(dbUser.getId())
                .username(dbUser.getUsername())
                .name(dbUser.getName())
                .image(dbUser.getImage())
                .token(token)
                .build();

        return loginVO;
    }

    @Override
    public PageBean findByPageCondition(UserDTO userDTO) {
        Page<User> p = new Page<>(userDTO.getPage(), userDTO.getPageSize());
        getBaseMapper().findByPageCondition(p, userDTO);

        // 密码置空
        p.getRecords().forEach(user -> user.setPassword(null));

        PageBean pb = new PageBean(p.getTotal(), p.getRecords());

        return pb;
    }

    @Override
    public void add(User user) {
        String asHex = DigestUtils.md5DigestAsHex((user.getUsername() + "_mock").getBytes());
        user.setPassword(asHex);
        saveOrUpdate(user);
    }

    @Override
    public List<User> findByRoleLabel(String roleLabel) {
        return getBaseMapper().findByRoleLabel(roleLabel);
    }

    @Override
    public List<User> findByDeptId(Integer deptId) {
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ObjectUtils.isNotEmpty(deptId), User::getDeptId, deptId);

        return getBaseMapper().selectList(wrapper);
    }
}
