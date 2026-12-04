package Money.MoneyTrecker.controller;

import Money.MoneyTrecker.dto.UserRequest;
import Money.MoneyTrecker.dto.UserResponse;
import Money.MoneyTrecker.model.User;
import Money.MoneyTrecker.repository.UserRepository;
import Money.MoneyTrecker.service.UserService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@Validated
public class UserController {
    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<Page<UserResponse>> getAll(@PageableDefault(size = 10, sort = "id") Pageable pageable){
        return ResponseEntity.ok(userService.getAll(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getById(@PathVariable @Positive long id){
        return ResponseEntity.ok(userService.getById(id));
    }

    @PostMapping("/post")
    public ResponseEntity<UserResponse> create(@Valid @RequestBody UserRequest userRequest){
        return ResponseEntity.ok(userService.create(userRequest));
    }

    @DeleteMapping("/delete")
    public ResponseEntity<Void> deleteById(@PathVariable @Positive long id){
        userService.deleteById(id);
        return ResponseEntity.noContent().build();

    }
}
