package com.melike.qa.spring_boot_qa_automation.repository;

import com.melike.qa.spring_boot_qa_automation.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}