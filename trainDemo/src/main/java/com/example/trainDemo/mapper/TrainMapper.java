package com.example.trainDemo.mapper;

import com.example.trainDemo.pojo.Train;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface TrainMapper  {
    // 核心修复：关联条件从 train_no 改为 train_id
    @Select("SELECT " +
            "t.id, " +
            "t.train_no AS trainNo, " +  // 车次编号映射到实体类
            "t.start_station AS startStation, " +
            "t.end_station AS endStation, " +
            "t.start_time AS startTime, " +
            "t.end_time AS endTime, " +
            "IFNULL(ts.surplus_tickets, 0) AS surplusTicket " +  // 余票字段，无数据显示0
            "FROM train t " +
            "LEFT JOIN ticket_stock ts ON t.id = ts.train_id " +  // 关键：用 train_id 关联
            "ORDER BY t.start_time ASC")
    List<Train> getAllTrainsList();

    // 详情查询同步修复
    @Select("SELECT " +
            "t.id, " +
            "t.train_no AS trainNo, " +
            "t.start_station AS startStation, " +
            "t.end_station AS endStation, " +
            "t.start_time AS startTime, " +
            "t.end_time AS endTime, " +
            "IFNULL(ts.surplus_tickets, 0) AS surplusTicket " +
            "FROM train t " +
            "LEFT JOIN ticket_stock ts ON t.id = ts.train_id " +  // 同样改为 train_id 关联
            "WHERE t.train_no = #{trainNo}")
    Train getTrainDetail(String trainNo);

    // 车次查询（模糊匹配）
    @Select("SELECT " +
            "t.id, " +
            "t.train_no AS trainNo, " +
            "t.start_station AS startStation, " +
            "t.end_station AS endStation, " +
            "t.start_time AS startTime, " +
            "t.end_time AS endTime, " +
            "IFNULL(ts.surplus_tickets, 0) AS surplusTicket " +
            "FROM train t " +
            "LEFT JOIN ticket_stock ts ON t.id = ts.train_id " +
            "WHERE " +
            "(#{startStation} IS NULL OR t.start_station LIKE CONCAT('%', #{startStation}, '%')) AND " +
            "(#{endStation} IS NULL OR t.end_station LIKE CONCAT('%', #{endStation}, '%')) " +
            "ORDER BY t.start_time ASC")
    List<Train> searchTrains(
            @org.apache.ibatis.annotations.Param("startStation") String startStation,
            @org.apache.ibatis.annotations.Param("endStation") String endStation
    );
}