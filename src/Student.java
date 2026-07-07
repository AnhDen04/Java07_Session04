public class Student {
    private String studentId;
    private String studentName;
    private int age;

    public Student() {}

    public Student(String studentId, String studentName, int age) {
        this.studentId   = studentId;
        this.studentName = studentName;
        this.age         = age;
    }

    public void displayData() {
        System.out.printf("Mã SV: %s - Tên SV: %s - Tuổi: %d\n",
                this.studentId, this.studentName, this.age);
    }

    //Tính điểm trung bình 3 môn: Toán, Lý, Hóa
    public double calculateAvgScore(double math, double physics, double chemistry) {
        return (math + physics + chemistry) / 3.0;
    }
}