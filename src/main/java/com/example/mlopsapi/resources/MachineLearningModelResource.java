package com.example.mlopsapi.resources;

import com.example.mlopsapi.dao.MachineLearningModelDAO;
import com.example.mlopsapi.model.MachineLearningModel;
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

@Path("/models")
public class MachineLearningModelResource {

    private MachineLearningModelDAO dao = new MachineLearningModelDAO();

    // GET All Models
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<MachineLearningModel> getModels() {
        return dao.getAllModels();
    }

    // GET Model by ID
    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getModelById(@PathParam("id") String id) {

        MachineLearningModel model = dao.getModelById(id);

        if (model != null) {
            return Response.ok(model).build();
        } else {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
    }

    // POST
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public Response addModel(MachineLearningModel model) {

        dao.addModel(model);

        return Response.status(Response.Status.CREATED).build();
    }

    // PUT
    @PUT
    @Path("/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response updateModel(@PathParam("id") String id,
                                MachineLearningModel model) {

        boolean updated = dao.updateModel(id, model);

        if (updated) {
            return Response.ok().build();
        } else {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
    }

    // DELETE
    @DELETE
    @Path("/{id}")
    public Response deleteModel(@PathParam("id") String id) {

        boolean deleted = dao.deleteModel(id);

        if (deleted) {
            return Response.ok().build();
        } else {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
    }

}