package com.example.storage_mangment.service;


import com.example.storage_mangment.dto.AuthRequest;
import com.example.storage_mangment.dto.AuthResponce;
import com.example.storage_mangment.dto.RegisterRequest;
import com.example.storage_mangment.exception.UserExistException;
import com.example.storage_mangment.model.Role;
import com.example.storage_mangment.model.User;
import com.example.storage_mangment.repository.UserRepository;
import com.example.storage_mangment.security.JwtService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
@Slf4j
@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;


    @Transactional
    public AuthResponce register(RegisterRequest registerRequest)throws UserExistException {
        log.info("Registering user : {}", registerRequest.getEmail());

        if (userRepository.existsByEmail(registerRequest.getEmail())){
            log.warn("User with email {} already exists", registerRequest.getEmail());
            throw new UserExistException("email already exists");
        }

        User user = new User();
        user.setEmail(registerRequest.getEmail());
        user.setPassword(passwordEncoder.encode(registerRequest.getPassword()));

        user.setRole(Role.USER);

        userRepository.save(user);
        log.info("User with ID {} registered successfully",user.getId());

        String jwtToken = jwtService.generatedToken(user);

        return new AuthResponce(jwtToken);
    }

    public AuthResponce login(AuthRequest authRequest){
        log.info("Authenticating user: {}",authRequest.getEmail());
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        authRequest.getEmail(),
                        authRequest.getPassword()
                )
        );
        User user = userRepository.findByEmail(authRequest.getEmail())
                .orElseThrow(() -> new BadCredentialsException("Invalid email or password"));
        log.info("User with email {} authenticated successfully", user.getEmail());

        String jwtToken = jwtService.generatedToken(user);

        return new AuthResponce(jwtToken);
    }
}
