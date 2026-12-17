package com.hxl.service.impl;

import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.hxl.mapper.BusinessMapper;
import com.hxl.pojo.Business;
import com.hxl.service.BusinessService;
import org.springframework.stereotype.Service;

@Service
public class BusinessServiceImpl extends ServiceImpl<BusinessMapper, Business> implements BusinessService {
}
