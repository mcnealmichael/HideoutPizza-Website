package com.hideoutpizza.Repositories;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.hideoutpizza.Models.Account;

public interface AccountRepository extends JpaRepository<Account, Long>{
    Optional<Account> findByUsernameAndPassword(String username, String password);

    Account findByUsername(String username);

    @Modifying
    @Transactional
    @Query("""
        UPDATE Account a
        SET a.id = :id
        WHERE a.username = :username
    """)
    int updateIdByUsername(
        @Param("id") Long id,
        @Param("username") String username
    );
}
