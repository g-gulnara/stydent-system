package ru.system.student.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter

public class SaveStudentDTO {

    private String name;
    private String last_name;
    private String seria;
    private String number;
    private LocalDate birth_date;
    private String birth_place;
    private String faculty_name;
    private String phone_number;
    private String email;
    private String address;

}
