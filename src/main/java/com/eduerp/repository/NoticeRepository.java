package com.eduerp.repository;
import com.eduerp.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface NoticeRepository extends JpaRepository<Notice, Long> {
    List<Notice> findByTargetRoleInOrderByCreatedAtDesc(List<String> roles);
}
