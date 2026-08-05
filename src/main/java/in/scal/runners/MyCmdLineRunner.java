package in.scal.runners;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import in.scal.model.Student;
import in.scal.service.StudentService;

@Component
public class MyCmdLineRunner implements CommandLineRunner {

	@Autowired
	private StudentService student_service;
	
	@Override
	public void run(String... args) throws Exception {
		Scanner kb = new Scanner(System.in);
		String choice;
		List<Student> student_list = new ArrayList<>();
		do {		
				Student student = new Student();
			
				System.out.println("Enter roll: ");
				int roll = kb.nextInt();
				System.out.println("Enter name: ");
				String name = kb.next();
				System.out.println("Enter percentage: ");
				double percentage = kb.nextDouble();
				
//				DI in instance-var. through setters as of now
				student.setRoll(roll);
				student.setName(name);
				student.setPercentage(percentage);
				
				student_list.add(student);
		
				System.out.println("Want to add more student (Yes/No): ");
				choice = kb.next();
				
				System.out.println("Objects when Entity-class object is made every time as in usual way: " + student.hashCode());
		} while(choice.equalsIgnoreCase("Yes"));
		
		int[] results = student_service.addAllStudents(student_list);
		for(int result : results)
			System.out.println("Total record to be INSERTed are: " + result);
		
		kb.close();
	}

}
