package com.example.demo.Service;  // 改为小写，统一风格

import com.example.demo.entity.User;
import com.example.demo.Repository.UserRepository;  // 注意包名大小写
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;  // 改为小写开头

    // 注册用户
    public User register(User user) {
        if (userRepository.existsByUsername(user.getUsername())) {
            throw new RuntimeException("用户名已存在");
        }
        return userRepository.save(user);
    }

    // 登录验证
    public Optional<User> login(String username, String password) {
        return userRepository.findByUsernameAndPassword(username, password);
    }

    // 根据用户名查找用户 - 修正递归调用
    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username);  // 调用 repository，不是自身！
    }
}