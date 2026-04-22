package com.example.product.service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.product.entity.*;
import com.example.product.repository.*;

@Service
public class BookingService {

    @Autowired BookingRepo bookingRepo;
    @Autowired MemberRepo memberRepo;
    @Autowired MovieRepo movieRepo;

    public String book(int mid, int movid, int seats) {

        Member m = memberRepo.findById(mid).orElse(null);
        Movie mov = movieRepo.findById(movid).orElse(null);

        if (m != null && mov != null) {

            Booking b = new Booking();
            b.setMember(m);
            b.setMovie(mov);
            b.setNoOfSeats(seats);

            double total = seats * mov.getTicketPrice();

            if (seats >= 5) {
                total -= 100;
            }

            b.setTotalAmount(total);
            b.setBookingStatus("BOOKED");
            b.setBookingDate("2026-04-22");

            bookingRepo.save(b);

            return "Booking Confirmed! Member: " + m.getName() +
                   ", Movie: " + mov.getMovieName() +
                   ", Total: " + total;
        }

        return "Member or Movie not found";
    }

    public String cancel(int id) {
        Booking b = bookingRepo.findById(id).orElse(null);

        if (b != null) {
            b.setBookingStatus("CANCELLED");
            bookingRepo.save(b);
            return "Booking cancelled";
        }

        return "Booking not found";
    }

    public List<Booking> getAll() {
        return bookingRepo.findAll();
    }

    public Booking getById(int id) {
        return bookingRepo.findById(id).orElse(null);
    }

    public List<Booking> getByMemberId(int mid) {
        return bookingRepo.findAll()
                .stream()
                .filter(b -> b.getMember().getMemberId() == mid)
                .toList();
    }
}