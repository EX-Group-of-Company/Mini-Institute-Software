package com.magneq_soft.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import com.magneq_soft.model.Users;
@EnableJpaRepositories
public interface UserRepository extends JpaRepository<Users, String> {
    Users findByEmail(String email);
//    @Query("SELECT COUNT(u) > 0 FROM users u WHERE u.email = :email OR u.phone_number = :phone_number")
    boolean existsByEmailOrPhoneNumber(String email, String phoneNumber);
    boolean existsByUserIdAndSlipno(String userId, String slipno);


}
