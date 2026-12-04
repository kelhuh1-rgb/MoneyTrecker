package Money.MoneyTrecker.service;

import Money.MoneyTrecker.dto.UserRequest;
import Money.MoneyTrecker.dto.UserResponse;
import Money.MoneyTrecker.exception.UserNotFoundException;
import Money.MoneyTrecker.model.User;
import Money.MoneyTrecker.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Validated
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public UserResponse createUser(UserRequest request){
        User user = new User();

        user.setUserName(request.userName());
        user.setPassword(request.password());

        User saved = userRepository.save(user);

        return new UserResponse(saved.getId(), saved.getUserName());
    }

    public Page<UserResponse> getAll(Pageable pageable){

        return userRepository.findAll(pageable).map(this::fromUserToRespone);
    }

    public UserResponse getById(long id){
        return userRepository.findById(id)
                .map(user -> new UserResponse(user.getId(), user.getUserName()))
                .orElseThrow(() -> new UserNotFoundException(id));
    }

    public UserResponse create(UserRequest userRequest){
        User user = new User();
        user.setUserName(userRequest.userName());
        user.setPassword(userRequest.password());
        User saved = userRepository.save(user);
        return fromUserToRespone(saved);
    }

    public UserResponse fromUserToRespone(User user){
        return new UserResponse(user.getId(), user.getUserName());
    }

    public void deleteById(long id){
        userRepository.deleteById(id);
    }

}
