package com.in28minutes.springboot.learn_jpa_and_hibernate.course.springdatajpa;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.in28minutes.springboot.learn_jpa_and_hibernate.course.Course;

public interface CourseSpringDataJpaRepository extends JpaRepository<Course, Long> {
	
	List<Course>findByAuthor(String author);
	//È un query method personalizzato: Spring lo interpreta da solo.
	//Crea automaticamente una query simile a:
	//SELECT * FROM course WHERE author = :author
	//E ti restituisce una lista di Course scritti da quell'autore.
	
	List<Course> findByName(String name);

}
