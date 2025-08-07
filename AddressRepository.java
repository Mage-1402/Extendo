package com.example.Student;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository<Address, Integer> {

	List<Address> findByStudentId(int studentId);
}
