package com.footballmanager.controller;

import com.footballmanager.dao.PerformanceDAO;
import com.footballmanager.model.PerformanceModel;

import java.util.List;

public class PerformanceController {

    private PerformanceDAO performanceDAO =
            new PerformanceDAO();


    // SAVE / UPDATE
    public boolean updatePerformance(
            String playerName,
            String position,
            int goals,
            int assists,
            double rating,
            String attendance,
            String remarks
    ) {

        return performanceDAO.savePerformance(
                playerName,
                position,
                goals,
                assists,
                rating,
                attendance,
                remarks
        );
    }


    // GET ONE PLAYER PERFORMANCE
    public PerformanceModel getPerformance(
            String playerName
    ) {

        return performanceDAO.getPerformance(
                playerName
        );
    }


    // GET ALL PERFORMANCE
    public List<PerformanceModel> getAllPerformance() {

        return performanceDAO.getAllPerformance();
    }
}