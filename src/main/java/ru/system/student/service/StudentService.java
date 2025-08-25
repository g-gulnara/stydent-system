package ru.system.student.service;

import ru.system.student.model.Passport;
import ru.system.student.model.Student;

import java.time.LocalDate;

public interface StudentService {
    Student GetStudent(String seria, String number);

    boolean DeleteStudent(String seria, String number);

    boolean SaveStudent(String name, String last_name, String seria, String number, LocalDate birth_date,
                        String birth_place, String faculty_name, String phone_number, String email, String address);


}
