package lipari.academy.com.laptopverse.modules.user.services;

import lipari.academy.com.laptopverse.modules.user.dto.*;
import lipari.academy.com.laptopverse.modules.user.model.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;

import java.util.List;
import java.util.UUID;

public interface UserService {
    UserResponseDTO register(UserRequestDTO dto, UserDetails currentUser);

    LoginResponse login(LoginRequest loginRequest);

    User findUserByEmail(String email);

    List<UserResponseDTO> getAllUser();

    void softDeleteById(UUID id);

    UserResponseDTO updateUserById(UUID userId, UserUpdateDTO dto);

    UserResponseDTO findById(UUID userId);
}
