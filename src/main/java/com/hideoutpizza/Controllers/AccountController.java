package com.hideoutpizza.Controllers;

import java.util.Optional;
import javax.naming.AuthenticationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.hideoutpizza.Models.Account;
import com.hideoutpizza.Services.AccountService;

@RestController
@RequestMapping("account")
public class AccountController {
    private AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping("register")
    public ResponseEntity<Account> register(@RequestBody Account account) {
        if(accountService.doesUsernameExist(account.getUsername())) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(account);
        }

        Account savedAccount = accountService.register(account);

        if(savedAccount == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(account);
        }

        return ResponseEntity.status(HttpStatus.OK)
                    .body(savedAccount);
    }

    @PostMapping("login")
    public ResponseEntity<Account> login(@RequestBody Account acount) throws AuthenticationException{
        Optional<Account> returnedAccount = accountService.login(acount.getUsername(), acount.getPassword());

        if(returnedAccount.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        return ResponseEntity.ok(returnedAccount.get());
    }

}
