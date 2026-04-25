package com.tcm.controller;

import com.tcm.common.Result;
import com.tcm.entity.UserRecord;
import com.tcm.service.UserRecordService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/user-records")
@RequiredArgsConstructor
public class UserRecordController {

    private final UserRecordService userRecordService;

    @GetMapping
    public Result<List<UserRecord>> getAllRecords() {
        List<UserRecord> records = userRecordService.getAllRecords();
        return Result.success(records);
    }

    @GetMapping("/paged")
    public Result<Page<UserRecord>> getRecordsPaged(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<UserRecord> records = userRecordService.getAllRecordsPaged(page, size);
        return Result.success(records);
    }

    @GetMapping("/user/{userId}")
    public Result<List<UserRecord>> getRecordsByUserId(@PathVariable Long userId) {
        List<UserRecord> records = userRecordService.getRecordsByUserId(userId);
        return Result.success(records);
    }

    @GetMapping("/{id}")
    public Result<UserRecord> getRecordById(@PathVariable Long id) {
        Optional<UserRecord> record = userRecordService.getRecordById(id);
        return record.map(Result::success)
                .orElseGet(() -> Result.error("记录不存在"));
    }

    @PostMapping
    public Result<UserRecord> createRecord(@RequestBody UserRecord record) {
        UserRecord saved = userRecordService.saveRecord(record);
        return Result.success("创建成功", saved);
    }

    @DeleteMapping("/{id}")
    public Result<Void> deleteRecord(@PathVariable Long id) {
        userRecordService.deleteRecord(id);
        return Result.success();
    }
}
