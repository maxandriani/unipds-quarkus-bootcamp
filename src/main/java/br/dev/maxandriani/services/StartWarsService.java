package br.dev.maxandriani.services;

import java.util.List;

import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@RegisterRestClient(baseUri = "https://swapi.info/api")
public interface StartWarsService {
    
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @Path("/starships")
    public List<StarShip> getStarShips();
}
