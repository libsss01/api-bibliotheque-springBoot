package com.bibliotheque.api.service;

import org.springframework.security.core.userdetails.UsernameNotFoundException;
import com.bibliotheque.api.model.User;
import com.bibliotheque.api.model.UserPrincipal;
import com.bibliotheque.api.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class MyUserDetailsService implements UserDetailsService {

    private final UserRepository compteRepo;

    @Override
    public UserDetails loadUserByUsername(String identifiant) {
        System.out.println("identifiant (loadUserBy??) : " + identifiant);

        User user = compteRepo.findByIdentifiant(identifiant);

        if(user == null) {
            throw new UsernameNotFoundException("User not found ");
        }

        return new UserPrincipal(user);
    }
}
