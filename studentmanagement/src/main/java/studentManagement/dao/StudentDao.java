package studentManagement.dao;

import java.util.List;
import java.util.Optional;

import studentManagement.entity.Student;
import studentManagement.entity.Subject;

public interface StudentDao {
	Student createStudent(Student student);
	
	Optional<Student> getStudentById(int id);
	
	List<Student> getAllStudents();
	
	Student updateStudents(Student student);
	
	void deleteStudent(Student student);

	Student updateStudent(Student student);
	
	List<Student> getAllStudentsByCity(String city);
	
	Student assignSubjects(List<Subject> subjectss,Student student);
}
