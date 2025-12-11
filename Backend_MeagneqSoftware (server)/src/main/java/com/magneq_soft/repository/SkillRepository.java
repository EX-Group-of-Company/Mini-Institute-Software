package com.magneq_soft.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.magneq_soft.model.Skills;

@Repository
public interface SkillRepository extends JpaRepository<Skills, Long> {
}
