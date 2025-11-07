public class GeneralPractitioner extends HealthProfessional {
    // 额外的实例变量来区分GP和其他健康专业人员
    private String clinicLocation;

    // 默认构造函数
    public GeneralPractitioner() {
        super();
        this.clinicLocation = "Unknown";
    }

    // 带参数的构造函数
    public GeneralPractitioner(int id, String name, String specialty, String clinicLocation) {
        super(id, name, specialty);
        this.clinicLocation = clinicLocation;
    }

    // 打印健康专业人员详情的方法
    public void displayHealthProfessionalDetails() {
        System.out.println("Health Professional Type: General Practitioner");
        System.out.println("The health professional details are:");
        super.displayDetails();
        System.out.println("Clinic Location: " + clinicLocation);
        System.out.println("------------------------");
    }

    // Getter 和 Setter
    public String getClinicLocation() {
        return clinicLocation;
    }

    public void setClinicLocation(String clinicLocation) {
        this.clinicLocation = clinicLocation;
    }
}
