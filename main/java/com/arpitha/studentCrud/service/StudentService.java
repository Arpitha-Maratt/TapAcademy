package main.java.com.arpitha.studentCrud.service;

import com.arpitha.studentCrud.entity.Student;
import com.arpitha.studentCrud.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public Student saveStudent(Student student){
        return studentRepository.save(student);
    }

    public List<Student> getAllStudent(){
        return studentRepository.findAll();
    }

    public Student getStudentById(Long id){
        return studentRepository.findById(id).orElse(null);
    }

    public Student updateStudent(Long id, Student student){
        com.arpitha.studentCrud.entity.Student existing = studentRepository.findById(id).orElse(null);
        if(existing != null){
            existing.setName(student.getName());
            existing.setAge(student.getAge());
            existing.setCourse(student.getCourse());
            return  studentRepository.save(existing);
        }
        return null;
    }

    public String deleteStudent(Long id){
        studentRepository.deleteById(id);
        return  "Student deleted successfully";
    }


}
