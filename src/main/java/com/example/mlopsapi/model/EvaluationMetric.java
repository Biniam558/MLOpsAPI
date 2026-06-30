package com.example.mlopsapi.model;

public class EvaluationMetric {

    private String id;
    private String modelId;
    private double accuracy;
    private double precision;

    public EvaluationMetric() {
    }

    public EvaluationMetric(String id, String modelId, double accuracy, double precision) {
        this.id = id;
        this.modelId = modelId;
        this.accuracy = accuracy;
        this.precision = precision;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getModelId() {
        return modelId;
    }

    public void setModelId(String modelId) {
        this.modelId = modelId;
    }

    public double getAccuracy() {
        return accuracy;
    }

    public void setAccuracy(double accuracy) {
        this.accuracy = accuracy;
    }

    public double getPrecision() {
        return precision;
    }

    public void setPrecision(double precision) {
        this.precision = precision;
    }

}