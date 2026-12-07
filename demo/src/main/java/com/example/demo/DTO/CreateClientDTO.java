package com.example.demo.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateClientDTO(@NotNull(message = ("le prenom est requis")) String firstname, @NotBlank @NotNull String lastname, @Email String email) { }
