package com.hideoutpizza.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.hideoutpizza.Models.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long>{
    
}
