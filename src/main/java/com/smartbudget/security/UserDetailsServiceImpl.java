package com.smartbudget.security;
import com.smartbudget.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;
@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {
 private final UserRepository users;
 public UserDetails loadUserByUsername(String username){
  return users.findByEmailIgnoreCase(username).orElseThrow(()->new UsernameNotFoundException("Usuário não encontrado."));
 }
}
