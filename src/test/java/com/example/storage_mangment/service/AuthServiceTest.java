//package com.example.storage_mangment.service;
//
//
//import com.example.storage_mangment.dto.AuthRequest;
//import com.example.storage_mangment.dto.AuthResponce;
//import com.example.storage_mangment.dto.RegisterRequest;
//import com.example.storage_mangment.model.Role;
//import com.example.storage_mangment.model.User;
//import com.example.storage_mangment.repository.UserRepository;
//import com.example.storage_mangment.security.JwtService;
//import jakarta.validation.constraints.NotNull;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.DisplayName;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.junit.jupiter.MockitoExtension;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.crypto.password.PasswordEncoder;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.junit.jupiter.api.Assertions.assertNotNull;
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.Mockito.when;
//
//@ExtendWith(MockitoExtension.class)
//public class AuthServiceTest {
//    @Mock
//    private UserRepository userRepository;
//    @Mock
//    private PasswordEncoder passwordEncoder;
//    @Mock
//    private JwtService jwtService;
//    @Mock
//    private AuthenticationManager authenticationManager;
//
//    @InjectMocks
//    private AuthService authService;
//
//    private AuthRequest authRequest;
//    private AuthResponce authResponce;
//    private RegisterRequest registerRequest;
//    private User user;
//
//    @BeforeEach
//    void serUp(){
//        registerRequest = new RegisterRequest("kok@lol", "123456");
//        authRequest = new AuthRequest("kok@lol.com","123456");
//
//
//        user = new User();
//        user.setId(1L);
//        user.setEmail("kok@lol.com");
//        user.setRole(Role.USER);
//    }
//
//    @Test
//    @DisplayName("REGISTER")
//    void register_Success(){
//        when(userRepository.existsByEmail(registerRequest.getEmail())).thenReturn(false);
//        when(passwordEncoder.encode(registerRequest.getPassword())).thenReturn("Encode-password");
//        when(userRepository.save(any(User.class))).thenReturn   ("mocked-jwt-token");
//        when(jwtService.generatedToken(any(User.class))).thenReturn(user);
//
//                AuthResponce responce = authService.register(registerRequest);
//
//        assertNotNull(responce);
//        assertEquals("mocked-jwt-token",responce.getToken());
//
//    }
//
//
//}
//
