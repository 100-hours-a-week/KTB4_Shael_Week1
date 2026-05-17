package grandparent;

import java.time.LocalDate;

public class Person {
    public String name;
    protected LocalDate birthDate;

    protected Person(String name, LocalDate birthDate){
        this.name = name;
        this.birthDate = birthDate;
    }
}
