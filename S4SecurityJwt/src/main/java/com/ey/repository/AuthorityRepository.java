package com.ey.repository;
 
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ey.model.Authority;
 @Repository
public interface AuthorityRepository extends JpaRepository<Authority , Long> {
 
}