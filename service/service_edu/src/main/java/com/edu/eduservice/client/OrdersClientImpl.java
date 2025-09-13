package com.edu.eduservice.client;

import com.edu.commonutils.vo.UcenterMemberPay;
import org.springframework.stereotype.Component;


@Component
public class OrdersClientImpl implements OrdersClient {

    @Override
    public boolean isBuyCourse(String courseId, String memberId) {
        System.out.println("获取订单信息信息出错了");
        return false;
    }
}

