package com.edu.eduorder.controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.edu.commonutils.JwtUtils;
import com.edu.commonutils.R;
import com.edu.eduorder.entity.Order;
import com.edu.eduorder.service.OrderService;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.val;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * <p>
 * 订单 前端控制器
 * </p>
 *
 * @author testjava
 * @since 2022-02-27
 */
@RestController
@RequestMapping("/eduorder/order")
//@CrossOrigin
public class OrderController {

    @Autowired
    private OrderService orderService;

    //1 生成订单的方法
    @PostMapping("createOrder/{courseId}")
    public R saveOrder(@PathVariable String courseId, HttpServletRequest request) {
        //创建订单，返回订单号
        String orderNo =
                orderService.createOrders(courseId, JwtUtils.getMemberIdByJwtToken(request));
        return R.ok().data("orderId",orderNo);
    }

    //2 根据订单id查询订单信息
    @GetMapping("getOrderInfo/{orderId}")
    public R getOrderInfo(@PathVariable String orderId) {
        QueryWrapper<Order> wrapper = new QueryWrapper<>();
        wrapper.eq("order_no",orderId);
        Order order = orderService.getOne(wrapper);
        return R.ok().data("item",order);
    }

    //根据课程id和用户id查询订单表中订单状态
    @GetMapping("isBuyCourse/{courseId}/{memberId}")
    public boolean isBuyCourse(@PathVariable String courseId,@PathVariable String memberId) {
        QueryWrapper<Order> wrapper = new QueryWrapper<>();
        wrapper.eq("course_id",courseId);
        wrapper.eq("member_id",memberId);
        wrapper.eq("status",1);//支付状态 1代表已经支付
        int count = orderService.count(wrapper);
        if(count>0) { //已经支付
            return true;
        } else {
            return false;
        }
    }
    @ApiOperation(value = "所有订单列表")
    @GetMapping("getAllOrderInfo")
    public R getAllOrderInfo(){
        List<Order> list = orderService.list(null);
        return R.ok().data("orders",list);
    }

    @DeleteMapping("deleteOrder/{id}")
    public R deleteOrderById(@ApiParam(name = "", value = "订单id", required = true) @PathVariable String id){
//        QueryWrapper<Order> wrapper=new QueryWrapper<>();
//        wrapper.eq("id",id);
        boolean flag = orderService.removeById(id);
        if(flag){
            return R.ok();
        }else {
            return R.error();
        }

    }

    @PutMapping("updateOrder")
    public R updateOrderInfo(@PathVariable Order order){
        boolean flag = orderService.updateById(order);
        if(flag){
            return R.ok();
        }else {
            return R.error();
        }
    }

    @GetMapping("getPageOrder/{page}/{limit}")
    public R getPageOrderInfo(@PathVariable Long page,@PathVariable Long limit,Order order){
        Page<Order> objectPage = new Page<>(page, limit);
        QueryWrapper<Order> wrapper = new QueryWrapper<>();
        if(!StringUtils.isEmpty(order.getOrderNo())){
            wrapper.eq("orderNo",order.getOrderNo());
        }
        IPage page1 = orderService.page(objectPage, wrapper);
        long total = page1.getTotal();
        List<Order> records = page1.getRecords();
        return R.ok().data("total",total).data("records",records);
    }
}

