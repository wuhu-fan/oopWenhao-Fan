import java.util.ArrayList;
import java.util.Scanner;

public class AssignmentOne {
    private static ArrayList<Appointment> appointments = new ArrayList<>();
    private static Scanner  scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Part 3 – Using classes and objects
        System.out.println("Part 3 – Using classes and objects");

        // 创建三个全科医生对象
        GeneralPractitioner gp1 = new GeneralPractitioner(101, "Dr. Smith", "Family Medicine", "City Clinic");
        GeneralPractitioner gp2 = new GeneralPractitioner(102, "Dr. Johnson", "General Practice", "Northside Medical");
        GeneralPractitioner gp3 = new GeneralPractitioner(103, "Dr. Williams", "Primary Care", "West End Health");

        // 创建两个专科医生对象
        Specialist spec1 = new Specialist(201, "Dr. Brown", "Cardiology", "Cardiology Department", true);
        Specialist spec2 = new Specialist(202, "Dr. Davis", "Orthopedics", "Orthopedics Department", false);

        // 打印所有健康专业人员的详细信息
        gp1.displayHealthProfessionalDetails();
        gp2.displayHealthProfessionalDetails();
        gp3.displayHealthProfessionalDetails();
        spec1.displayHealthProfessionalDetails();
        spec2.displayHealthProfessionalDetails();

        System.out.println("---");

        // Part 5 – Collection of appointments
        System.out.println("Part 5 – Collection of appointments");

        // 创建预约
        createAppointment("John Doe", "0412345678", "09:00", gp1);
        createAppointment("Jane Smith", "0498765432", "10:30", gp2);
        createAppointment("Bob Wilson", "0411222333", "14:00", spec1);
        createAppointment("Alice Brown", "0444555666", "15:30", spec2);

        // 打印现有预约
        printExistingAppointments();

        // 取消一个预约
        cancelBooking("0498765432");

        // 再次打印现有预约以展示更新后的集合
        printExistingAppointments();

        System.out.println("---");

        scanner.close();
    }

    // 创建新预约并添加到ArrayList的方法
    public static void createAppointment(String patientName, String patientMobile, String timeSlot, HealthProfessional doctor) {
        // 验证必要信息
        if (patientName == null || patientName.trim().isEmpty() ||
                patientMobile == null || patientMobile.trim().isEmpty() ||
                timeSlot == null || timeSlot.trim().isEmpty() ||
                doctor == null) {
            System.out.println("Error: All appointment details are required. Appointment not created.");
            return;
        }

        Appointment newAppointment = new Appointment(patientName, patientMobile, timeSlot, doctor);
        appointments.add(newAppointment);
        System.out.println("Appointment created successfully for " + patientName + " at " + timeSlot);
    }

    // 显示ArrayList中现有预约的方法
    public static void printExistingAppointments() {
        if (appointments.isEmpty()) {
            System.out.println("No existing appointments.");
            return;
        }

        System.out.println("Existing Appointments:");
        System.out.println("======================");
        for (int i = 0; i < appointments.size(); i++) {
            System.out.println("Appointment " + (i + 1) + ":");
            appointments.get(i).displayAppointmentDetails();
        }
    }

    // 使用患者手机号取消预约的方法
    public static void cancelBooking(String patientMobile) {
        if (patientMobile == null || patientMobile.trim().isEmpty()) {
            System.out.println("Error: Mobile number is required to cancel booking.");
            return;
        }

        boolean found = false;
        for (int i = 0; i < appointments.size(); i++) {
            if (appointments.get(i).getPatientMobile().equals(patientMobile)) {
                String patientName = appointments.get(i).getPatientName();
                appointments.remove(i);
                System.out.println("Appointment for " + patientName + " (Mobile: " + patientMobile + ") has been cancelled.");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Error: No appointment found with mobile number " + patientMobile);
        }
    }
}
