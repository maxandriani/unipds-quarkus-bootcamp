package br.dev.maxandriani.rest.v1;

import java.util.List;

import org.eclipse.microprofile.rest.client.inject.RestClient;

import br.dev.maxandriani.services.StarShip;
import br.dev.maxandriani.services.StartWarsService;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/v1/starwars")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class StartWarsResource {
    
    @RestClient
    StartWarsService startWarsService;

    @Path("/starships")
    @GET
    public List<StarShip> getStarShips() {
        return startWarsService.getStarShips();
    }

}
