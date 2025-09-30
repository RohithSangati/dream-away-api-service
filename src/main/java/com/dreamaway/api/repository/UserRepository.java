package com.dreamaway.api.repository;

import com.dreamaway.api.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    public boolean existsByUserName(String userName);

    public User findByUserName(String userName);

}
