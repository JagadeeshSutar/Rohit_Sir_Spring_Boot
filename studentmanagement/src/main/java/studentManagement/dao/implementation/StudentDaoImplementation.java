package studentManagement.dao.implementation;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import studentManagement.dao.StudentDao;
import studentManagement.entity.Student;
import studentManagement.entity.Subject;
import studentManagement.repository.StudentRepository;

@Repository
public class StudentDaoImplementation implements StudentDao{
	@Autowired
	private StudentRepository studentRepository;

	@Override
	public Student createStudent(Student student) {
		
		return studentRepository.save(student);
	}

	@Override
	public Optional<Student> getStudentById(int id) {
		Optional<Student> student = studentRepository.findById(id);
		return student;
//		return studentReposiroy.findById(id);
	}

	@Override
	public List<Student> getAllStudents() {
		return studentRepository.findAll();
	}

	@Override
	public Student updateStudents(Student student) {
		return studentRepository.save(student);
	}

	@Override
	public void deleteStudent(Student student) {
		studentRepository.delete(student);
	}

	@Override
	public Student updateStudent(Student student) {
		return studentRepository.save(student);
	}

	@Override
	public List<Student> getAllStudentsByCity(String city) {
//		return studentRepository.finAllByCity(city);
		return studentRepository.getAllStudentsByCity(city);
	}

	@Override
	public Student assignSubjects(List<Subject> subjects, Student student) {
		student.setSubjects(subjects);
		return studentRepository.save(student);
	}
	
}
