package com.example.gwaze2.memo.service;

import com.example.gwaze2.memo.dto.MemoCreateRequest;
import com.example.gwaze2.memo.dto.MemoCreateResponse;
import com.example.gwaze2.memo.entity.Memo;
import com.example.gwaze2.memo.repository.MemoRepository;
import com.example.gwaze2.user.dto.SessionUser;
import com.example.gwaze2.user.entity.User;
import com.example.gwaze2.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class MemoService {
    private final MemoRepository memoRepository;
    private final UserRepository userRepository;

    @Transactional
    public @Nullable MemoCreateResponse save(SessionUser sessionUser, MemoCreateRequest request) {
        User user = userRepository.findById(sessionUser.getUserId()).orElseThrow(
                () -> new IllegalArgumentException("없는 유저")
        );
        Memo memo = new Memo(request.getText(), user);
        Memo memoSaved = memoRepository.save(memo);
        return new MemoCreateResponse(memoSaved.getId(), memoSaved.getText());
    }
}
