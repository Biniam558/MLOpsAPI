package com.example.mlopsapi.resources;

import com.example.mlopsapi.dao.WorkspaceDAO;
import com.example.mlopsapi.model.Workspace;
import java.util.List;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

@Path("/workspaces")
public class WorkspaceResource {

    private WorkspaceDAO dao = new WorkspaceDAO();

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Workspace> getWorkspaces() {
        return dao.getAllWorkspaces();
    }

}