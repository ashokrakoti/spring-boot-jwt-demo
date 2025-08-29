package com.example.jwtauthdemo.repository;

import com.example.jwtauthdemo.entity.Record;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RecordRepository extends JpaRepository<Record, Long> {}
