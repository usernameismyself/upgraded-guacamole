package com.example.trainDemo.pojo;

import lombok.Data;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class OrderInfo {
    private Integer id;
    private String orderNo;
    private Integer userId;
    private Integer trainId;
    private LocalDate ticketDate;
    private Integer ticketNum;
    private Integer orderStatus;
    private LocalDateTime createTime;

}
