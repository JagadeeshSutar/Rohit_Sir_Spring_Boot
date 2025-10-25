package studentManagement.dao;

import java.util.List;

import studentManagement.entity.Subject;

public interface SubjectDao {
	Subject createSubject(Subject student);
	
	List<Subject> getSubjectByIds(List<Integer> list);
}
