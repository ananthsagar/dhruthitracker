package com.liquiddiet.tracker.service;

import java.io.OutputStream;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import com.liquiddiet.tracker.entity.*;
import com.liquiddiet.tracker.repository.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class TrackerService {

@Autowired
ActivityRepository activityRepo;

@Autowired
JuiceRepository juiceRepo;

@Autowired
ShotRepository shotRepo;

@Autowired
TrackingRepository trackingRepo;

public List<Activity> getActivities(){
return activityRepo.findAll();
}

public List<Juice> getJuices(){
return juiceRepo.findAll();
}

public List<Shot> getShots(){
return shotRepo.findAll();
}

public DailyTracking saveTracking(DailyTracking tracking){
return trackingRepo.save(tracking);
}
public List<DailyTracking> getCompletedActivitiesByDate(String date) {
    return trackingRepo.findByDate(LocalDate.parse(date));
}
public void generatePDF(List<String> juices,
        List<String> shots,
        List<CompletedActivity> activities,
        OutputStream outputStream) throws Exception {

Document document = new Document();
PdfWriter.getInstance(document, outputStream);

document.open();

Font titleFont = new Font(Font.FontFamily.HELVETICA, 20, Font.BOLD);
Font sectionFont = new Font(Font.FontFamily.HELVETICA, 14, Font.BOLD);
Font textFont = new Font(Font.FontFamily.HELVETICA, 12);

Paragraph title = new Paragraph("Liquid Diet Daily Tracker", titleFont);
title.setAlignment(Element.ALIGN_CENTER);
document.add(title);

document.add(new Paragraph(" "));
document.add(new Paragraph("Date: " + java.time.LocalDate.now(), textFont));

document.add(new Paragraph(" "));

// Juices
document.add(new Paragraph("Selected Juices", sectionFont));
for(String j : juices) {
document.add(new Paragraph("- " + j, textFont));
}

document.add(new Paragraph(" "));

// Shots
document.add(new Paragraph("Selected Shots", sectionFont));
for(String s : shots) {
document.add(new Paragraph("- " + s, textFont));
}

document.add(new Paragraph(" "));

// Activities Table
document.add(new Paragraph("Completed Activities", sectionFont));
document.add(new Paragraph(" "));

PdfPTable table = new PdfPTable(2);
table.setWidthPercentage(100);

PdfPCell c1 = new PdfPCell(new Phrase("Activity"));
c1.setBackgroundColor(BaseColor.LIGHT_GRAY);
table.addCell(c1);

PdfPCell c2 = new PdfPCell(new Phrase("Time Slot"));
c2.setBackgroundColor(BaseColor.LIGHT_GRAY);
table.addCell(c2);

for(CompletedActivity a : activities) {
table.addCell(a.getActivityName());
table.addCell(a.getTimeSlot());
}

document.add(table);

document.close();
}
}