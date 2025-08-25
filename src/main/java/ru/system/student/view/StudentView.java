package ru.system.student.view;

import ru.system.student.dto.GetStudentDTO;

import java.util.Scanner;

public class StudentView {
    //1-find 2-del 3-add

    public static void runInterface() {
        Scanner scanner = new Scanner(System.in);

        int type = 0;
        try {
            type = scanner.nextInt();
        } catch (NumberFormatException ex) {
            System.out.println("Некорректные данные");
            runInterface();
        }

        if (type == 1) {
            //String ans =
        } else if (type == 2) {

        } else if (type == 3) {

        } else {
            System.out.println("Некорректные данные");
            runInterface();
        }

    }



}
