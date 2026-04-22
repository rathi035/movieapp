package com.example.product.controller;
import java.util.List;
import com.example.product.entity.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.product.service.BookingService;

@RestController
@RequestMapping("/booking")
public class BookingController {

    @Autowired
    BookingService service;

    @PostMapping("/add/{mid}/{movid}/{seats}")
    public String bookTicket(@PathVariable int mid,
                             @PathVariable int movid,
                             @PathVariable int seats) {

        if (seats <= 0) {
            return "Invalid seat count";
        }

        return service.book(mid, movid, seats);
    }

    @PutMapping("/cancel/{id}")
    public String cancelBooking(@PathVariable int id) {
        return service.cancel(id);
    }

    @GetMapping("/{id}")
    public Object getBooking(@PathVariable int id) {

        Booking b = service.getById(id);

        if (b != null) {
            return b;
        }

        return "Booking not found";
    }

    @GetMapping("/all")
    public List<Booking> getAllBookings() {
        return service.getAll();
    }

    @GetMapping("/member/{mid}")
    public List<Booking> getBookingsByMember(@PathVariable int mid) {
        return service.getByMemberId(mid);
    }
}