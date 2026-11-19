package example.di;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class DiApplication {

	public static void main(String[] args) {

		 ApplicationContext container=SpringApplication.run(DiApplication.class, args);
		StudentsController controller =
				container.getBean(StudentsController.class);

		controller.showstudents();
	}

}
