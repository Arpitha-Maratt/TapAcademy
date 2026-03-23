package main.java.com.arpitha.studentCrud.controller;

import com.arpitha.studentCrud.entity.Student;
import com.arpitha.studentCrud.repository.StudentRepository;
import com.arpitha.studentCrud.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody Student student){
        Student saved = studentService.saveStudent(student);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping
    public  ResponseEntity<List<Student>> getAllStudents(){
        List<Student> list = studentService.getAllStudent();
        return new ResponseEntity<>(list,HttpStatus.OK);
    }


    @GetMapping("/{id}")
    public ResponseEntity<?> getStudent(@PathVariable Long id){
        Student student = studentService.getStudentById(id);

        if(student == null){
            return new ResponseEntity<>("Student not found", HttpStatus.NOT_FOUND);
        }
        return  new ResponseEntity<>(student,HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public  ResponseEntity<?> updateStudent(@PathVariable Long id, @RequestBody Student student){
        Student updated = studentService.updateStudent(id, student);

        if(updated == null){
            return  new ResponseEntity<>("Student not found", HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(updated,HttpStatus.OK);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id){
        Student student = studentService.getStudentById(id);

        if(student == null){
            return  new ResponseEntity<>("Student not found ", HttpStatus.NOT_FOUND);
        }
        studentService.deleteStudent(id);
        return new ResponseEntity<>("Student deleted successfully",HttpStatus.OK);
    }

}
