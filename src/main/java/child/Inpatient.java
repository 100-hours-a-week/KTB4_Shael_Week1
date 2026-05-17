package child;

import parent.Patient;

import java.time.LocalDate;

public class Inpatient extends Patient {
    protected LocalDate admissionDate;
    public LocalDate dischargeDate;
    public int roomNumber;

    public Inpatient(String name, LocalDate birthDate, String attendingDoctor, LocalDate admissionDate, LocalDate dischargeDate, int roomNumber){
        super(name, birthDate, attendingDoctor);
        this.admissionDate = admissionDate;
        this.dischargeDate = dischargeDate;
        this.roomNumber = roomNumber;
    }

    public void setRoomNumber(int roomNumber) {
        this.roomNumber = roomNumber;
    }
}
