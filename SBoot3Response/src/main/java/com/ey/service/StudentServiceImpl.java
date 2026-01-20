package com.ey.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ey.dto.request.StudentResetRequest;
import com.ey.dto.request.StudentSignupRequest;
import com.ey.dto.request.StudentUpdateRequest;
import com.ey.dto.response.StudentResponse;
import com.ey.mapper.StudentMapper;
import com.ey.model.Student;
import com.ey.repository.StudentRepository;


@Service
public class StudentServiceImpl implements StudentService {
	
	Logger logger =LoggerFactory.getLogger(StudentServiceImpl.class);

	
	@Autowired
	private StudentRepository studRepo;
	@Override
	public ResponseEntity<?> addStudent(StudentSignupRequest request) {
		
		if(studRepo.findByEmail(request.getEmail()).isPresent()) 
			return  new ResponseEntity<>("this email is already registered",HttpStatus.CONFLICT);
		//copy contents from request object to entity object
		Student student = StudentMapper.SignuprequestToStudent(request);
		
		//save it in table ad get saved object
		Student savedStudent = studRepo.save(student);
		
		//copy contents from saved objects to resposnse object and return
		StudentResponse response=StudentMapper.StudentToResponse(savedStudent);
		return  new ResponseEntity<>(response,HttpStatus.CREATED);
	}
	@Override
	public ResponseEntity<?> getAllStudents() {
		//fetch thee entities from table
		List<Student> students =studRepo.findAll();
		if(students.isEmpty())
			return  ResponseEntity
					.ok("no students regisered");
		
		// copy list of entities to list of student response objects
		List<StudentResponse> studentList=new ArrayList<>();
		for(Student stud:students)
			studentList.add(StudentMapper.StudentToResponse(stud));
		
		//return list of responses
		return ResponseEntity
				.ok(studentList);
	}
	@Override
	public ResponseEntity<?> getStudentById(int id) {
		
	   Optional< Student> student = studRepo.findById((long) id);
	    if (student.isEmpty()) {
	    	logger.warn("no student id with id:"+id);
	        return new ResponseEntity<>(
	                "Student not found with id: " + id,
	                HttpStatus.NOT_FOUND);
	    }
	    StudentResponse response =
	            StudentMapper.StudentToResponse(student.get());
	    logger.info("student id found");
	    return new ResponseEntity<>(
	            response,
	            HttpStatus.OK);
	}
 
	@Override
	public ResponseEntity<?> deleteStudent(int id) {
	   Optional< Student> student = studRepo.findById((long) id);
	    if (student.isEmpty()) {
	    	logger.warn("student id not found"+id);
	        return new ResponseEntity<>(
	                "Student not found with id: " + id,
	                HttpStatus.NOT_FOUND);
	    }
	    studRepo.deleteById((long) id);
	    logger.info("deleted student id with"+id);
	    return new ResponseEntity<>(
	            "Student deleted successfully",
	            HttpStatus.OK);
	}
	@Override
	public ResponseEntity<?> updateStudent(StudentUpdateRequest request) {
	if(studRepo.findById(request.getStudID()).isEmpty())
			return new ResponseEntity<>("this student Id does not exist",HttpStatus.NOT_FOUND);
		
		
		Student student = studRepo.findById(request.getStudID()).get();
		
//		Student student =studRepo.findById(request.getStudID().orElseThrow(()->
//		new StudentNotFoundException("this student id not exist")));
//		
		
		student.setFirstName(request.getFirstName());
		student.setEmail(request.getEmail());
		student.setPhone(request.getPhone());
		
		Student savedStudent = studRepo.save(student);
		
		logger.info("updated details");
		StudentResponse response = StudentMapper.StudentToResponse(savedStudent);
		return new ResponseEntity<>(response,HttpStatus.OK);
	}
	@Override
	public ResponseEntity<?> resetPassword(StudentResetRequest request) {
		
		Optional<Student> opt=studRepo.findByUsernameAndPassword(request.getUsername(),request.getPassword());
		// TODO Auto-generated method stub
		if(opt.isEmpty()) {
			logger.warn("given username and password doesnt exist");
			return new ResponseEntity<>("invalid uname or password",HttpStatus.NOT_FOUND);

			
		}
		Student student=opt.get();
		student.setPassword(request.getNewPassword());
		Student savedStudent = studRepo.save(student);
		logger.info("password resetted");
		

		return new ResponseEntity<>("password reset succesfull",HttpStatus.OK);

		
		
	}
	@Override
	public ResponseEntity<?> updateStud(StudentUpdateRequest student) {
		// TODO Auto-generated method stub
		return null;
	}
	
	


}
