package com.edu.oss.controller;

import com.edu.oss.client.OcrClient;
import com.edu.oss.service.OssService;
import com.edu.commonutils.R;
import lombok.val;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;


@RestController
@RequestMapping("/eduoss/fileoss")
//@CrossOrigin
public class OssController {

    @Autowired
    private OssService ossService;

    @Autowired
    private OcrClient ocrClient;

    @PostMapping
    public R uploadOssFile(MultipartFile file){

         String url =ossService.uploadFileAvatar(file);
         return R.ok().data("url",url);
    }

    @PostMapping("ocruser")
    public R ocrFile (MultipartFile file){
        String url =ossService.uploadFileAvatar(file);
        String aChar = ocrClient.getChar(url);
        return R.ok().data("char",aChar);
    }
}

