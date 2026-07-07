public class Main {
    public static void main(String[] args) {
        //1. Khởi tạo đối tượng sinh viên
        Student student = new Student("SV001", "Nguyễn Văn A", 20);

        //2. Hiển thị thông tin sinh viên
        student.displayData();

        //3. Tính và in điểm trung bình 3 môn
        double avgScore = student.calculateAvgScore(8.5, 7.0, 9.0);
        System.out.printf("Điểm trung bình 3 môn là: %.2f\n", avgScore);
    }
}