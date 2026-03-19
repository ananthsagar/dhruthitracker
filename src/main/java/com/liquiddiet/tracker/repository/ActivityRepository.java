package com.liquiddiet.tracker.repository;

import com.liquiddiet.tracker.entity.Activity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ActivityRepository extends JpaRepository<Activity,Long>{}