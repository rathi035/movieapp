package com.example.product.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.product.entity.*;

public interface MemberRepo extends JpaRepository<Member, Integer> {
	
	
}
