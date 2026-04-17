package com.company.LawGenAI.service;


import com.company.LawGenAI.dtos.SignupDto;
import com.company.LawGenAI.dtos.UserDto;
import com.company.LawGenAI.entities.User;
import com.company.LawGenAI.enums.Roles;
import com.company.LawGenAI.exceptions.ResourceNotFoundException;
import com.company.LawGenAI.exceptions.RuntimeConflictException;
import com.company.LawGenAI.repository.UserRepository;
import com.company.LawGenAI.security.JWTService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JWTService jwtService;


    public String[] login(String email, String password){
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(email,password)
        );

        User user = (User) authentication.getPrincipal();

        String accessToken = jwtService.generateRefreshToken(user);
        String refreshToken = jwtService.generateRefreshToken(user);

        return new String[]{accessToken, refreshToken};
    }


    @Transactional
    public UserDto signup(SignupDto signUpDto){
        User user = userRepository.findByEmail(signUpDto.getEmail()).orElse(null);

        if(user!=null){
            throw new RuntimeConflictException("cannot signup, User already exist with email"+signUpDto.getEmail());
        }

        User mappedUser = modelMapper.map(signUpDto, User.class);
        
        // Set roles from SignupDto, default to USER if not provided
        if(signUpDto.getRoles() != null && !signUpDto.getRoles().isEmpty()) {
            mappedUser.setRoles(signUpDto.getRoles());
        } else {
            mappedUser.setRoles(Set.of(Roles.USER));
        }
        
        mappedUser.setPassword(passwordEncoder.encode(mappedUser.getPassword()));
        User savedUser = userRepository.save(mappedUser);

        //  TODO:  create User related entities
        return modelMapper.map(savedUser, UserDto.class);
    }


    public String refreshToken(String refreshToken){
        Long userId = jwtService.getUserIdFromToken(refreshToken);

        User user = userRepository.findById(userId).orElseThrow(()->new ResourceNotFoundException("User not found with id: "+userId));
        return jwtService.generateAccessToken(user);
    }
}