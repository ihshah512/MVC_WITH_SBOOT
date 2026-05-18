package com.CodingShuttle.youtube.LearningRESTAPIs.dto;

//WE DONT NEED TO CREATE GETTER SETTERS CONSTRUCTOR WE JUST NEED @DATA THAT WIL DO EVERYTHING
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class StudentDto {


    private long id;
    private String name;

    private String email;

}
