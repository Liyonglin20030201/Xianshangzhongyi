package com.tcm.service;

import com.tcm.entity.UserRecord;
import com.tcm.repository.UserRecordRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserRecordService {

    private final UserRecordRepository userRecordRepository;

    public List<UserRecord> getAllRecords() {
        return userRecordRepository.findByDeletedFalseOrderByCreateTimeDesc();
    }

    public Page<UserRecord> getAllRecordsPaged(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createTime").descending());
        return userRecordRepository.findAll(pageable);
    }

    public List<UserRecord> getRecordsByUserId(Long userId) {
        return userRecordRepository.findByUserIdAndDeletedFalseOrderByCreateTimeDesc(userId);
    }

    public Optional<UserRecord> getRecordById(Long id) {
        return userRecordRepository.findByIdAndDeletedFalse(id);
    }

    @Transactional
    public UserRecord saveRecord(UserRecord record) {
        return userRecordRepository.save(record);
    }

    @Transactional
    public void deleteRecord(Long id) {
        Optional<UserRecord> recordOpt = userRecordRepository.findByIdAndDeletedFalse(id);
        recordOpt.ifPresent(record -> {
            record.setDeleted(true);
            userRecordRepository.save(record);
        });
    }
}
