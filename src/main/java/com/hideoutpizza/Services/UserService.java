package com.hideoutpizza.Services;

import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.hideoutpizza.Models.User;
import com.hideoutpizza.Repositories.UserRepository;
 
@Service
public class UserService {
    private UserRepository userRepository;
    private AccountService accountService;

    @Autowired
    public UserService(UserRepository userRepository, AccountService accountService) {
        this.userRepository = userRepository;
        this.accountService = accountService;
    }

    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    public Optional<User> createAccount(User newUser) {
        userRepository.save(newUser);
        accountService.updateAccount(newUser);
    
        return userRepository.findById(newUser.getId());
    }
}
