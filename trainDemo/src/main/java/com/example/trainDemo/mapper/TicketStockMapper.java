package com.example.trainDemo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.trainDemo.pojo.TicketStock;
import com.example.trainDemo.pojo.Train;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface TicketStockMapper {
    List<TicketStock> trainStock();

    @Select("select surplus_tickets from ticket_stock where id = #{id}")
    TicketStock selectById(Integer id);


    @Update("update ticket_stock set surplus_tickets = surplus_tickets + #{num} where id = #{id}")
    int updateById(Integer id, Integer num);
}
