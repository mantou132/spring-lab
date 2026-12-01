package dev.mantou.spring_lab.service;

import dev.mantou.spring_lab.dto.request.UserUpdateRequest;
import dev.mantou.spring_lab.dto.response.CursorPage;
import dev.mantou.spring_lab.dto.response.UserResponse;
import dev.mantou.spring_lab.entity.User;
import dev.mantou.spring_lab.exception.EmailAlreadyExistsException;
import dev.mantou.spring_lab.exception.UserNotFoundException;
import dev.mantou.spring_lab.repository.UserRepository;
import java.util.List;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {

  private final UserRepository userRepository;

  public UserService(UserRepository userRepository) {
    this.userRepository = userRepository;
  }

  private UserResponse toResponse(User user) {
    return new UserResponse(user.getId(), user.getName(), user.getEmail());
  }

  public List<UserResponse> findAll() {
    return userRepository.findAll().stream().map(this::toResponse).toList();
  }

  public CursorPage<UserResponse> findNextPage(Long cursor, int size) {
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

    List<UserResponse> data = users.stream().map(this::toResponse).toList();

    return new CursorPage<>(data, nextCursor, hasMore);
  }

  @Transactional
  public UserResponse save(User user) {
    if (userRepository.existsByEmail(user.getEmail())) {
      throw new EmailAlreadyExistsException(user.getEmail());
    }

    return toResponse(userRepository.save(user));
  }

  @Transactional
  @CacheEvict(value = "users", key = "#id")
  public UserResponse update(Long id, UserUpdateRequest request) {
    User user = userRepository
      .findById(id)
      .orElseThrow(() -> new UserNotFoundException(id));

    user.setName(request.name());
    user.setEmail(request.email());

    return toResponse(user);
  }

  @Transactional
  @CacheEvict(value = "users", key = "#id")
  public void delete(Long id) {
    User user = userRepository
      .findById(id)
      .orElseThrow(() -> new UserNotFoundException(id));

    userRepository.delete(user);
  }

  @Cacheable(value = "users", key = "#id")
  public UserResponse findById(Long id) {
    User user = userRepository
      .findById(id)
      .orElseThrow(() -> new UserNotFoundException(id));

    return toResponse(user);
  }

  @Transactional(readOnly = true)
  public String poolTest() throws InterruptedException {
    userRepository.findAll();
    Thread.sleep(10000);
    return "done";
  }
}
