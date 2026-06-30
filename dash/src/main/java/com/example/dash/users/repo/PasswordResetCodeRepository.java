package com.example.dash.users.repo;

import com.example.dash.users.entity.PasswordResetCode;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PasswordResetCodeRepository extends JpaRepository<PasswordResetCode, Long> {
Optional<PasswordResetCode> findByCode(String code);
void deleteByUserId(Long userId);
}