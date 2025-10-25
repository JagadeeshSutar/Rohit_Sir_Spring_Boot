package studentManagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import studentManagement.dto.ResponseStructure;
import studentManagement.entity.Student;
import studentManagement.service.StudentService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;


@RestController
@RequestMapping("/student")
public class StudentController {
	@Autowired
	private StudentService studentService;
	
	@PostMapping("/createStudent")
	public ResponseEntity<ResponseStructure<Student>> createStudent(@RequestBody Student student){
		ResponseStructure<Student> response = studentService.createStudent(student);
		return new ResponseEntity<ResponseStructure<Student>>(response,HttpStatus.CREATED);
		
	}
	
	@GetMapping("/get/{id}")
	public ResponseEntity<ResponseStructure<Student>> getStudentById(@PathVariable int id) {
		ResponseStructure<Student> response = studentService.getStudentById(id);
		return new ResponseEntity<ResponseStructure<Student>>(response,HttpStatus.FOUND);
	}
	
	@GetMapping("/getAll")
	public ResponseEntity<ResponseStructure<List<Student>>> getAllStudents(){
		return ResponseEntity.ok(studentService.getAllStudenst());
	}
	
	
	@PutMapping("update/id/{id}")
	public ResponseEntity<ResponseStructure<Student>> updateStudent(@RequestBody Student updatedStudent,@PathVariable int id){
		ResponseStructure<Student> response = studentService.updateStudent(updatedStudent,id);
		return new ResponseEntity<ResponseStructure<Student>>(response,HttpStatus.OK);
	}
	
	@DeleteMapping("/delete/id/{id}")
	public ResponseEntity<Object> deleteStudent(@PathVariable int id){
		studentService.deleteStudent(id);
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}
	
	@GetMapping("/getAllByCity")
	public ResponseEntity<ResponseStructure<List<Student>>> getAllStudentsByCity(@RequestParam String city){
		return ResponseEntity.ok(studentService.getAllStudenst());
	}
	
	@PutMapping("/assignSubjects/studentId/{studentId}")
	public ResponseEntity<ResponseStructure<Student>> assignSubjects(@RequestParam List<Integer> subjectId,@PathVariable int studentId){
		return ResponseEntity.ok(studentService.assignSubjects(subjectId, studentId));
	}
}
