package com.example.mlopsapi.dao;

import com.example.mlopsapi.model.MLWorkspace;
import java.util.ArrayList;
import java.util.List;

public class MLWorkspaceDAO {

    private static List<MLWorkspace> workspaces = new ArrayList<>();

    static {
        MLWorkspace w1 = new MLWorkspace("WS001", "AI Research", 100);
        w1.getModelIds().add("M001");

        MLWorkspace w2 = new MLWorkspace("WS002", "Data Analytics", 200);
        w2.getModelIds().add("M002");

        workspaces.add(w1);
        workspaces.add(w2);
    }

    // GET All Workspaces
    public List<MLWorkspace> getAllWorkspaces() {
        return workspaces;
    }

    // GET Workspace by ID
    public MLWorkspace getWorkspaceById(String id) {

        for (MLWorkspace workspace : workspaces) {

            if (workspace.getId().equals(id)) {
                return workspace;
            }

        }

        return null;
    }

    // POST
    public void addWorkspace(MLWorkspace workspace) {
        workspaces.add(workspace);
    }

    // PUT
    public boolean updateWorkspace(String id, MLWorkspace updatedWorkspace) {

        for (int i = 0; i < workspaces.size(); i++) {

            if (workspaces.get(i).getId().equals(id)) {

                workspaces.set(i, updatedWorkspace);
                return true;

            }

        }

        return false;
    }

  //delet part
    public boolean deleteWorkspace(String id) {

        for (int i = 0; i < workspaces.size(); i++) {

            if (workspaces.get(i).getId().equals(id)) {

                workspaces.remove(i);
                return true;

            }

        }

        return false;
    }
}