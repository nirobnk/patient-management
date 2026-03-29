package com.niroz.authservice.dto;


import lombok.RequiredArgsConstructor;
import lombok.Value;


@Value
public class LoginResponseDTO {

    private final String token;


}
