package com.edu.ocr.controller;

import com.edu.commonutils.R;
import com.edu.ocr.service.OcrService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/eduocr/ocr")
public class OcrController {
    @Autowired
    private  OcrService ocrService;

        @PostMapping("recognize")
        public R getChar(MultipartFile file) throws Exception {

        String item = ocrService.characterRecognize(file);
        return R.ok().data("item",item);
    }


}
