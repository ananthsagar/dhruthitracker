package com.liquiddiet.tracker.repository;

import com.liquiddiet.tracker.entity.DailyTracking;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TrackingRepository extends JpaRepository<DailyTracking,Long>{
	List<DailyTracking> findByDate(LocalDate date);
}