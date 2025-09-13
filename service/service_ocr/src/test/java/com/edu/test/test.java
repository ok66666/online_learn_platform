package com.edu.test;



import com.aliyun.tea.*;
import com.aliyun.ocr_api20210707.*;
import com.aliyun.ocr_api20210707.models.*;
import com.aliyun.teaopenapi.*;
import com.aliyun.teaopenapi.models.*;
import com.aliyun.teautil.Common;
import lombok.val;

public class test {



    /**
     * 使用AK&SK初始化账号Client
     * @param accessKeyId
     * @param accessKeySecret
     * @return Client
     * @throws Exception
     */
    public static com.aliyun.ocr_api20210707.Client createClient(String accessKeyId, String accessKeySecret) throws Exception {
        Config config = new Config()
                // 您的AccessKey ID
                .setAccessKeyId("")
                // 您的AccessKey Secret
                .setAccessKeySecret("");
        // 访问的域名
        config.endpoint = "ocr-api.cn-hangzhou.aliyuncs.com";
        return new com.aliyun.ocr_api20210707.Client(config);
    }

    public static void main(String[] args_) throws Exception {
        java.util.List<String> args = java.util.Arrays.asList(args_);
        com.aliyun.ocr_api20210707.Client client = test.createClient("accessKeyId", "accessKeySecret");
        RecognizeGeneralRequest recognizeGeneralRequest = new RecognizeGeneralRequest()
                .setUrl("https://online-teach-file.oss-cn-beijing.aliyuncs.com/cms/2019/11/14/297acd3b-b592-4cfb-a446-a28310369675.jpg");

                        client.recognizeGeneral(recognizeGeneralRequest);
              RecognizeGeneralResponse resp = client.recognizeGeneral(recognizeGeneralRequest);
        String s = Common.toJSONString(TeaModel.buildMap(resp));

    }
}
