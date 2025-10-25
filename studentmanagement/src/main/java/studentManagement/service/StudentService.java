package studentManagement.service;

import java.util.List;

import studentManagement.dto.ResponseStructure;
import studentManagement.entity.Student;
import studentManagement.entity.Subject;

public interface StudentService {

	ResponseStructure<Student> createStudent(Student student);
	
	ResponseStructure<Student> getStudentById(int id);
	
	ResponseStructure<List<Student>> getAllStudenst();
	
	ResponseStructure<Student> updateStudent(Student student,int id);
	
	void deleteStudent(int id);
	
	ResponseStructure<List<Student>> getAllStudentsByCity(String city);
	
	ResponseStructure<Student> assignSubjects(List<Integer> subjectId,int studentId);
}
