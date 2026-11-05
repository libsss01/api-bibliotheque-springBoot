package com.bibliotheque.api.service;


import com.bibliotheque.api.exception.DuplicateResourceException;
import com.bibliotheque.api.model.Role;
import com.bibliotheque.api.model.User;
import com.bibliotheque.api.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class UserService {

    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final AuthenticationManager authManager;
    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);


    public void register(User user) {
        if(userRepository.existsByIdentifiant(user.getIdentifiant())) {
            throw new DuplicateResourceException("L'utilisateur est deja enregistré !", "DUPLICATE");
        }
        user.setPassword(encoder.encode(user.getPassword()));
        user.setRole(Role.USER);
        userRepository.save(user);
    }

    public String verify(User user) {
        Authentication authentication = authManager.authenticate(new UsernamePasswordAuthenticationToken(user.getIdentifiant(), user.getPassword()));
        return jwtService.generateToken(authentication.getName());
    }
}
