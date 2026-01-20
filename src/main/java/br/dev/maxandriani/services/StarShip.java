package br.dev.maxandriani.services;

import java.net.URL;
import java.time.LocalDateTime;

public record StarShip(
    String name,
    String model,
    String manufacturer,
    String costInCredits,
    String length,
    String maxAtmospheringSpeed,
    String crew,
    String passengers,
    String cargoCapacity,
    String consumables,
    String hyperdriveRating,
    String MGLT,
    String starshipClass,
    URL[] pilots,
    URL[] films,
    LocalDateTime created,
    LocalDateTime edited,
    URL url) {
    
}
