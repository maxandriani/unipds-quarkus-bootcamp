package br.dev.maxandriani.rest.v1;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/v1/counter")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CounterResource {
    
    private int counter = 0;

    @GET
    public int GetCounter() {
        return counter;
    }

    @PUT
    @Path("/increment")
    public void IncrementCounter() {
        if (counter == Integer.MAX_VALUE)
            throw new IllegalStateException("Counter has reached its maximum value.");
        
        counter++;
    }

    @PUT
    @Path("/decrement")
    public void DecrementCounter() {
        if (counter <= 0)
            throw new IllegalStateException("Counter cannot be negative.");

        counter--;
    }

    @DELETE
    public void ResetCounter() {
        counter = 0;
    }
}
