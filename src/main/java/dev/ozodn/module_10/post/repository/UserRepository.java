package dev.ozodn.module_10.post.repository;

import dev.ozodn.module_10.post.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, String> {
}
