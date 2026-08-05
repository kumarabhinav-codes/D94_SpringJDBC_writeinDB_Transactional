package in.scal.repository;

import java.util.List;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import in.scal.model.Student;

@Repository
public class StudentRepository {
	
	private NamedParameterJdbcTemplate nm_param_jdbc_templt;

	//@Autowired
	public StudentRepository(NamedParameterJdbcTemplate nm_param_jdbc_templt) {
		this.nm_param_jdbc_templt = nm_param_jdbc_templt;
	}//as studied earlier that for the DI of an instance
	 //- either we do field-injection using @Autowired above the instance
	 //- or we do injection using @Autowired above the parameterized-constructor
	 //1st way i.e., doing field-injection is NOT recommended because it uses reflection technique thus, slow
	 //however, if there is only one parameterized-constructor, writing @Autowired above it is optional Spring 4.3 onwards hence, commented
	
	@Transactional
	public int[] addAllStudents(List<Student> student_list) {
		String dml = "Insert into STUDENTS values (:roll,:name,:percentage)";
		MapSqlParameterSource[] map_sql_param_src_arr = new MapSqlParameterSource[student_list.size()];
		for(int i=0; i<student_list.size(); i++) {
			MapSqlParameterSource map_sql_param_src = new MapSqlParameterSource();
			Student student = student_list.get(i);
			map_sql_param_src.addValue("roll", student.getRoll());
			map_sql_param_src.addValue("name", student.getName());
			map_sql_param_src.addValue("percentage", student.getPercentage());
			map_sql_param_src_arr[i] = map_sql_param_src;
		}
		int[] results = nm_param_jdbc_templt.batchUpdate(dml, map_sql_param_src_arr);
		return results;
	}
	
}
/* About @Transactional annotation:
 * - without @Transactional, say we try to INSERT 3 records with 1 duplicate roll-no., 
 * 	 2 will be INSERTed and 3rd the duplicate one will throw 'DuplicateKeyException';
 * - with @Transactional, say we try to INSERT 3 records with 1 duplicate roll-no., we'll achieve "Atomocity"
 * 	 i.e., none will be INSERT-committed i.e., Spring will Rollback the INSERTed ones 
 *   (OR all will be INSERTed if no duplicate value provided) hence, will throw 'DuplicateKeyException';
 *   [Atomicity -> in programming, either all done or none done]
 * - another Real-world e.g., a bank with 2 accounts having Account-id & Balance,
 *   101 has 50,000
 *   102 has 35,000
 *   101 wants to transfer 5,000 to 102
 *   so, 2 UPDATE SQLs will be needed, 1st for debit from 101 & 2nd for credit to 102
 *   say, 1st UPDATE SQL runs correctly 
 *   but, 2nd UPDATE SQL is encountered by an error due to some reasons
 *   so here, without @Transactional, 1st UPDATE will run and 2nd will throw exception
 *   therefore, 101 has money debited and balance remains 45,000 but 102 will not has it credited and balance remains 35,000
 *   hence, @Transactional is needed here so, atleast if any issue happens none of the UPDATEs SQL in a method will run;
 *   
 *   @Transactional can be applied at both the levels 
 *   a) method-level: when only 1 method has such above scenario based DMLs to be performed
 *   b) class-level : and if multiple methods have such above scenario based DMLs to be performed 
 *                    (like, 1 method for INSERT & 1 method for UPDATE)
 *                    then, either use @Transactional at every method-level or just use once at the class-level;
 *                    
 *   Hence, @Transactional is a MUST for Spring JPA / Spring Data JPA to avoid any risk of non-Atomicity;
 *   [see next exercise]
 */