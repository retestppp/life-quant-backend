package com.example.exercise.service;

import com.example.exercise.controller.CustomBotController;
import com.example.exercise.mapper.PersonInfoMapper;
import com.example.exercise.model.PersonInfo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class PersonInfoService {

    @Autowired
    private PersonInfoMapper personInfoMapper;

    @Autowired
    CustomBotController customBotController;

    public List<PersonInfo> getPersonInfos() {
        List<PersonInfo> list = personInfoMapper.getPersonInfos();
        log.info("getPersons 서비스에서의 로그 log 개수 {}", list.size());
        return list;
    }

    public int getPersonInfoListSize() {
        List<PersonInfo> list = personInfoMapper.getPersonInfos();
        return list.size();
    }

    public int insertPersonInfo(PersonInfo personInfo) {
        int adjustCal = getAdjsutCalory(personInfo);
        personInfo.setAdjustCal(adjustCal);
        return personInfoMapper.insertPersonInfo(personInfo);
    }

    public int updatePersonInfo(PersonInfo personInfo) {
        int adjustCal = getAdjsutCalory(personInfo);
        personInfo.setAdjustCal(adjustCal);
        return personInfoMapper.updatePersonInfo(personInfo);
    }

    public int deletePersonInfo(PersonInfo personInfo) {
        return personInfoMapper.deletePersonInfo(personInfo.getId());
    }

    public int getAdjsutCalory(int id) {
          PersonInfo personInfo = personInfoMapper.getPersonInfo(id);
            return getAdjsutCalory(personInfo);
    }
    public int getAdjsutCalory(PersonInfo personInfo) {
        double weight = personInfo.getWeight(); // in kg
        double height = personInfo.getHeight(); // in cm
        int age = personInfo.getAge(); // in years
        double bmr = 0;
        double caloriesNeeded = 0;
        if (personInfo.getGender().equals("Male")) {
            // Calculate BMR using the Mifflin-St Jeor Equation for men
            bmr = 10 * weight + 6.25 * height - 5 * age + 5;
            // Assume sedentary lifestyle, so activity factor is 1.2
            caloriesNeeded = bmr * 1.2;
            System.out.println("Male " + caloriesNeeded);
            // Calculate BMR using the Mifflin-St Jeor

        } else {
            // Calculate BMR using the Mifflin-St Jeor Equation for men
            bmr = 10 * weight + 6.25 * height - 5 * age  - 161;
            // Assume sedentary lifestyle, so activity factor is 1.2
            caloriesNeeded = bmr * 1.2;
            System.out.println("Female " + caloriesNeeded);
            // Calculate BMR using the Mifflin-St Jeor
        }
        int adjustCal = (int) Math.round(caloriesNeeded);
        return adjustCal;
    }
}
