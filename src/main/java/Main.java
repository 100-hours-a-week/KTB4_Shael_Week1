import child.Doctor;
import child.Inpatient;
import child.Outpatient;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        int response;
        String attendingDoctor;
        LocalDate date;

        Scanner sc = new Scanner(System.in);

        ArrayList<Doctor> doctors = initDataDoctor();
        ArrayList<Doctor> orthopedics = new ArrayList<>();
        ArrayList<Doctor> pediatrics = new ArrayList<>();
        ArrayList<Doctor> thoracic = new ArrayList<>();
        ArrayList<Inpatient> inpatients = initDataInpatient();
        ArrayList<Outpatient> outAppointment = new ArrayList<>();

        for(int i=0; i<6; i++){
            if(doctors.get(i).department.equals("정형외과"))
                orthopedics.add(doctors.get(i));
            else if(doctors.get(i).department.equals("소아과"))
                pediatrics.add(doctors.get(i));
            else
                thoracic.add(doctors.get(i));
        }

        while(true) {
            System.out.println("안녕하세요. 개구리 병원입니다.\n해당하는 메뉴를 선택해주세요.\n*종료하려면 아무키나 누르세요*\n1. 외래 환자\t2. 입원 환자");
            response = sc.nextInt();
            sc.nextLine();

            if(response != 1 && response != 2)
                break;
            System.out.println("이름과 생년월일을 입력해주세요.\n* 이름 YYYY-MM-DD 형식으로 작성해주세요. *");
            String[] info = sc.nextLine().split(" ");

            if(response == 1){
                System.out.println("1. 예약\t2. 예약 취소\t3. 예약일 변경\t4. 예약 확인");
                response = sc.nextInt();
                if(response == 1){
                    System.out.println("1. 정형외과\t2. 소아과\t3. 흉부외과");
                    response = sc.nextInt();
                    sc.nextLine();
                    if(response == 1) {
                        showDoctor(orthopedics);
                        attendingDoctor = sc.nextLine();
                    }
                    else if (response == 2) {
                        showDoctor(pediatrics);
                        attendingDoctor = sc.nextLine();
                    }
                    else {
                        showDoctor(thoracic);
                        attendingDoctor = sc.nextLine();
                    }
                    System.out.println("예약일을 YYYY-MM-DD 형식으로 작성해주세요.");
                    date = LocalDate.parse(sc.nextLine());
                    Outpatient outpatient = new Outpatient(info[0], LocalDate.parse(info[1]), attendingDoctor, date);
                    outAppointment.add(outpatient);
                    for(int i=0; i<doctors.size();i++){
                        if(doctors.get(i).name.equals(attendingDoctor)) {
                            doctors.get(i).setAssignedPatient(info[0]);
                            break;
                        }
                    }
                    System.out.println("예약이 완료되었습니다.");
                }
                else if(response == 2 || response == 3 || response == 4){
                    ArrayList<Integer> num = new ArrayList<>();
                    for(int i=0; i<outAppointment.size(); i++) {
                        if (outAppointment.get(i).name.equals(info[0]))
                            num.add(i);
                    }

                    if(!num.isEmpty() && response == 2){
                        System.out.println("취소하고 싶은 예약을 선택해주세요.");
                        showAppointment(outAppointment, num);
                        response = sc.nextInt();
                        outAppointment.remove((num.get(response)).intValue());
                        System.out.println("예약 취소가 완료되었습니다.");
                    }
                    else if (!num.isEmpty() && response == 3) {
                        System.out.println("변경하고 싶은 예약을 선택해주세요.");
                        showAppointment(outAppointment, num);
                        response = sc.nextInt();
                        sc.nextLine();
                        System.out.println("변경하고 싶은 예약일을 YYYY-MM-DD 형식으로 작성해주세요.");
                        date = LocalDate.parse(sc.nextLine());
                        outAppointment.get(num.get(response)).setAppointmentDate(date);
                        System.out.println("예약일 변경이 완료되었습니다.");
                    } else if (!num.isEmpty()) {
                        System.out.println("아래와 같은 예약이 존재합니다.");
                        showAppointment(outAppointment, num);
                    } else
                        System.out.println("예약된 건이 존재하지 않습니다.");
                }
                else
                    System.out.println("잘못 누르셨습니다.");
            }
            else{
                Integer index = null;
                for(int i=0; i<inpatients.size(); i++){
                    if(inpatients.get(i).name.equals(info[0])){
                        index = i;
                        break;
                    }
                }
                if(index != null){
                    System.out.println("원하는 메뉴를 선택해주세요.\n1. 퇴원일 조회\t2. 병실 조회\t3. 병실 변경");
                    response = sc.nextInt();
                    if(response == 1)
                        System.out.println(inpatients.get(index).dischargeDate);
                    else if (response == 2)
                        System.out.println(inpatients.get(index).roomNumber);
                    else{
                        boolean possible = false;
                        System.out.println("원하는 병실을 입력해주세요.\n*병실은 300-320까지 존재합니다.*");
                        int room = sc.nextInt();
                        if(room>=300 && room<=320){
                            for(int i=0; i<inpatients.size(); i++){
                                if(inpatients.get(i).roomNumber == room){
                                    possible = false;
                                    break;
                                }
                                else
                                    possible = true;
                            }
                            if(possible){
                                inpatients.get(index).setRoomNumber(room);
                                System.out.println("병실이 변경되었습니다.");
                            }
                            else
                                System.out.println("입력한 병실이 유효하지 않습니다.");
                        }
                        else
                            System.out.println("입력한 병실이 유효하지 않습니다.");
                    }
                }
                else
                    System.out.println("입원 내역이 존재하지 않습니다.");
                }
        }
    }

    private static ArrayList<Doctor> initDataDoctor(){
        ArrayList<Doctor> d = new ArrayList<>();
        Doctor d1 = new Doctor("의사1", LocalDate.parse("1965-03-27"), LocalDate.parse("2020-04-15"), "정형외과", "환자1");
        d.add(d1);
        Doctor d2 = new Doctor("의사2", LocalDate.parse("1965-03-27"), LocalDate.parse("2020-04-15"), "정형외과");
        d.add(d2);
        Doctor d3 = new Doctor("의사3", LocalDate.parse("1965-03-27"), LocalDate.parse("2020-04-15"), "소아과", "환자2");
        d.add(d3);
        Doctor d4 = new Doctor("의사4", LocalDate.parse("1965-03-27"), LocalDate.parse("2020-04-15"), "소아과", "환자3");
        d.add(d4);
        Doctor d5 = new Doctor("의사5", LocalDate.parse("1965-03-27"), LocalDate.parse("2020-04-15"), "흉부외과");
        d.add(d5);
        Doctor d6 = new Doctor("의사6", LocalDate.parse("1965-03-27"), LocalDate.parse("2020-04-15"), "흉부외과");
        d.add(d6);

        return d;
    }

    private static ArrayList<Inpatient> initDataInpatient() {
        ArrayList<Inpatient> i = new ArrayList<>();
        Inpatient i1 = new Inpatient("환자1", LocalDate.parse("1966-03-27"), "의사1", LocalDate.parse("2026-03-27"), LocalDate.parse("2026-05-27"), 308);
        i.add(i1);
        Inpatient i2 = new Inpatient("환자2", LocalDate.parse("2014-10-24"), "의사3", LocalDate.parse("2026-06-12"), LocalDate.parse("2026-06-14"), 309);
        i.add(i2);
        Inpatient i3 = new Inpatient("환자3", LocalDate.parse("2020-12-05"), "의사4", LocalDate.parse("2025-05-25"), LocalDate.parse("2026-06-02"), 310);
        i.add(i3);

        return i;
    }
    private static void showDoctor(ArrayList<Doctor> doctor){
        System.out.println("원하는 의사 이름을 작성해주세요.");
        System.out.println(doctor.get(0).name);
        System.out.println(doctor.get(1).name);
    }
    private static void showAppointment(ArrayList<Outpatient>op, ArrayList<Integer> num){
        for(int i=0; i<num.size(); i++){
            System.out.println(i + ". 진료일 : " + op.get(num.get(i)).appointmentDate + " 담당의 : " + op.get(num.get(i)).attendingDoctor);
        }
    }
}