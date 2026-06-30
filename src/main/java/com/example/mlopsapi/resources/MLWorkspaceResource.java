package com.example.mlopsapi.resources;

import com.example.mlopsapi.dao.MLWorkspaceDAO;
import com.example.mlopsapi.model.MLWorkspace;
import java.util.List;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.PUT;
import javax.ws.rs.DELETE;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Consumes;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

@Path("/mlworkspaces")
public class MLWorkspaceResource {

    private MLWorkspaceDAO dao = new MLWorkspaceDAO();

    // GET All Workspaces
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<MLWorkspace> getWorkspaces() {
        return dao.getAllWorkspaces();
    }

    // GET Workspace by ID
    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getWorkspaceById(@PathParam("id") String id) {

        MLWorkspace workspace = dao.getWorkspaceById(id);

        if (workspace != null) {
            return Response.ok(workspace).build();
        } else {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
    }

    // POST
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public Response addWorkspace(MLWorkspace workspace) {

        dao.addWorkspace(workspace);

        return Response.status(Response.Status.CREATED).build();
    }

    // PUT
    @PUT
    @Path("/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response updateWorkspace(@PathParam("id") String id,
                                    MLWorkspace workspace) {

        boolean updated = dao.updateWorkspace(id, workspace);

        if (updated) {
            return Response.ok().build();
        } else {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
    }

    // DELETE
    @DELETE
    @Path("/{id}")
    public Response deleteWorkspace(@PathParam("id") String id) {

        boolean deleted = dao.deleteWorkspace(id);

        if (deleted) {
            return Response.ok().build();
        } else {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
    }
}