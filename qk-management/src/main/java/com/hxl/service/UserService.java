package com.hxl.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.hxl.common.PageBean;
import com.hxl.dto.UserDTO;
import com.hxl.pojo.User;

public interface UserService extends IService<User> {
    PageBean findByPageCondition(UserDTO userDTO);

    int findByPageConditionCount(UserDTO userDTO);
}
