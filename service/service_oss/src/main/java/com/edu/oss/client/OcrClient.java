package com.edu.oss.client;

import com.edu.commonutils.R;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Component
@FeignClient(name="service-ocr",fallback = OcrClientImpl.class)
public interface OcrClient {
    @PostMapping("/eduocr/ocr/recognize/{url}")
    public String getChar(@PathVariable(value = "url") String url);
}
