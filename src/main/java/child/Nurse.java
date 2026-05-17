package child;

import parent.Staff;

import java.time.LocalDate;

public class Nurse extends Staff {
    protected String attendingDoctor;

    protected Nurse(String name, LocalDate birthDate, LocalDate hireDate, String attendingDoctor){
        super(name, birthDate, hireDate);
        this.attendingDoctor = attendingDoctor;
    }
}
