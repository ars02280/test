public class Main {

    public static void main(String[] args) {

        Student[] students = new Student[5];

        students[0] = new Student("Ars Bog", 1, "SE");
        students[1] = new Student("Bob Tate", 2, "DJ");
        students[2] = new Student("Alibi Adi", 3, "SE");
        students[3] = new Student("Magjan Echo", 4, "CS");
        students[4] = new Student("Emma Black", 5, "CS");

        students[0].updateGPA(3.9);
        students[0].addCredits(90);

        students[1].updateGPA(3.2);
        students[1].addCredits(60);

        students[2].updateGPA(3.7);
        students[2].addCredits(75);

        students[3].updateGPA(2.9);
        students[3].addCredits(45);

        students[4].updateGPA(3.6);
        students[4].addCredits(80);

        for (Student s : students) {
            System.out.println(s);
        }

        Course course = new Course("Object-Oriented Programming", "Miss Jane", 5);
        for (int i = 0; i < students.length; i++) {
            course.addStudent(students[i], i);
        }

        System.out.println("\nCourse Average GPA: " + course.courseAverageGPA());
        System.out.println("Highest Credit Student: " + course.highestCreditStudent());
        System.out.println("\nTop Student: " + getTopStudent(students));
        System.out.println("Honors Count: " + countHonors(students));
        System.out.println("Total Credits: " + totalCredits(students));
    }

    public static Student getTopStudent(Student[] arr) {
        Student top = null;
        for (Student s : arr) {
            if (top == null || s.getGpa() > top.getGpa()) {
                top = s;
            }
        }
        return top;
    }
    public static int countHonors(Student[] arr) {
        int count = 0;
        for (Student s : arr) {
            if (s.isHonors()) {
                count++;
            }
        }
        return count;
    }

    public static int totalCredits(Student[] arr) {
        int sum = 0;
        for (Student s : arr) {
            sum += s.getCredits();
        }
        return sum;
    }
}