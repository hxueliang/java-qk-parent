package com.hxl.controller;

import com.hxl.common.Result;
import com.hxl.utils.OSSUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
public class UploadController {
    @Autowired
    private OSSUtils ossUtils;

    @PostMapping("/upload")
    public Result upload(MultipartFile file) throws Exception {
        String url = ossUtils.upload(file);
        return Result.ok("上传成功", url);
    }
}
