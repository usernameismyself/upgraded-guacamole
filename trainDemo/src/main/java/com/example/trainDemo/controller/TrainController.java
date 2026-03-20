package com.example.trainDemo.controller;

import com.example.trainDemo.pojo.Result;
import com.example.trainDemo.pojo.Train;
import com.example.trainDemo.service.TrainService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/train")
public class TrainController {
    @Autowired
    private TrainService trainService;

    @GetMapping("/list")
    public Map<String, Object> getAllTrains() {
        Map<String, Object> result = new HashMap<>();
        List<Train> trainList = trainService.getAllTrainsList();
        result.put("data", trainList);
        return result;
    }

    @GetMapping("/detail")
    public Map<String, Object> getTrainDetail(@RequestParam("trainNo") String trainNo) {
        Map<String, Object> result = new HashMap<>();

        try {
            Train train = trainService.getTrainDetail(trainNo);

            if (train != null) {
                result.put("code", 1);
                result.put("msg", "查询成功");
                result.put("data", train);
            } else {
                result.put("msg", "未找到该车次");
                result.put("code", 0);
                result.put("data", null);
            }
        } catch (Exception e) {
            result.put("msg", "查询失败");
            result.put("code", 0);
            result.put("data", null);
        }
        return result;
    }

    @GetMapping("/search")
    public Result searchTrains(
            @RequestParam(required = false) String startStation,
            @RequestParam(required = false) String endStation
    ) {
        try {
            List<Train> trainList = trainService.searchTrains(startStation, endStation);
            return Result.success(trainList);
        } catch (Exception e) {
            log.error("查询车次失败", e);
            return Result.error("查询失败，请重试");
        }
    }

}
