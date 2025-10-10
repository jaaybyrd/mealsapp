package org.example.mealsapp.repository.user;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.example.mealsapp.domain.user.model.User;


@Repository
public interface UserRepository extends JpaRepository<User, Long> {
}
