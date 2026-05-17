package parent;

import grandparent.Person;

import java.time.LocalDate;

public class Patient extends Person {
    public String attendingDoctor;

    protected Patient(String name, LocalDate birthDate, String attendingDoctor){
        super(name, birthDate);
        this.attendingDoctor = attendingDoctor;
    }
}