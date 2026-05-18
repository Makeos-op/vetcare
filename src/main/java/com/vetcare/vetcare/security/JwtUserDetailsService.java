package com.vetcare.vetcare.security;

import com.vetcare.vetcare.entities.User;
import com.vetcare.vetcare.repositories.UserRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Service
public class JwtUserDetailsService implements UserDetailsService {
    private final UserRepository userRepo;

    public JwtUserDetailsService(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User u = userRepo.findByUsername(username);
        if (u == null) throw new UsernameNotFoundException("Usuario no existe"+username);
        return new org.springframework.security.core.userdetails.User(
                u.getUsername(),u.getPassword(),
                u.getRoles().stream()
                        .map(r-> new SimpleGrantedAuthority("Role_"+r.getNombre()))
                        .collect(Collectors.toList()));
    }
}
