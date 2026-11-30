package dev.mantou.spring_lab;

import java.util.List;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {

  private final UserRepository userRepository;

  public UserService(UserRepository userRepository) {
    this.userRepository = userRepository;
  }

  public List<User> findAll() {
    return userRepository.findAll();
  }

  public List<User> findNextPage(Long cursor, int size) {
    return userRepository.findByIdGreaterThanOrderByIdAsc(
      cursor,
      PageRequest.of(0, size)
    );
  }

  @Transactional
  public User save(User user) {
    if (userRepository.existsByEmail(user.getEmail())) {
      throw new RuntimeException("邮箱已存在");
    }

    return userRepository.save(user);
  }
}
