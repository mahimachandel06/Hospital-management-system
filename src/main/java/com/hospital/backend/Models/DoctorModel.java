package com.hospital.backend.Models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

import jakarta.persistence.Id;

@Entity
public class DoctorModel {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String name;
    private String avatar;
    private String speciality;
    private String education;
    private int exprience;
    private int fees;
    private int successRate;

    public DoctorModel(String name , String avatar , String speciality,String education , int exprience , int fees , int successRate){
        this.name =name;
        this.avatar = avatar;
        this.speciality = speciality;
        this.education = education;
        this.exprience = exprience;
        this.fees = fees;
        this.successRate = successRate;

    }

    public DoctorModel(){

    }
    public Long getId(){
        return id;
    }

    public void setId(Long id){
        this.id = id;
    }

    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }

    public String getAvatar(){

        return avatar;
    }

    public void setAvatar(String avatar){
        this.avatar = avatar;
    }

    public String getSpeciality(){
        return speciality;
    }

    public void setSpeciality(String speciality){
        this.speciality = speciality;
    }

    public String getEducation(){
        return education;
    }

    public void setEducation(String education){
        this.education = education;
    }

    public int  getExp(){
        return exprience;
    }

    public void setExp(int exprience){
        this.exprience = exprience;
    }

    public int  getFee(){

        return fees;
    }

    public void setFee(int fees){
        this.fees = fees;
    }

    public int getSuccessRate(){
        return successRate;
    }

    public  void setSuccessRate(int successRate){
        this.successRate = successRate;
    }



    }

    

