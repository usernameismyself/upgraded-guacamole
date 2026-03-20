package com.example.trainDemo.service.impl;
import com.example.trainDemo.mapper.OrderInfoMapper;
import com.example.trainDemo.mapper.TicketStockMapper;
import com.example.trainDemo.pojo.OrderInfo;
import com.example.trainDemo.pojo.Result;
import com.example.trainDemo.pojo.TicketStock;
import com.example.trainDemo.service.TicketStockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TicketStockServiceImpl implements TicketStockService {
    @Autowired
    private TicketStockMapper ticketStockMapper;
    @Autowired
    private OrderInfoMapper orderInfoMapper;
    @Override
    public List<TicketStock> trainStock() {
        return ticketStockMapper.trainStock();
    }

    @Override
    public String buyTrainStock(Integer id, Integer num, Integer userId) {
        TicketStock ticketStock = ticketStockMapper.selectById(id);
        if(ticketStock == null)
            return "购票失败，没有该票";

        if(ticketStock.getSurplusTickets() <= 0)
            return "购票失败，该票已售完";

        if(ticketStock.getSurplusTickets() < num)
            return "购票失败，该票余票不足";

        int afterNum = ticketStock.getSurplusTickets() - num;
        ticketStock.setSurplusTickets(afterNum);
        int updateNum = ticketStockMapper.updateById(id, -num);
        if(updateNum > 0){
            OrderInfo orderInfo = new OrderInfo();
            orderInfo.setOrderNo("TRAIN_"+System.currentTimeMillis());
            orderInfo.setUserId(userId);
            orderInfo.setTrainId(id);
            orderInfo.setTicketNum(num);
            orderInfo.setOrderStatus(0);
            orderInfo.setTicketDate(java.time.LocalDate.now());
            orderInfo.setCreateTime(LocalDateTime.now());
            orderInfoMapper.addOrderInfo(orderInfo);
        }
        if(afterNum > 0)
            return "购票成功，当前余票为："+ afterNum;
        else
            return "购票失败";


    }

    @Override
    public String refundTrainStock(Integer id, Integer num, Integer userId) {
        TicketStock ticketStock = ticketStockMapper.selectById(id);
        if(ticketStock == null)
            return "退票失败，没有该票";
        int afterNum = ticketStock.getSurplusTickets() + num;
        ticketStock.setSurplusTickets(afterNum);
        ticketStockMapper.updateById(id, num);
        return "退票成功，当前余票为："+ afterNum;
    }


}
