package br.dev.maxandriani.rest.v1;

import java.util.List;

public record UserInfo(
    List<String> roles,
    String username,
    String birthdate
) {}