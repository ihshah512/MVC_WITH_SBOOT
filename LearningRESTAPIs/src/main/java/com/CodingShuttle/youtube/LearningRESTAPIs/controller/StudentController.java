package com.CodingShuttle.youtube.LearningRESTAPIs.controller;



import com.CodingShuttle.youtube.LearningRESTAPIs.dto.StudentDto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

    @GetMapping("/student")
    public StudentDto getStudent(){

        return new StudentDto(41, "Imran", "optiimran@gmail.com" );
    }

    @GetMapping("/student/{id}")
    public StudentDto getStudentById(){
//HTTP MESSAGE CONVERTER WILL CONVERT THIS OBJECT INTO JSON DATA ON WEBSTIE
        return new StudentDto(41, "Arizonan", "rizwan@gmail.com");
    }

}
