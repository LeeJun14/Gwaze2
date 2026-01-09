package com.example.gwaze2.memo.controller;

import com.example.gwaze2.memo.dto.MemoCreateRequest;
import com.example.gwaze2.memo.dto.MemoCreateResponse;
import com.example.gwaze2.memo.service.MemoService;
import com.example.gwaze2.user.dto.SessionUser;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.SessionAttribute;

@RestController
@RequiredArgsConstructor
public class MemoController {
    private final MemoService memoService;

    @PostMapping("/memos")
    public ResponseEntity<MemoCreateResponse> create(@SessionAttribute(name = "user", required = false)SessionUser sessionUser, @RequestBody MemoCreateRequest request) {
        if(sessionUser == null) {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(memoService.save(sessionUser, request));
    }
}
