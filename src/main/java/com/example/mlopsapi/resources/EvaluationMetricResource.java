package com.example.mlopsapi.resources;

import com.example.mlopsapi.dao.EvaluationMetricDAO;
import com.example.mlopsapi.model.EvaluationMetric;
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

@Path("/metrics")
public class EvaluationMetricResource {

    private EvaluationMetricDAO dao = new EvaluationMetricDAO();

    // GET All
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<EvaluationMetric> getMetrics() {
        return dao.getAllMetrics();
    }

    // GET by ID
    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getMetricById(@PathParam("id") String id) {

        EvaluationMetric metric = dao.getMetricById(id);

        if (metric != null) {
            return Response.ok(metric).build();
        } else {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
    }

    // POST
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public Response addMetric(EvaluationMetric metric) {

        dao.addMetric(metric);

        return Response.status(Response.Status.CREATED).build();
    }

    // PUT
    @PUT
    @Path("/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response updateMetric(@PathParam("id") String id,
                                 EvaluationMetric metric) {

        boolean updated = dao.updateMetric(id, metric);

        if (updated) {
            return Response.ok().build();
        } else {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
    }

    // DELETE
    @DELETE
    @Path("/{id}")
    public Response deleteMetric(@PathParam("id") String id) {

        boolean deleted = dao.deleteMetric(id);

        if (deleted) {
            return Response.ok().build();
        } else {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
    }

}