package br.dev.maxandriani.rest.v1;

import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.eclipse.microprofile.jwt.Claim;
import org.eclipse.microprofile.jwt.Claims;

import br.dev.maxandriani.security.ApplicationRoles;
import io.quarkus.security.Authenticated;
import io.smallrye.jwt.build.Jwt;
import jakarta.enterprise.context.RequestScoped;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;

@Path("/v1/auth")
@RequestScoped
public class AuthResource {

    @Claim(standard = Claims.preferred_username)
    private String username;

    @Claim(standard = Claims.birthdate)
    private String birthdate;

    @Claim(standard = Claims.groups)
    private Set<String> groups;

    @POST
    @Path("/login")
    public AuthResponse login() throws IOException, OutOfMemoryError, SecurityException {
        var token = Jwt.issuer("http://login.maxandriani.dev.br")
            .upn("max.andriani")
            .groups(Set.of(ApplicationRoles.ADMIN, ApplicationRoles.USER))
            .expiresIn(Duration.ofHours(1))
            .claim(Claims.birthdate.name(), "1990-01-01")
            .sign();

        return new AuthResponse(token, Duration.ofHours(1).toSeconds());
    }

    @GET
    @Path("/userinfo")
    @Authenticated
    public UserInfo userInfo() {
        return new UserInfo(groups.stream().toList(), username, birthdate);
    }

}
