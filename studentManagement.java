public class studentManagement {

    // Student Class
    static class Student {
        int studentId;
        String name;
        String email;
        String mobile;
        String course;
        String batch;
        double fees;
        String admissionDate;
        String status;

        // Constructor
        Student(int studentId, String name, String email, String mobile,
                String course, String batch, double fees,
                String admissionDate, String status) {

            this.studentId = studentId;
            this.name = name;
            this.email = email;
            this.mobile = mobile;
            this.course = course;
            this.batch = batch;
            this.fees = fees;
            this.admissionDate = admissionDate;
            this.status = status;
        }

        // Display Method
        void display() {
            System.out.println("Student ID    : " + studentId);
            System.out.println("Name          : " + name);
            System.out.println("Email         : " + email);
            System.out.println("Mobile        : " + mobile);
            System.out.println("Course        : " + course);
            System.out.println("Batch         : " + batch);
            System.out.println("Fees          : " + fees);
            System.out.println("Admission Date: " + admissionDate);
            System.out.println("Status        : " + status);
            System.out.println("-----------------------------------");
        }
    }

    public static void main(String[] args) {

        // Creating 3 Student Objects
        Student s1 = new Student(
                101,
                "Deepanshu Lahoria",
                "deepanshu@gmail.com",
                "9876543210",
                "Java",
                "J101",
                25000,
                "2025-01-10",
                "Active"
        );

        Student s2 = new Student(
                102,
                "Diya Gupta",
                "diya@gmail.com",
                "9876543211",
                "Python",
                "P201",
                22000,
                "2025-02-15",
                "Active"
        );

        Student s3 = new Student(
                103,
                "Moksha Dev",
                "moksha@gmail.com",
                "9876543212",
                "Web Development",
                "W301",
                28000,
                "2025-03-20",
                "Inactive"
        );

        // Printing Details
        System.out.println("===== STUDENT DETAILS =====");
        s1.display();
        s2.display();
        s3.display();
    }
}