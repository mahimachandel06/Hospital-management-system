package com.hospital.backend.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RestController;

import com.hospital.backend.Models.AppointmentModel;
import com.hospital.backend.Repo.AppointmentRepo;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@CrossOrigin("*")
public class AppointmentController {
    
    @Autowired
    private AppointmentRepo appointmentRepo;

    @GetMapping("/api/appointment/list")
    public List<AppointmentModel>getAppointment() {
        return appointmentRepo.findAll();
    }

    @PostMapping("/api/appointment/add")
    public void addAppointment(@RequestBody AppointmentModel Appointment) {
    
        appointmentRepo.save(Appointment);
        
    }
    
    










}
