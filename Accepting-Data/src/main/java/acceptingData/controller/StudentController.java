package acceptingData.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/student") // Base path for all student APIs
public class StudentController {

	// Injecting values from application.properties
	@Value("${name}")
	private String name;

	@Value("${age}")
	private int age;

	@Value("${subjects}")
	private List<String> subjects;

	/**
	 * 1. GET Student data from application.properties Example:
	 * http://localhost:8090/student/getFromProps
	 */
	@GetMapping("/getFromProps")
	public Student getStudentFromProps() {
		Student s = new Student();
		s.setName(name);
		s.setAge(age);
		s.setSubjects(subjects);
		return s;
	}

	/**
	 * 2. POST Student data using RequestBody (JSON in request body) Example: POST
	 * http://localhost:8090/student/create Body: { "name": "Sam", "age": 26,
	 * "subjects": ["Java", "Python", "JS"] }
	 */
	@PostMapping("/create")
	public Student createStudent(@RequestBody Student student) {
		return student; // Just echoing back the input
	}

	/**
	 * 3. GET Student data using PathVariable + Query Params Example:
	 * http://localhost:8090/student/fetch/name/Sam/age/26?subjects=Java&subjects=Python&subjects=JS
	 */
	@GetMapping("/fetch/name/{name}/age/{age}")
	public Student fetchStudent(@PathVariable String name, @PathVariable(name = "age") int studentAge,
			@RequestParam List<String> subjects) {

		Student s = new Student();
		s.setAge(studentAge);
		s.setName(name);
		s.setSubjects(subjects);
		return s;
	}

	/**
	 * 4. GET Student data using only Query Params Example:
	 * http://localhost:8090/student/getStudent?name=Sam&age=26&subjects=Java&subjects=Python&subjects=JS
	 */
	@GetMapping("/getStudent")
	public Student getStudent(@RequestParam String name, @RequestParam("age") int studentAge,
			@RequestParam List<String> subjects) {
		Student s = new Student();
		s.setAge(studentAge);
		s.setName(name);
		s.setSubjects(subjects);
		return s;
	}

	@PostMapping("/createByParams")
	public Student createStudentByParams(@RequestParam String name, @RequestParam int age,
			@RequestParam List<String> subjects) {
		Student s = new Student();
		s.setName(name);
		s.setAge(age);
		s.setSubjects(subjects);
		return s;
	}

}
