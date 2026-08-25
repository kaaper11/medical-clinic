package com.kaaper11.medicalclinic.repository;

import com.kaaper11.medicalclinic.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserJpaRepository extends JpaRepository<User, Long> {
}
