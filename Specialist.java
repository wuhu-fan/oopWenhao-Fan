public class Specialist extends HealthProfessional {
    // 额外的实例变量来区分专科医生和其他健康专业人员
    private String department;
    private boolean available;

    // 默认构造函数
    public Specialist() {
        super();
        this.department = "Unknown";
        this.available = true;
    }

    // 带参数的构造函数
    public Specialist(int id, String name, String specialty, String department, boolean available) {
        super(id, name, specialty);
        this.department = department;
        this.available = available;
    }

    // 打印健康专业人员详情的方法
    public void displayHealthProfessionalDetails() {
        System.out.println("Health Professional Type: Specialist");
        System.out.println("The health professional details are:");
        super.displayDetails();  // 修正：调用基类的正确方法名
        System.out.println("Department: " + department);
        System.out.println("Available: " + (available ? "Yes" : "No"));
        System.out.println("------------------------");
    }

    // Getter 和 Setter 方法
    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}