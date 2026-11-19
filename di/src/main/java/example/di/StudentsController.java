package example.di;

import org.springframework.stereotype.Component;

@Component
public class StudentsController {

    private final StudentService studentdetails ;

    public StudentsController(StudentService studentdetails ) {
        this.studentdetails  = studentdetails ;
    }
    public void showstudents(){
        studentdetails .displayStudent();
    }
}

