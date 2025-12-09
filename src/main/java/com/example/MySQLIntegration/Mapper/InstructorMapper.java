package com.example.MySQLIntegration.Mapper;


import com.example.MySQLIntegration.DTO.InstructorDTO;
import com.example.MySQLIntegration.Entity.Instructor;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface InstructorMapper {


    InstructorMapper instance= Mappers.getMapper(InstructorMapper.class);

    @Mapping(source = "id", target = "instructorId")
    @Mapping(source = "department.id", target = "departmentId")
    InstructorDTO toDTO(Instructor instructor);


    @Mapping(source = "instructorId", target = "id")
    @Mapping(source = "departmentId",target = "department.id")
    Instructor toEntity(InstructorDTO dto);


}
