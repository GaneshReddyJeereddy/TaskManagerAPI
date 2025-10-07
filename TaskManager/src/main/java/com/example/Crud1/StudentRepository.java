package com.example.Crud1;

//import java.util.List;

//import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {

	/*List<Student> findAll();

	Object findById(Long id);

	Student save(Student student);

	void deleteById(Long id); */
}


