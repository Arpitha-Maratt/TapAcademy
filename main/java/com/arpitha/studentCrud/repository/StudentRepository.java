package main.java.com.arpitha.studentCrud.repository;

import com.arpitha.studentCrud.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student , Long> {

}
