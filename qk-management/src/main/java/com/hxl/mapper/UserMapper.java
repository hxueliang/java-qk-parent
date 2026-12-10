package com.hxl.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hxl.dto.UserDTO;
import com.hxl.pojo.User;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface UserMapper extends BaseMapper<User> {
    List<User> findByPageCondition(UserDTO userDTO);

    int findByPageConditionCount(UserDTO userDTO);

}
