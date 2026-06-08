package com.admin.instructor.repository;
import com.admin.instructor.entity.Instructor; import org.springframework.data.jpa.repository.JpaRepository;
public interface InstructorRepository extends JpaRepository<Instructor,Long>{

}
