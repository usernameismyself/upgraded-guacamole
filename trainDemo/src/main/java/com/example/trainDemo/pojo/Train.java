package com.example.trainDemo.pojo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Train {
    private Integer id;
    private String trainNo;
    private String startStation;
    private String endStation;
    private LocalDateTime startTime;
    private LocalDateTime endTime;

    private Integer surplusTicket;
}
