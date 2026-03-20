package com.example.trainDemo.controller;

import com.example.trainDemo.pojo.OrderInfo;
import com.example.trainDemo.pojo.Result;
import com.example.trainDemo.pojo.User;
import com.example.trainDemo.service.OrderInfoService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpSession;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/orderInfo")
public class OrderInfoController {

    @Autowired
    private OrderInfoService orderInfoService;

    @GetMapping
    public Result orderInfo() {
        List<OrderInfo> orderInfoList = orderInfoService.list();
        return Result.success(orderInfoList);
    }

    @GetMapping("/my")
    public Result getMyOrders(HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return Result.error("未登录，请先登录");
        }

        Integer userId = user.getId();
        log.info("当前登录用户ID: {}, 正在查询其订单...", userId);

        List<OrderInfo> myOrders = orderInfoService.listByUserId(userId);
        return Result.success(myOrders);
    }

    @GetMapping("/listByUserId")
    public Result listByUserId(@RequestParam Integer userId) {
        List<OrderInfo> orderList = orderInfoService.listByUserId(userId);
        return Result.success(orderList);
    }

    @GetMapping("/add")
    public Result addOrderInfo(OrderInfo orderInfo) {
        orderInfoService.addOrderInfo(orderInfo);
        return Result.success("订单创建成功");
    }

    @GetMapping("/refund")
    public Result refundOrderInfo(
            @RequestParam String orderNo,
            HttpSession session
    ) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return Result.error("未登录，无法退票");
        }
        Integer userId = user.getId();

        if (orderNo == null || orderNo.trim().isEmpty()) {
            return Result.error("订单号不能为空");
        }
        log.info("用户{}申请退票，订单号：{}", userId, orderNo);

        try {
            boolean refundSuccess = orderInfoService.refundOrderInfo(orderNo, userId);

            if (refundSuccess) {
                return Result.success("退票成功");
            } else {
                return Result.error("退票失败：订单不存在/已退票/非本人订单");
            }
        } catch (Exception e) {
            log.error("退票失败，订单号：{}，异常信息：", orderNo, e);
            return Result.error("退票失败：服务器处理异常");
        }
    }
}