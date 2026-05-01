package com.eduerp.repository;
import com.eduerp.model.Marks;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface MarksRepository extends JpaRepository<Marks, Long> {
    List<Marks> findByStudentId(Long studentId);
}
