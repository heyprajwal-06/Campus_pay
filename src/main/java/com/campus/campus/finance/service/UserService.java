package com.campus.campus.finance.service;

import com.campus.campus.finance.entity.User;
import com.campus.campus.finance.entity.UserWallet;
import com.campus.campus.finance.reposiratories.UserRepository;
import com.campus.campus.finance.reposiratories.UserWalletRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final UserWalletRepository userWalletRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository,
                       UserWalletRepository userWalletRepository,
                       BCryptPasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.userWalletRepository = userWalletRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User saveUser(User user) {
        // Hash the password before saving
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        User savedUser = userRepository.save(user);

        // Auto-create wallet for every new user
        UserWallet wallet = new UserWallet();
        wallet.setUser(savedUser);
        wallet.setBalance(BigDecimal.ZERO);
        userWalletRepository.save(wallet);

        return savedUser;
    }

    public User findByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found: " + username));
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}