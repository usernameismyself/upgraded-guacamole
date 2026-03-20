package com.example.trainDemo.controller;

import com.example.trainDemo.pojo.Result;
import com.example.trainDemo.pojo.TicketStock;
import com.example.trainDemo.service.TicketStockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/trainStock")
public class TicketStockController {
    @Autowired
    private TicketStockService ticketStockService;

    @GetMapping
    public Result trainStock() {
        List<TicketStock> trainList = ticketStockService.trainStock();
        return Result.success(trainList);
    }

    @PostMapping("/buy")
    public Result updateTrainStock(@RequestParam Integer id, @RequestParam Integer num, @RequestParam Integer userId) {
        try {
            String msg = ticketStockService.buyTrainStock(id, num, userId);
            return Result.success(msg);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/refund")
    public Result refundTrainStock(@RequestParam Integer id, @RequestParam Integer num, @RequestParam Integer userId) {
        try {
            String msg = ticketStockService.refundTrainStock(id, num, userId);
            return Result.success(msg);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}