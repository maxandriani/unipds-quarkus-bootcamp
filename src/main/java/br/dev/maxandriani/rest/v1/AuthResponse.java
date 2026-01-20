package br.dev.maxandriani.rest.v1;

public record AuthResponse(
    String accessToken,
    Long expiresIn
) {
    
}
