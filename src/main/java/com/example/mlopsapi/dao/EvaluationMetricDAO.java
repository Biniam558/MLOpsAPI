package com.example.mlopsapi.dao;

import com.example.mlopsapi.model.EvaluationMetric;
import java.util.ArrayList;
import java.util.List;

public class EvaluationMetricDAO {

    private static List<EvaluationMetric> metrics = new ArrayList<>();

    static {

        metrics.add(new EvaluationMetric(
                "E001",
                "M001",
                95.6,
                94.2));

        metrics.add(new EvaluationMetric(
                "E002",
                "M002",
                91.8,
                90.5));
    }

    // GET All
    public List<EvaluationMetric> getAllMetrics() {
        return metrics;
    }

    // GET by ID
    public EvaluationMetric getMetricById(String id) {

        for (EvaluationMetric metric : metrics) {

            if (metric.getId().equals(id)) {
                return metric;
            }

        }

        return null;
    }

    // POST
    public void addMetric(EvaluationMetric metric) {
        metrics.add(metric);
    }

    // PUT
    public boolean updateMetric(String id, EvaluationMetric updatedMetric) {

        for (int i = 0; i < metrics.size(); i++) {

            if (metrics.get(i).getId().equals(id)) {

                metrics.set(i, updatedMetric);
                return true;

            }

        }

        return false;
    }

    // DELETE
    public boolean deleteMetric(String id) {

        for (int i = 0; i < metrics.size(); i++) {

            if (metrics.get(i).getId().equals(id)) {

                metrics.remove(i);
                return true;

            }

        }

        return false;
    }

}