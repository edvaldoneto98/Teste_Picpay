package com.picpayteste.picpayteste.repositories;

import com.picpayteste.picpayteste.domain.user.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRespository extends JpaRepository<User, Long> {

    Optional<User> findUserByDocument(String document);

    Optional<User> findUserByDocument(Long id);
}
