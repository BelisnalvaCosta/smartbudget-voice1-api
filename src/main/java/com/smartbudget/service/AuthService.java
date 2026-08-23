package com.smartbudget.service;
import com.smartbudget.dto.AuthDtos.*;
import com.smartbudget.entity.User;
import com.smartbudget.enums.Role;
import com.smartbudget.repository.UserRepository;
import com.smartbudget.security.jwt.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
@Service
@RequiredArgsConstructor
public class AuthService {
 private final UserRepository users;
 private final PasswordEncoder encoder;
 private final JwtService jwt;

 public AuthResponse register(RegisterRequest r){
  if(users.existsByEmailIgnoreCase(r.email())) throw new IllegalArgumentException("E-mail já cadastrado.");
  var u=User.builder().name(r.name()).email(r.email().trim().toLowerCase()).password(encoder.encode(r.password())).role(Role.USER).build();
  users.save(u);
  return new AuthResponse(jwt.generate(u.getEmail()),"Bearer",u.getEmail(),u.getName());
 }

 public AuthResponse login(LoginRequest r){
  var u=users.findByEmailIgnoreCase(r.email()).orElseThrow(()->new IllegalArgumentException("E-mail ou senha inválidos."));
  if(!encoder.matches(r.password(),u.getPassword())) throw new IllegalArgumentException("E-mail ou senha inválidos.");
  return new AuthResponse(jwt.generate(u.getEmail()),"Bearer",u.getEmail(),u.getName());
 }
}