package com.tcm.repository;

import com.tcm.entity.UserRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRecordRepository extends JpaRepository<UserRecord, Long> {

    List<UserRecord> findByDeletedFalseOrderByCreateTimeDesc();

    List<UserRecord> findByUserIdAndDeletedFalseOrderByCreateTimeDesc(Long userId);

    Optional<UserRecord> findByIdAndDeletedFalse(Long id);
}
