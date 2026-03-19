package com.liquiddiet.tracker.controller;

import com.liquiddiet.tracker.entity.*;
import com.liquiddiet.tracker.service.*;

import jakarta.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/tracker")
public class TrackerController {

@Autowired
TrackerService service;

@GetMapping("/activities")
public List<Activity> activities(){
return service.getActivities();
}

@GetMapping("/juices")
public List<Juice> juices(){
return service.getJuices();
}

@GetMapping("/shots")
public List<Shot> shots(){
return service.getShots();
}

@PostMapping("/save")
public DailyTracking save(@RequestBody DailyTracking tracking){
return service.saveTracking(tracking);
}
@GetMapping("/completed")
public List<DailyTracking> completedActivities(@RequestParam String date) {
	 LocalDate localDate = LocalDate.parse(date);
    return service.getCompletedActivitiesByDate(date);
}
@PostMapping("/pdf")
public void generatePDF(@RequestBody PdfRequest request,
                        HttpServletResponse response) throws Exception {

    response.setContentType("application/pdf");
    response.setHeader("Content-Disposition", "attachment; filename=daily-tracker.pdf");

    service.generatePDF(
            request.getJuices(),
            request.getShots(),
            request.getActivities(),
            response.getOutputStream()
    );
}

}