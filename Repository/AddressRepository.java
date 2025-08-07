package com.example.Student.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Student.Entity.Address;

public interface AddressRepository extends JpaRepository<Address, Integer> {

	List<Address> findByStudentId(int studentId);
}
