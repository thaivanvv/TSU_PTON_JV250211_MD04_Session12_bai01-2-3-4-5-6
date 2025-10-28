package com.sesson12.service;

import com.sesson12.model.constant.Role;
import com.sesson12.model.dto.request.LoggingDto;
import com.sesson12.model.dto.request.RequestDTO;
import com.sesson12.model.dto.response.DataResponse;
import com.sesson12.model.dto.response.ResponseDTO;
import com.sesson12.model.entity.User;
import com.sesson12.repository.UserRepository;
import com.sesson12.security.UserPrincipal;
import com.sesson12.security.jwt.JWTProvider;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@Lazy
public class UserService {
    private static final Logger log = LoggerFactory.getLogger(UserService.class);
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JWTProvider jwtProvider;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationProvider authenticationProvider;

    public ResponseEntity<?> login(RequestDTO requestDTO){
        Authentication authentication;
        authentication = authenticationProvider.authenticate(
                new UsernamePasswordAuthenticationToken(requestDTO.getUsername(), requestDTO.getPassword())
        );

        UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();
        if(userPrincipal != null && passwordEncoder.matches(requestDTO.getPassword(), userPrincipal.getUser().getPassword())){
            ResponseDTO responseDTO = new ResponseDTO();
            responseDTO.setUsername(userPrincipal.getUser().getUsername());
            responseDTO.setToken(jwtProvider.generationToken(userPrincipal.getUser().getUsername()));
            DataResponse<?> dataResponse = DataResponse.builder()
                    .message("Logging is successful!")
                    .data(responseDTO)
                    .status(HttpStatus.OK)
                    .build();
            log.info("Login Successfully");
            return ResponseEntity.status(HttpStatus.OK).body(dataResponse);
        }
        DataResponse<?> dataResponse = DataResponse.builder()
                .message("tai khoan khoac mat khau khong chinh xac")
                .data(null)
                .status(HttpStatus.OK)
                .build();
        log.info(dataResponse.getMessage());
        return ResponseEntity.status(HttpStatus.OK).body(dataResponse);
    }

    public ResponseEntity<?> register(LoggingDto loggingDto){
        User checkIsExist = findByUserName(loggingDto.getUsername());
        if(checkIsExist == null){
            User newUser = new User();
            newUser.setUsername(loggingDto.getUsername());
            newUser.setPassword(passwordEncoder.encode(loggingDto.getPassword()));
            newUser.setPhoneNumber(loggingDto.getPhoneNumber());
            newUser.setFullName(loggingDto.getFullName());
            newUser.setRole(Role.USER);
            userRepository.save(newUser);
            log.info("added successfully");
            DataResponse dataResponse = DataResponse.builder()
                    .message("Added successfully")
                    .data(newUser)
                    .status(HttpStatus.CREATED)
                    .build();

            return new ResponseEntity<>(dataResponse, HttpStatus.OK);
        }
        DataResponse dataResponse = DataResponse.builder()
                .message("Username is exist")
                .data(null)
                .status(HttpStatus.BAD_REQUEST)
                .build();
        log.info("Add is fail");
        return new ResponseEntity<>(dataResponse, HttpStatus.BAD_REQUEST);
    }

    public User findByUserName(String username){
        return userRepository.findByUsername(username);
    }
}
