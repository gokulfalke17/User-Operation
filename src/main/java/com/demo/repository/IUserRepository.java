package com.demo.repository;

import com.demo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface IUserRepository extends JpaRepository<User, String> {

    @Query(value = "select cust_id from users order by cust_id desc limit 1", nativeQuery = true)
    String findLastCustId();

}
