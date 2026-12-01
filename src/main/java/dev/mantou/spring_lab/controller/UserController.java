package dev.mantou.spring_lab.controller;

import dev.mantou.spring_lab.dto.request.UserCreateRequest;
import dev.mantou.spring_lab.dto.request.UserUpdateRequest;
import dev.mantou.spring_lab.dto.response.CursorPage;
import dev.mantou.spring_lab.dto.response.UserResponse;
import dev.mantou.spring_lab.entity.User;
import dev.mantou.spring_lab.service.UserService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

  private final UserService userService;

  public UserController(UserService userService) {
    this.userService = userService;
  }

  @GetMapping
  public List<UserResponse> findAll() {
    return userService.findAll();
  }

  @PostMapping
  public UserResponse create(@Valid @RequestBody UserCreateRequest request) {
    User user = new User();
    user.setName(request.getName());
    user.setEmail(request.getEmail());

    return userService.save(user);
  }

  @GetMapping("/cursor")
  public CursorPage<UserResponse> findNextPage(
    @RequestParam(defaultValue = "0") Long cursor,
    @RequestParam(defaultValue = "20") int size
  ) {
    return userService.findNextPage(cursor, Math.min(Math.max(size, 1), 100));
  }

  @GetMapping("/{id}")
  public UserResponse findById(@PathVariable Long id) {
    return userService.findById(id);
  }

  @PutMapping("/{id}")
  public UserResponse update(
    @PathVariable Long id,
    @Valid @RequestBody UserUpdateRequest request
  ) {
    return userService.update(id, request);
  }

  @DeleteMapping("/{id}")
  public void delete(@PathVariable Long id) {
    userService.delete(id);
  }

  @GetMapping("/pool-test")
  public String poolTest() throws InterruptedException {
    return userService.poolTest();
  }

  @GetMapping("/slow")
  public String slow() throws InterruptedException {
    Thread.sleep(3000);
    return "OK";
  }
}
