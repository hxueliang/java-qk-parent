package com.hxl.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.hxl.common.PageBean;
import com.hxl.dto.UserDTO;
import com.hxl.pojo.User;
import com.hxl.vo.LoginVO;

import java.util.List;

public interface UserService extends IService<User> {
    PageBean findByPageCondition(UserDTO userDTO);

    void add(User user);

    List<User> findByRoleLabel(String roleLabel);

    List<User> findByDeptId(Integer deptId);

    LoginVO login(User user);
}
