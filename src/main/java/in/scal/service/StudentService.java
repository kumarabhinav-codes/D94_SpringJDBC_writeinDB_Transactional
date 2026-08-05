package in.scal.service;

import java.util.List;

import org.springframework.stereotype.Service;

import in.scal.model.Student;
import in.scal.repository.StudentRepository;

@Service
public class StudentService {

	private StudentRepository student_repo;

	//@Autowired
	public StudentService(StudentRepository student_repo) {
		this.student_repo = student_repo;
	}//as studied earlier that for the DI of an instance
	 //- either we do field-injection using @Autowired above the instance
	 //- or we do injection using @Autowired above the parameterized-constructor
	 //1st way i.e., doing field-injection is NOT recommended because it uses reflection technique thus, slow
	 //however, if there is only one parameterized-constructor, writing @Autowired above it is optional Spring 4.3 onwards hence, commented
	 
	public int[] addAllStudents(List<Student> student_list) {
		return student_repo.addAllStudents(student_list);
	}
	
}
