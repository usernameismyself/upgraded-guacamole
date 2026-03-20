package com.example.trainDemo.service.impl;

import com.example.trainDemo.mapper.OrderInfoMapper;
import com.example.trainDemo.pojo.OrderInfo;
import com.example.trainDemo.service.OrderInfoService;
import com.example.trainDemo.service.TicketStockService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class OrderInfoServiceImpl implements OrderInfoService {
    @Autowired
    private OrderInfoMapper orderInfoMapper;
    @Autowired
    private TicketStockService ticketStockService;
    
    @Override
    public List<OrderInfo> list() {
        return orderInfoMapper.list();
    }

    @Override
    public void addOrderInfo(OrderInfo orderInfo) {
        orderInfoMapper.addOrderInfo(orderInfo);
    }

    @Override
    public List<OrderInfo> listByUserId(Integer userId) {
        return orderInfoMapper.listByUserId(userId);
    }

    @Override
    public boolean refundOrderInfo(String orderNo, Integer userId) {
        OrderInfo order = orderInfoMapper.selectByOrderNo(orderNo);
        if (order == null) {
            return false;
        }


        if (!userId.equals(order.getUserId())) {
            return false;
        }


        if (1 == order.getOrderStatus()) {
            return false;
        }


        try {
            ticketStockService.refundTrainStock(order.getTrainId(), order.getTicketNum(), userId);
        } catch (Exception e) {
            log.error("退票更新库存失败，订单号：{}", orderNo, e);
            return false;
        }


        OrderInfo updateOrder = new OrderInfo();
        updateOrder.setId(order.getId());
        updateOrder.setOrderStatus(1);
        int updateCount = orderInfoMapper.updateById(updateOrder);

        return updateCount > 0;
    }
}
