package com.edu.ocr.service.impl;

//import com.aliyun.auth.credentials.Credential;
//import com.aliyun.auth.credentials.provider.StaticCredentialProvider;
//import com.aliyun.sdk.service.ocr_api20210707.models.*;
//import com.aliyun.sdk.service.ocr_api20210707.*;
//import com.google.gson.Gson;
//import darabonba.core.client.ClientOverrideConfiguration;

import java.io.*;
import java.util.Map;

import com.alibaba.fastjson.JSONObject;
import com.aliyun.ocr_api20210707.models.RecognizeGeneralRequest;
import com.aliyun.ocr_api20210707.models.RecognizeGeneralResponse;
import com.aliyun.tea.TeaModel;
import com.aliyun.teautil.Common;
import com.edu.ocr.service.OcrService;
import com.edu.ocr.utils.ConstantOcrUtils;
import com.edu.ocr.utils.OcrClient;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class OcrServiceImpl implements OcrService {
    @Override
    public String characterRecognize( MultipartFile file)  {
        try {
            String absoluteFile = approvalFile(file);
//            System.out.println(file1);
//            String absolute = file1.getAbsolutePath();
//            String path = file1.getPath();
//            String canonicalPath = file1.getCanonicalPath();
//
//            String s="\\MyFileName.jpg";
//            String absoluteFile=absolute + file1.getName();
            com.aliyun.ocr_api20210707.Client client = OcrClient.ocrClient(ConstantOcrUtils.ACCESS_KEY_ID,ConstantOcrUtils.ACCESS_KEY_SECRET);
            java.io.InputStream bodySyream = com.aliyun.darabonba.stream.Client.readFromFilePath(absoluteFile);
        RecognizeGeneralRequest recognizeGeneralRequest = new RecognizeGeneralRequest()
                .setBody(bodySyream);
//                  .setUrl(url);
//        client.recognizeGeneral(recognizeGeneralRequest);
        RecognizeGeneralResponse resp = client.recognizeGeneral(recognizeGeneralRequest);
        String sa = Common.toJSONString(TeaModel.buildMap(resp));

        Object parse = JSONObject.parse(sa);
        System.out.println(parse);
        Map<String,Object> stringObjectMap =(Map)parse;
            System.out.println(stringObjectMap);
            String data1 = stringObjectMap.get("body").toString();

            Object parse1 = JSONObject.parse(data1);
            Map<String,Object> dd = (Map)parse1;
            String data2 = dd.get("Data").toString();

            Object jsonObj = JSONObject.parse(data2);
            Map<String,String> sObj = (Map)jsonObj;
            String content = sObj.get("content").toString();
            System.out.println(content);
            return content;
        }catch(Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * MultipartFile 转 File
     *
     * @param file
     * @throws Exception
     */
    public static File multipartFileToFile(MultipartFile file) throws Exception {

        File toFile = null;
        if (file.equals("") || file.getSize() <= 0) {
            file = null;
        } else {
            InputStream ins = null;
            ins = file.getInputStream();
            toFile = new File(file.getOriginalFilename());
            inputStreamToFile(ins, toFile);
            ins.close();
        }
        return toFile;
    }
    //获取流文件
    private static void inputStreamToFile(InputStream ins, File file) {
        try {
            OutputStream os = new FileOutputStream(file);
            int bytesRead = 0;
            byte[] buffer = new byte[8192];
            while ((bytesRead = ins.read(buffer, 0, 8192)) != -1) {
                os.write(buffer, 0, bytesRead);
            }
            os.close();
            ins.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    /**
     * 删除本地临时文件
     * @param file
     */
    public static void delteTempFile(File file) {
        if (file != null) {
            File del = new File(file.toURI());
            del.delete();
        }
    }

    public static String approvalFile(MultipartFile filecontent) {
        OutputStream os = null;
        InputStream inputStream = null;
        String fileName = null;
        try {
            inputStream = filecontent.getInputStream();
            fileName = filecontent.getOriginalFilename();
//            log.info("fileName="+fileName);
        } catch (IOException e) {
            e.printStackTrace();
        }
        try {
            String path = "D:\\IdeaIU-2019_x64\\project\\xueyuan_parent\\ocrtest";
            // 2、保存到临时文件
            // 1K的数据缓冲
            byte[] bs = new byte[1024];
            // 读取到的数据长度
            int len;
            // 输出的文件流保存到本地文件
            File tempFile = new File(path);
            if (!tempFile.exists()) {
                tempFile.mkdirs();
            }
            os = new FileOutputStream(tempFile.getPath() + File.separator + "MyFileName.jpg");
            // 开始读取
            while ((len = inputStream.read(bs)) != -1) {
                os.write(bs, 0, len);
            }
            return tempFile.getPath() + File.separator + "MyFileName.jpg";
        } catch (IOException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // 完毕，关闭所有链接
            try {
                os.close();
                inputStream.close();

            } catch (IOException e) {
                e.printStackTrace();
            }
        }


        return null;
    }
}


