package com.edu.articleservice.client;

import com.edu.commonutils.vo.UcenterMemberPay;
import org.springframework.stereotype.Component;


@Component
public class UcenterClientImpl implements UcenterClient {
        @Override
        public UcenterMemberPay getUcenterPay(String memberId) {
            System.out.println("获取用户信息出错了");
            return null;
        }
    }

