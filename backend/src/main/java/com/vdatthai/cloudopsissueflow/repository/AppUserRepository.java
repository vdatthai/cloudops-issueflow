package com.vdatthai.cloudopsissueflow.repository;

import com.vdatthai.cloudopsissueflow.entity.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppUserRepository extends JpaRepository<AppUser, Long> {
}