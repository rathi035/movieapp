package com.example.product.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.product.entity.Booking;

public interface BookingRepo extends JpaRepository<Booking, Integer> {


}