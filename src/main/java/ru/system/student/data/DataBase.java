package ru.system.student.data;

import ru.system.student.model.Faculty;
import ru.system.student.model.Passport;
import ru.system.student.model.Student;

import java.util.Map;
import java.util.HashMap;
import java.util.List;

public class DataBase {
    public static final Map<Passport, Student> STUDENTS = new HashMap<>();
    public static final List<Faculty> FACULTIES = List.of(
            new Faculty("Math", "+7000000000", "math@mail.ru"),
            new Faculty("Physics", "+7000000001", "phys@mail.ru"),
            new Faculty("Economy", "+7000000002", "econ@mail.ru")
    );

}
