package child;

import parent.Patient;

import java.time.LocalDate;

public class Outpatient extends Patient {
    public LocalDate appointmentDate;

    public Outpatient(String name, LocalDate birthDate, String attendingDoctor, LocalDate appointmentDate){
        super(name, birthDate, attendingDoctor);
        this.appointmentDate = appointmentDate;
    }

    public void setAppointmentDate(LocalDate appointmentDate) {
        this.appointmentDate = appointmentDate;
    }
}
