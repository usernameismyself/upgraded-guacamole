package com.example.trainDemo.service.impl;

import com.example.trainDemo.mapper.TrainMapper;
import com.example.trainDemo.pojo.Train;
import com.example.trainDemo.service.TrainService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrainServiceImpl implements TrainService {
    @Autowired
    private TrainMapper trainMapper;
    @Override
    public List<Train> getAllTrainsList() {
        return trainMapper.getAllTrainsList();
    }

    @Override
    public Train getTrainDetail(String trainNo) {
        return trainMapper.getTrainDetail(trainNo);
    }

    @Override
    public List<Train> searchTrains(String startStation, String endStation) {
        return trainMapper.searchTrains(startStation, endStation);
    }
}
