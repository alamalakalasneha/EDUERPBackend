package com.eduerp.repository;
import com.eduerp.model.Assignment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface AssignmentRepository extends JpaRepository<Assignment, Long> {
    List<Assignment> findByFacultyId(Long facultyId);
    List<Assignment> findByCourse(String course);
}
