package example.di;

import org.springframework.stereotype.Component;

@Component
public class StudentService {
    public void displayStudent() {
        System.out.println("Student Name: Tahia");
        System.out.println("Course: Computer Science");
    }
}
