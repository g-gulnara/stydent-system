package ru.system.student.model;

import lombok.*;

import java.time.LocalDate;
import java.util.Objects;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor

public class Passport {
    private String name;
    private String last_name;
    private LocalDate birth_date;
    private String birth_place;
    private String seria;
    private String number;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Passport passport = (Passport) o;
        return Objects.equals(name, passport.name) && Objects.equals(last_name, passport.last_name)
                && Objects.equals(birth_date, passport.birth_date) && Objects.equals(birth_place, passport.birth_place)
                && Objects.equals(seria, passport.seria) && Objects.equals(number, passport.number);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, last_name, birth_date, birth_place, seria, number);
    }
}
