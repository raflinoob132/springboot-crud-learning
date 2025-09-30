package com.rafli.app.rest.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.rafli.app.rest.models.User;

public interface UserRepo extends JpaRepository<User,Long> {
}
