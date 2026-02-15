package com.example.exercise.mapper;

import com.example.exercise.model.PersonInfo;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Mapper
public interface PersonInfoMapper {
    List<PersonInfo> getPersonInfos();

    int insertPersonInfo(PersonInfo personInfo);

    int updatePersonInfo(PersonInfo personInfo);

    int deletePersonInfo(int id);

    PersonInfo getPersonInfo(int id);
}
