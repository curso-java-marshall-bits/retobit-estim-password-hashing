package dev.marshallBits.estim.services;

import dev.marshallBits.estim.dto.CreateUserDTO;
import dev.marshallBits.estim.dto.SignupResponseDTO;
import dev.marshallBits.estim.models.User;
import dev.marshallBits.estim.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    PasswordEncoder passwordEncoder;

    @Override
    public SignupResponseDTO registerUser(CreateUserDTO createUserDTO) {
        // TODO: Agregar encriptación de contraseña antes de guardar
        // TODO: Verificar si el nombre de usuario o correo electrónico ya existen

        //Validacion si existe el username ingresado en la DB
        if ( userRepository.findByUsername(createUserDTO.getUsername()).isPresent() ) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Nombre de usuario existente...");
        }

        User user = User.builder()
                .username(createUserDTO.getUsername())
                .email(createUserDTO.getEmail())
                //se pasa hash a la contraseña creada
                .password(passwordEncoder.encode(createUserDTO.getPassword()))
                .build();

        User savedUser = userRepository.save(user);

        // TODO: Mandar la info del nuevo user pero sin la contraseña
        //se modifica el retorno de informacion
        return SignupResponseDTO.builder()
                .id(savedUser.getId())
                .email(savedUser.getEmail())
                .username(savedUser.getUsername())
                .build();
    }
}
