package com.example.trainDemo.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDate;

@Data
@TableName(value = "ticket_stock", schema = "javaDemo")
public class TicketStock {
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;
    private Integer trainId;
    private LocalDate ticketDate;
    @TableField(value = "surplus_tickets", exist = true)
    private Integer surplusTickets;
    private String trainNo;
}
