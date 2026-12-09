/*Author: Nizarull Adib Khushairy bin Rosli
  Program Name: StudentProfile
  Description: Program to display student name, student ID, programme, semester and favourite language.
  Date: 9 December 2026
  Modified Date: 9 December 2026
  Version: 1.1.0*/

package studentprofile;

public class StudentProfile {

    public static void main(String[] args) {
        System.out.println("Name: Nizarull Adib Khushairy bin Rosli");
        System.out.println("Student ID: S88903");
        System.out.println("Programme: Bachelor of Computer Science (Cloud Computing Security)");
        System.out.println("Semester: Semester 1");
        System.out.println("Favourite Language: Java");

        // Call the new feature from the GradeMessage class
        GradeMessage.displayMessage();
    }
}
