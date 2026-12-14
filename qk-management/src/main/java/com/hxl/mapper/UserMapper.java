package com.hxl.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hxl.dto.UserDTO;
import com.hxl.pojo.User;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface UserMapper extends BaseMapper<User> {
    Page<User> findByPageCondition(Page<User> page, UserDTO userDTO);

    List<User> findByRoleLabel(String roleLabel);

    User findByUsername(String username);
}
