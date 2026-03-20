package com.example.trainDemo.service;

import com.example.trainDemo.pojo.Result;
import com.example.trainDemo.pojo.TicketStock;

import java.util.List;

public interface TicketStockService {
    List<TicketStock> trainStock();


    String buyTrainStock(Integer id, Integer num, Integer userId);


    String refundTrainStock(Integer id, Integer num, Integer userId);
}
