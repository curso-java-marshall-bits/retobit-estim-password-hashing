package dev.marshallBits.estim.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
//Clase para muestra de informacion personalizada
public class SignupResponseDTO {
    long id;
    String username;
    String email;
}
