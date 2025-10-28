package com.sesson12.repository;

import com.sesson12.model.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    com.sesson12.model.entity.User findByUsername(String username);
}
