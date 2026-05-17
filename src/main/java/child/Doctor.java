package child;

import parent.Staff;

import java.time.LocalDate;
import java.util.ArrayList;

public class Doctor extends Staff {
    public String department;
    protected ArrayList<String> assignedPatient = new ArrayList<>();

    public Doctor(String name, LocalDate birthDate, LocalDate hireDate, String department){
        super(name, birthDate, hireDate);
        this.department = department;
    }

    public Doctor(String name, LocalDate birthDate, LocalDate hireDate, String department, String assignedPatient){
        super(name, birthDate, hireDate);
        this.department = department;
        this.assignedPatient.add(assignedPatient);
    }

    public void setAssignedPatient(String assignedPatient){
        this.assignedPatient.add(assignedPatient);
    }
}
