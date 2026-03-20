package com.example.trainDemo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.trainDemo.pojo.OrderInfo; // 确认你的实体类路径
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface OrderInfoMapper {
    @Select("select * from order_info where user_id = #{userId}")
    List<OrderInfo> list();

    @Insert("insert into order_info (order_no, user_id, train_id, ticket_date, ticket_num, order_status, create_time) values (#{orderNo}, #{userId}, #{trainId}, #{ticketDate}, #{ticketNum}, #{orderStatus}, #{createTime})")
    void addOrderInfo(OrderInfo orderInfo);


    @Insert("insert into order_info (order_no, user_id, train_id, ticket_date, ticket_num, order_status, create_time) values (#{orderNo}, #{userId}, #{trainId}, #{ticketDate}, #{ticketNum}, #{orderStatus}, #{createTime})")
    void refundOrderInfo(OrderInfo orderInfo);


    @Select("SELECT * FROM order_info WHERE user_id = #{userId}")
    List<OrderInfo> listByUserId(Integer userId);

    @Update("UPDATE order_info SET order_status = #{orderStatus} WHERE id = #{id}")
    int updateById(OrderInfo updateOrder);

    @Select("SELECT * FROM order_info WHERE order_no = #{orderNo}")
    OrderInfo selectByOrderNo(@Param("orderNo") String orderNo);
}