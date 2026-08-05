package in.scal;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class SpringBootApp {
	
	public static void main(String[] args) {
		System.out.println("Container started..."); //this will be printed BEFORE all the steps done by SpringBoot
		ConfigurableApplicationContext spring_ioc_container = SpringApplication.run(SpringBootApp.class, args);
		System.out.println("Container started..."); //this will be printed AFTER all the steps done by SpringBoot
		
		/***** this proves that the container is invoked once run() executes *****/
		
		System.out.println("Return-type of run(): " + spring_ioc_container.getClass().getName());
		//this shows the class name w.r.t. 'spring-boot-starter' dependency added in pom.xml i.e., 'AnnotationConfigApplicationContext'
		//and when we add the dependency 'spring-boot-starter-web', class name w.r.t. it will be shown i.e., 'AnnotationConfigServletWebServerApplicationContext'
	}	

}
/* 
 * the above @SpringBootApplication has 3 IMP annotations as:
 * - @SpringBootConfiguration -> marks the same class as configuration class & source of bean-definition [@Bean can be here for bean-object creation]
 * - @ComponentScan           -> scans for & creates bean-object of classes having components (@Component), configurations & services in the same and sub-packages
 * - @EnableAutoConfiguration -> auto-configures the application as per dependencies added in POM
 * 
 * Thus, @SpringBootApplication automatically starts the Spring-IOC-Container, performs ComponentScan and creates bean-objects; 
 * 
 * "SpringApplication.run()" method does 5 things here:-
 * ---------------------------------------------------
 * 1st: creates instance (object) of self class i.e., 'SpringApplication'
 * 
 * 2nd: prepares the environment i.e.,
 * 		- loads application environment
 *      - loads properties files, configuration files or any environment specific settings
 *      - loads Spring banner/logo in the terminal/console-window 
 *        (for custom banner-> https://www.asciiart.eu/text-to-ascii-art
 *        					-> https://patorjk.com/software/taag/#p=display&f=Graffiti&t=Abhinav+&x=none&v=4&h=4&w=80&we=false)
 *      
 * 3rd: creates Application context i.e., Spring-IOC-Container object based on the type of application i.e.,
 * 		- Stand-alone application / Desktop application -> made by using 'spring-boot-starter' so, 'AnnotationConfigApplicationContext' object is created;
 * 		- Web-based application -> made by using 'spring-boot-starter-web' so, 'AnnotationConfigServletWebServerApplicationContext' object is created;
 * 		- Reactive application (does asynchronous programming, sort of multi-threading)
 * 		and finally, beans are instantiated & Autowired
 * 
 * 4th: refreshes the container i.e., SpringBoot lifecycle is completed
 * 		- all beans created
 * 		- all DIs done
 * 		- application is ready to be used
 * 
 * 5th: this phase is done ONLY when we have used Runners i.e., coded or made classes implementing Runners (i.e., components i.e., these are beans only),
 * 		these execute immediately after the SpringBoot application runs (just like, after an object is created, constructors are called), 
 * 		Runners (interfaces) are of 2 types-
 * 		a) CommandLineRunner -> uses Positional Arguments: simple string arguments like we pass in core-java-application from command-line
 * 		b) ApplicationRunner -> uses Option   Arguments  : arguments passed in key-value pair (key is prefixed by --) from command-line
 * 		these have run() method called with command-line arguments after the context is fully loaded;
 * 		used for initialization logics like,
 * 		- saving sample data in DB
 * 		- populating static data from DB in cache
 * 		- performing start-up checks, etc.
 * 
 * Also, "SpringApplication.run()" returns the object-reference of 
 * 'ConfigurableApplicationContext' interface which is parent of the classes 
 * 'AnnotationConfigApplicationContext' &
 * 'AnnotationConfigServletWebServerApplicationContext';
 */