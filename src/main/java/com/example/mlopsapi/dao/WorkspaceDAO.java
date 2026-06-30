package com.example.mlopsapi.dao;

import com.example.mlopsapi.model.Workspace;
import java.util.ArrayList;
import java.util.List;

public class WorkspaceDAO {

    private static List<Workspace> workspaces = new ArrayList<>();

    static {
        workspaces.add(new Workspace(1, "AI Research", "Biniam Araya"));
        workspaces.add(new Workspace(2, "Data Analytics", "Abel Tesfaye"));
    }

    public List<Workspace> getAllWorkspaces() {
        return workspaces;
    }

}