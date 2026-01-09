package com.example.gwaze2.user.service;

import com.example.gwaze2.user.dto.SessionUser;
import com.example.gwaze2.user.dto.UserLoginRequest;
import com.example.gwaze2.user.dto.UserSignupRequest;
import com.example.gwaze2.user.dto.UserSignupResponse;
import com.example.gwaze2.user.entity.User;
import com.example.gwaze2.user.repository.UserRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    @Transactional
    public @Nullable UserSignupResponse save(UserSignupRequest request) {
        User user = new User(request.getEmail(), request.getPassword());
        User savedUser = userRepository.save(user);
        return new UserSignupResponse(savedUser.getId(), savedUser.getEmail());
    }

    @SneakyThrows
    @Transactional
    public SessionUser login(@Valid UserLoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail()).orElseThrow(
                () -> new IllegalArgumentException("유효하지 않은 이메일입니다.")
        );

        if(!ObjectUtils.nullSafeEquals(user.getPassword(), request.getPassword())) {
            throw new IllegalAccessException("비밀번호가 일치하지 않습니다.");
        }
        return new SessionUser(user.getId(), user.getEmail());
    }
}
