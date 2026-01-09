package com.example.gwaze2.memo.repository;

import com.example.gwaze2.memo.entity.Memo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemoRepository extends JpaRepository<Memo, Long> {
}
