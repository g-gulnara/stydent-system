package ru.system.student;

import ru.system.student.dto.DeleteStudentDTO;
import ru.system.student.dto.GetStudentDTO;
import ru.system.student.dto.SaveStudentDTO;
import ru.system.student.model.Student;
import ru.system.student.service.StudentService;
import ru.system.student.service.impl.StudentServiceImpl;

public class StudentController {

    StudentService studentService = new StudentServiceImpl();

    public Student getStudent(GetStudentDTO studentDTO) {
        return studentService.GetStudent(studentDTO.getSeria(), studentDTO.getNumber());
    }

    public boolean deleteStudent(DeleteStudentDTO studentDTO) {
        return studentService.DeleteStudent(studentDTO.getSeria(), studentDTO.getNumber());
    }

    public boolean saveStudent(SaveStudentDTO studentDTO) {
        return studentService.SaveStudent(studentDTO.getName(), studentDTO.getLast_name(), studentDTO.getSeria(),
                studentDTO.getNumber(), studentDTO.getBirth_date(), studentDTO.getBirth_place(),
                studentDTO.getFaculty_name(), studentDTO.getPhone_number(), studentDTO.getEmail(),
                studentDTO.getAddress());
    }
}
