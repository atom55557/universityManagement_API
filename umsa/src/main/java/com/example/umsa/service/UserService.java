package com.example.umsa.service;

import com.example.umsa.dto.AuthRequest;
import com.example.umsa.dto.AuthResponse;
import com.example.umsa.dto.RegisterRequest;
import com.example.umsa.dto.UserResponse;
import com.example.umsa.entity.Student;
import com.example.umsa.entity.User;
import com.example.umsa.enums.Role;
import com.example.umsa.exception.DuplicateRequestException;
import com.example.umsa.exception.ForbiddenOperationException;
import com.example.umsa.exception.InvalidOperationException;
import com.example.umsa.exception.ResourceNotFoundException;
import com.example.umsa.mapper.UserMapper;
import com.example.umsa.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;


    private boolean isAdmin(){
        return SecurityContextHolder.getContext().getAuthentication().getAuthorities().stream()
                .anyMatch(a-> a.getAuthority().equals("ROLE_ADMIN"));
    }

    @Transactional
    public List<UserResponse> getAllUsers(){
        if(isAdmin()) {
            return userRepository.findAll().stream().map(UserMapper::userToResponse).toList();
        } else {
            throw new ForbiddenOperationException("Yetkiniz yok.");
        }
    }

    @Transactional
    public AuthResponse register(RegisterRequest request){
        if(userRepository.findByEmail(request.getEmail()).isPresent()){
            throw new DuplicateRequestException("Bu email ile zaten bir kullanıcı kayıtlı.");
        }
        User user = new User();
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.ADMIN);
        userRepository.save(user);

        var jwtToken = jwtService.generateToken(user);
        return AuthResponse.builder().token(jwtToken).build();
    }

    @Transactional
    public AuthResponse login(AuthRequest request){
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        var user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("Kullanıcı bulunamadı."));
        var jwtToken = jwtService.generateToken(user);
        return AuthResponse.builder().token(jwtToken).build();
    }

    @Transactional
    public void changePassword(String password){
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User currentUser = userRepository.findByEmail(email)
                .orElseThrow(()-> new ResourceNotFoundException("Kullanıcı bulunamadı."));

        if(passwordEncoder.matches(password, currentUser.getPassword())){
            throw new InvalidOperationException("Yeni şifre eski şifre ile aynı olamaz.");
        }

        currentUser.setPassword(passwordEncoder.encode(password));

        userRepository.save(currentUser);
    }

}
