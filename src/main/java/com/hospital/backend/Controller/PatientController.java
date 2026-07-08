package com.hospital.backend.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RestController;

import com.hospital.backend.Models.PatientModel;
import com.hospital.backend.Repo.PatientRepo;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;




@RestController
@CrossOrigin("*")
public class PatientController {

    @Autowired

    private PatientRepo patientRepo;

    @GetMapping("/api/Patients/list")
    public List<PatientModel> getPatients() {
        
        return patientRepo.findAll();
    }

    @PostMapping("/api/Patients/add")
    public void addPatient(@RequestBody PatientModel patient) {
        
        patientRepo.save(patient);
    }
    
    
    
}
