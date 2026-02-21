package com.demo.service.impl;

import com.demo.entity.User;
import com.demo.repository.IUserRepository;
import com.demo.service.IUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Service
@RequiredArgsConstructor
@Transactional
public class UserServiceImpl implements IUserService {


    private final IUserRepository userRepository;

    @Override
    public User createUser(User user) {
        String lastCustId = userRepository.findLastCustId();
        String newCustId;
        
        if (lastCustId == null) {
            newCustId = "CUST-001";
        } else {
            String lastNum = lastCustId.substring(5);
            int nextNum = Integer.parseInt(lastNum) + 1;
            newCustId = "CUST-" + String.format("%03d", nextNum);
        }
        
        user.setCustId(newCustId);
        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User getUserById(String custId) {
        return userRepository.findById(custId)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + custId));
    }
}
