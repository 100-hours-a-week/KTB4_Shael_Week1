package parent;

import grandparent.Person;

import java.time.LocalDate;

public class Staff extends Person {
    protected LocalDate hireDate;

    protected Staff(String name, LocalDate birthDate, LocalDate hireDate) {
        super(name, birthDate);
        this.hireDate = hireDate;
    }
}
