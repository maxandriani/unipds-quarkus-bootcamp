package br.dev.maxandriani.services;

import java.time.temporal.ChronoUnit;
import java.util.List;

import org.eclipse.microprofile.faulttolerance.CircuitBreaker;
import org.eclipse.microprofile.faulttolerance.Fallback;
import org.eclipse.microprofile.faulttolerance.Retry;
import org.eclipse.microprofile.faulttolerance.Timeout;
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
    @Timeout(value = 3000L, unit = ChronoUnit.MILLIS)
    @Retry(maxRetries = 3)
    @Fallback(fallbackMethod = "getStarShipsFallback")
    @CircuitBreaker(requestVolumeThreshold = 4, failureRatio = 0.75, delay = 10000L, successThreshold = 2)
    List<StarShip> getStarShips();

    default List<StarShip> getStarShipsFallback() {
        return List.of();
    }

}
