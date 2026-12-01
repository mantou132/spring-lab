package dev.mantou.spring_lab.repository;

import dev.mantou.spring_lab.entity.User;
import java.util.List;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
  boolean existsByEmail(String email);
  List<User> findByIdGreaterThanOrderByIdAsc(Long cursor, Pageable pageable);
}
