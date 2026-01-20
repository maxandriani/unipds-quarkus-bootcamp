package br.dev.maxandriani.healthz;

import org.eclipse.microprofile.health.HealthCheck;
import org.eclipse.microprofile.health.HealthCheckResponse;
import org.eclipse.microprofile.health.Readiness;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import br.dev.maxandriani.services.StartWarsService;

@Readiness
public class ReadinessCheck implements HealthCheck {

    @RestClient
    StartWarsService startWarsService;

    @Override
    public HealthCheckResponse call() {
        if (startWarsService.getStarShips().isEmpty()) {
            return HealthCheckResponse.down("Star Wars service is not healthy");
        }

        return HealthCheckResponse.up("Readiness check is healthy");
    }
    
}
