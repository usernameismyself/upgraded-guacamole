package com.example.trainDemo.service;

import com.example.trainDemo.pojo.OrderInfo;

import java.util.List;

public interface OrderInfoService {
    List<OrderInfo> list();

    void addOrderInfo(OrderInfo orderInfo);
    

    List<OrderInfo> listByUserId(Integer userId);

    boolean refundOrderInfo(String orderNo, Integer userId);
}
