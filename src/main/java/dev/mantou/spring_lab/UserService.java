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

  public CursorPage<User> findNextPage(Long cursor, int size) {
    List<User> users = userRepository.findByIdGreaterThanOrderByIdAsc(
      cursor,
      PageRequest.of(0, size + 1)
    );

    boolean hasMore = users.size() > size;

    if (hasMore) {
      users.remove(users.size() - 1);
    }

    Long nextCursor = users.isEmpty()
      ? null
      : users.get(users.size() - 1).getId();

    return new CursorPage<>(users, nextCursor, hasMore);
  }

  @Transactional
  public User save(User user) {
    if (userRepository.existsByEmail(user.getEmail())) {
      throw new EmailAlreadyExistsException(user.getEmail());
    }

    return userRepository.save(user);
  }

  public User findById(Long id) {
    return userRepository
      .findById(id)
      .orElseThrow(() -> new UserNotFoundException(id));
  }
}
