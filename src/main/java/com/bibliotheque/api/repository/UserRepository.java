package com.bibliotheque.api.repository;

import com.bibliotheque.api.model.User;
import org.springframework.data.jpa.repository.JpaRepository;


public interface UserRepository extends JpaRepository<User, Long> {

    Boolean existsByIdentifiant(String identifiant);

    User findByIdentifiant(String identifiant);
}
