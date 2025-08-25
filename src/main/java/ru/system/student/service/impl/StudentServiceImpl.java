package ru.system.student.service.impl;

import lombok.Getter;
import lombok.Setter;
import ru.system.student.model.Faculty;
import ru.system.student.model.Passport;
import ru.system.student.model.Student;
import ru.system.student.service.StudentService;

import java.time.LocalDate;

import static ru.system.student.data.DataBase.FACULTIES;
import static ru.system.student.data.DataBase.STUDENTS;

@Getter
@Setter

public class StudentServiceImpl implements StudentService {

    @Override
    public Student GetStudent(String seria, String number) {
        Passport passport = STUDENTS.keySet()
                .stream()
                .filter(student -> student.getSeria().equals(seria) && student.getNumber().equals(number))
                .findFirst().orElse(null);

        return STUDENTS.get(passport);
    }

    @Override
    public boolean DeleteStudent(String seria, String number) {
        STUDENTS.keySet()
                .stream()
                .filter(student -> student.getSeria().equals(seria) && student.getNumber().equals(number))
                .forEach(STUDENTS::remove);

        return true;
    }

    @Override
    public boolean SaveStudent(String name, String last_name, String seria, String number, LocalDate birth_date, String birth_place, String faculty_name, String phone_number, String email, String address) {

        Passport passport = new Passport(name, last_name, birth_date, birth_place, seria, number);
        Faculty faculty = FACULTIES
                .stream()
                .filter(fac_value -> fac_value.getName().equals(faculty_name))
                .findFirst()
                .orElse(null);
        Student student = new Student(phone_number, email, address, faculty);
        STUDENTS.put(passport, student);

        return true;
    }
}
