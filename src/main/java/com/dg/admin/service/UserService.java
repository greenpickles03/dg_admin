package com.dg.admin.service;

import com.dg.admin.dto.CreateRequestDTO;
import com.dg.admin.dto.LoginRequestDTO;
import com.dg.admin.dto.ResponseDTO;
import com.dg.admin.model.Users;
import com.dg.admin.repository.UsersRepository;
import com.dg.admin.service.imp.UserServiceImp;
import com.dg.admin.utility.JwtUtil;
import com.dg.admin.utility.Role;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class UserService  implements UserServiceImp {

    private final UsersRepository usersRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;


    public UserService(UsersRepository usersRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.usersRepository = usersRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @Override
    public ResponseDTO createAccount(CreateRequestDTO createRequestDTO) {

        Optional<Users> existingUser = usersRepository.findAll().stream()
                .filter(u -> u.getEmail().equals(createRequestDTO.getEmail()))
                .findFirst();

        if (existingUser.isPresent()) {
            return new ResponseDTO("User with this email already exists",
                    HttpStatus.CONFLICT,"CONFLICT",
                    Map.of("Details", createRequestDTO));
        }else{
            Users newUser = new Users();
            newUser.setName(createRequestDTO.getName());
            newUser.setEmail(createRequestDTO.getEmail());
            newUser.setPassword(passwordEncoder.encode(createRequestDTO.getPassword()));
            newUser.setRoles(new HashSet<>(Set.of(Role.USER)));
            usersRepository.save(newUser);

            return new ResponseDTO("Account created successfully",
                    HttpStatus.CREATED,"CREATED",
                    Map.of("Details", createRequestDTO));
        }


    }

    @Override
    public ResponseDTO loginAccount(LoginRequestDTO request) {
        Optional<Users> userOpt = usersRepository.findAll().stream()
                .filter(user -> user.getEmail().equals(request.getEmail()))
                .findFirst();

        if(userOpt.isEmpty()){
            return new ResponseDTO("User not found with this email",
                    HttpStatus.NOT_FOUND,"NOT_FOUND",
                    Map.of("Details", request));
        }

        Users users = userOpt.get();

        if(!passwordEncoder.matches(request.getPassword(), users.getPassword())){
            return new ResponseDTO("Invalid password",
                    HttpStatus.UNAUTHORIZED,"UNAUTHORIZED",
                    Map.of("Details", request));
        }

        Set<String> roleNames = users.getRoles().stream()
                .map(Role::name)
                .collect(Collectors.toSet());

        String token = jwtUtil.generateToken(users.getEmail(), roleNames);

        return new ResponseDTO("Login successful",
                HttpStatus.OK,"OK",
                Map.of("token", token));
    }

    @Override
    public ResponseDTO validateToken(String authHeader) {

        if(authHeader == null || !authHeader.startsWith("Bearer ")){
            return new ResponseDTO("Invalid Authorization header",
                    HttpStatus.UNAUTHORIZED,"UNAUTHORIZED",
                    Map.of("Details", authHeader));
        }

        String token  = authHeader.substring(7);
        if(jwtUtil.isTokenValid(token)){
            return new ResponseDTO("Valid token",
                    HttpStatus.OK,"OK",
                    Map.of("Details", authHeader));
        }

        return new ResponseDTO("Invalid token or expired token",
                HttpStatus.UNAUTHORIZED,"UNAUTHORIZED",
                Map.of("Details", authHeader));

    }
}
