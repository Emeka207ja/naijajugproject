package com.naijajug.saasurlshortner.service.impl;

import com.naijajug.saasurlshortner.auth.AuthUserDetails;
import com.naijajug.saasurlshortner.auth.JwtService;
import com.naijajug.saasurlshortner.dto.proxy.UserProxy;
import com.naijajug.saasurlshortner.dto.request.CreateUserRequest;
import com.naijajug.saasurlshortner.dto.request.LoginRequest;
import com.naijajug.saasurlshortner.dto.response.AuthResponse;
import com.naijajug.saasurlshortner.dto.response.LogoutResponse;
import com.naijajug.saasurlshortner.dto.response.ResponseWrapper;
import com.naijajug.saasurlshortner.enums.Roles;
import com.naijajug.saasurlshortner.enums.UserType;
import com.naijajug.saasurlshortner.exceptions.AccessDeniedException;
import com.naijajug.saasurlshortner.exceptions.BadRequestException;
import com.naijajug.saasurlshortner.exceptions.ResourceNotFoundException;
import com.naijajug.saasurlshortner.model.UserModel;
import com.naijajug.saasurlshortner.repository.UserModelRepository;
import com.naijajug.saasurlshortner.service.UserLoginSessionService;
import com.naijajug.saasurlshortner.service.UserService;
import com.naijajug.saasurlshortner.utils.SecurityUtilsService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {
    private  final UserModelRepository userModelRepository;
    private final UserLoginSessionService userLoginSessionService;
    private  final PasswordEncoder passwordEncoder;
    private final  AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private  final SecurityUtilsService securityUtilsService;
    @Override
    @Transactional
    public ResponseWrapper<AuthResponse> signupAgent(CreateUserRequest payload) {
        log.info("AUTH LOG: signup payload: {}",payload);

        Optional<UserModel> userModel = userModelRepository.findByEmail(payload.getEmail());
        if (userModel.isPresent()) throw new BadRequestException("Error occupied,please use another email!");
        Set<Roles> agentRoles = Set.of(Roles.ADMIN);

        UserModel user = UserModel.builder()
                .name(payload.getName())
                .email(payload.getEmail())
                .password(passwordEncoder.encode(payload.getPassword()))
                .roles(agentRoles)
                .userType(UserType.ADMIN)
                .build();
        UserModel savedUser = userModelRepository.save(user);
        String sessionId = LocalDateTime.now().toString();
        String token = jwtService.generateToken(payload.getEmail(), agentRoles,sessionId,savedUser.getId());
        return buildAuthResponse(savedUser.getId(),token,
                "Signup successful",
                HttpStatusCode.valueOf(HttpStatus.CREATED.value()));
    }

    @Override
    public ResponseWrapper<AuthResponse> signupSystemAmin(CreateUserRequest payload) {
        log.info("AUTH LOG: SYSADMIN signup payload: {}",payload);

        Optional<UserModel> userModel = userModelRepository.findByEmail(payload.getEmail());
        if (userModel.isPresent()) throw new BadRequestException("Error occupied,please use another email!");
        Set<Roles> agentRoles = Set.of(Roles.SYSTEM_ADMIN);

        UserModel user = UserModel.builder()
                .name(payload.getName())
                .email(payload.getEmail())
                .password(passwordEncoder.encode(payload.getPassword()))
                .roles(agentRoles)
                .userType(UserType.SYSTEM_ADMIN)
                .build();
        UserModel savedUser = userModelRepository.save(user);
        String sessionId = LocalDateTime.now().toString();
        String token = jwtService.generateToken(payload.getEmail(), agentRoles,sessionId,savedUser.getId());
        return buildAuthResponse(savedUser.getId(),token,
                "Signup successful",
                HttpStatusCode.valueOf(HttpStatus.CREATED.value()));
    }

    @Override
    public ResponseWrapper<AuthResponse> login(LoginRequest payload) {
        Optional<UserModel> userModelOptional = userModelRepository.findByEmail(payload.getEmail());
        if (userModelOptional.isEmpty()) throw new ResourceNotFoundException("User not found!");
        UserModel user = userModelOptional.get();
        log.info("User details {}",user);
       try {
            authenticationManager.authenticate(
                   new UsernamePasswordAuthenticationToken(payload.getEmail(), payload.getPassword())
           );

           String sessionId = LocalDateTime.now().toString();
           String token = jwtService.generateToken(payload.getEmail(), user.getRoles(),sessionId,user.getId());


           userLoginSessionService.createLoginSession(sessionId,user.getId());

           return  buildAuthResponse(user.getId(),token,"Login Successful",HttpStatusCode.valueOf(HttpStatus.OK.value()));
       }catch (BadCredentialsException ex){
           log.error("Error occurred: ",ex);
           throw new AccessDeniedException("Invalid authentication credentials");
       }
    }

    @Override
    public ResponseWrapper<LogoutResponse> logOut() {
        Optional<UserProxy> userProxyOptional = securityUtilsService.getPrincipal();
        if (userProxyOptional.isEmpty()) throw new ResourceNotFoundException("User not found!");
        userLoginSessionService.invalidateLoginSession(userProxyOptional.get().getId());
        LogoutResponse response = new LogoutResponse(UUID.randomUUID());
        return ResponseWrapper.<LogoutResponse>builder()
                .message("Logout successful")
                .statusCode(HttpStatus.OK)
                .data(response)
                .build();
    }


    private ResponseWrapper<AuthResponse> buildAuthResponse(UUID id, String token, String message, HttpStatusCode statusCode){
        AuthResponse response = new AuthResponse(id,token);
        return ResponseWrapper.<AuthResponse>builder()
                .data(response)
                .message(message)
                .statusCode(statusCode)
                .build();
    }
}
