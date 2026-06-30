package com.example.mlopsapi.model;

public class MachineLearningModel {

    private String id;
    private String name;
    private String algorithm;
    private String workspaceId;

    public MachineLearningModel() {
    }

    public MachineLearningModel(String id, String name, String algorithm, String workspaceId) {
        this.id = id;
        this.name = name;
        this.algorithm = algorithm;
        this.workspaceId = workspaceId;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAlgorithm() {
        return algorithm;
    }

    public void setAlgorithm(String algorithm) {
        this.algorithm = algorithm;
    }

    public String getWorkspaceId() {
        return workspaceId;
    }

    public void setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
    }

}