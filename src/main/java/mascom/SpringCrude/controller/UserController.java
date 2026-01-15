package mascom.SpringCrude.controller;

import mascom.SpringCrude.model.entities.User;
import mascom.SpringCrude.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/spring-crude/user")
@CrossOrigin(origins = "*")
public class UserController {
    @Autowired
    public UserRepository repository;

    @GetMapping
    public List<User> getAllUsers(){
        return repository.findAll();
    }

    @GetMapping("/{userid}")
    public Optional<User>findUserById(@PathVariable Long userid){
        return repository.findUserByUserid(userid);
    }

    @PostMapping("/create")
    public User createUser(@RequestBody User user) {
        return repository.save(user);
    }

    @PutMapping("/{userid}")
    public User updateUser(@PathVariable Long userid, @RequestBody User user) {
        User user1 = repository.findUserByUserid(userid).get();
        user1.setFullName(user.getFullName());
        user1.setAddress(user.getAddress());
        user1.setAge(user.getAge());
        user1.setGender(user.getGender());
        user1.setPhone(user.getPhone());
        user1.setEmail(user.getEmail());
        return   repository.save(user1);
    }

    @DeleteMapping("/{userid}")
    public void deleteUserById(@PathVariable Long userid){
        repository.deleteById(userid);
    }
}
