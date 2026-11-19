package example.di;

public class StudentsController {

    private final StudentService studentdetails ;

    public StudentsController(StudentService studentdetails ) {
        this.studentdetails  = studentdetails ;
    }
    public void showstudents(){
        studentdetails .displayStudent();
    }
}

