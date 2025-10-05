package com.todo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.todo.entity.UserDetails;

@Repository
public interface UserRepository extends JpaRepository<UserDetails,Long>{

	UserDetails findUserByUserLoginName(String userLoginName);
}
