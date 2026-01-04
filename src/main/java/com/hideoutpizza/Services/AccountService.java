package com.hideoutpizza.Services;

import java.util.Optional;
import javax.naming.AuthenticationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.hideoutpizza.Models.Account;
import com.hideoutpizza.Models.User;
import com.hideoutpizza.Repositories.AccountRepository;

@Service
public class AccountService {
    private AccountRepository accountRepository;

    @Autowired
    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public Account register(Account newAccount) {
         if(newAccount == null) {
            return null;
         }

         String username = newAccount.getUsername();
         String password = newAccount.getPassword();

         if(username == null || username.trim().isEmpty()) {
            return null;
         }

         if(password == null || password.length() < 4) {
            return null;
         }

         return accountRepository.save(newAccount);
    }

    public Optional<Account> login(String username, String password) throws AuthenticationException {
        return accountRepository.findByUsernameAndPassword(username, password);
    }

    public boolean doesUsernameExist(String username) {
        return accountRepository.findByUsername(username) != null;
    }

    public Optional<Account> findUserById(Long id) {
        return accountRepository.findById(id);
    }

    public Account updateAccount(User user) {
        if(doesUsernameExist(user.getUsername())) {
            accountRepository.updateIdByUsername(user.getId(), user.getUsername());
        }

        return null;
    }
}
