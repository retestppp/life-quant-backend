package com.example.exercise.controller;

import com.example.exercise.model.PersonInfo;
import com.example.exercise.service.PersonInfoService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/personInfo")
public class PersonInfoController {

    private final PersonInfoService personInfoService;

    @Autowired
    public PersonInfoController(PersonInfoService personInfoService) {
        this.personInfoService = personInfoService;
    }

    @GetMapping("/getPersonInfos")
    public List<PersonInfo> getPersonInfos() {
        log.info("getPersons");
        List<PersonInfo> list = new ArrayList<>();
        list = personInfoService.getPersonInfos();
        return list;
    }

    @GetMapping("/getPersonInfosListSize")
    public int getPersonInfosListSize() {
        int size = personInfoService.getPersonInfoListSize();
        return size;
    }

    @PostMapping("/addPersonInfo")
    public int insertPersonInfo(@RequestBody PersonInfo personInfo) {
        log.info("insertPerson");
        log.info("PersonInfo : {}", personInfo.toString());
        personInfoService.insertPersonInfo(personInfo);
        return personInfo.getId();
    }

    @PutMapping("/updatePersonInfo")
    public int updatePersonInfo(@RequestBody PersonInfo personInfo) {
        log.info("updatePerson");
        log.info("PersonInfo : {}", personInfo.toString());
        personInfoService.updatePersonInfo(personInfo);
        return personInfo.getId();
    }

    @PostMapping("/deletePersonInfo")
    public int deletePersonInfo(@RequestBody PersonInfo personInfo) {
        log.info("deletePerson");
        log.info("PersonInfo : {}", personInfo.toString());
        return personInfoService.deletePersonInfo(personInfo);
    }
}
