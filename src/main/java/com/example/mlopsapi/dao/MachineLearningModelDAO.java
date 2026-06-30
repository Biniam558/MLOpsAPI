package com.example.mlopsapi.dao;

import com.example.mlopsapi.model.MachineLearningModel;
import java.util.ArrayList;
import java.util.List;

public class MachineLearningModelDAO {

    private static List<MachineLearningModel> models = new ArrayList<>();

    static {

        models.add(new MachineLearningModel(
                "M001",
                "Customer Churn Predictor",
                "Random Forest",
                "WS001"));

        models.add(new MachineLearningModel(
                "M002",
                "Sales Forecast",
                "Linear Regression",
                "WS002"));

    }

    public List<MachineLearningModel> getAllModels() {
        return models;
    }

    public MachineLearningModel getModelById(String id) {

        for (MachineLearningModel model : models) {

            if (model.getId().equals(id)) {
                return model;
            }

        }

        return null;
    }

    public void addModel(MachineLearningModel model) {
        models.add(model);
    }

    public boolean updateModel(String id, MachineLearningModel updatedModel) {

        for (int i = 0; i < models.size(); i++) {

            if (models.get(i).getId().equals(id)) {

                models.set(i, updatedModel);
                return true;

            }

        }

        return false;
    }

    public boolean deleteModel(String id) {

        for (int i = 0; i < models.size(); i++) {

            if (models.get(i).getId().equals(id)) {

                models.remove(i);
                return true;

            }

        }

        return false;
    }

}