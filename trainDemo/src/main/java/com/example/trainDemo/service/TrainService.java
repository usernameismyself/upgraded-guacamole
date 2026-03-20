package com.example.trainDemo.service;

import com.example.trainDemo.pojo.Train;

import java.util.List;

public interface TrainService {
    List<Train> getAllTrainsList();

    Train getTrainDetail(String trainNo);

    List<Train> searchTrains(String startStation, String endStation);
}
