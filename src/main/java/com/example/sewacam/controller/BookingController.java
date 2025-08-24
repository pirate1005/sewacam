package com.example.sewacam.controller;

import com.example.sewacam.dto.BookingDto;
import com.example.sewacam.model.Booking;
import com.example.sewacam.model.Camera;
import com.example.sewacam.model.User;
import com.example.sewacam.repository.BookingRepository;
import com.example.sewacam.repository.CameraRepository;
import com.example.sewacam.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    @Autowired
    private BookingRepository bookingRepository;
    @Autowired
    private CameraRepository cameraRepository;
    @Autowired
    private UserRepository userRepository;

    @PostMapping
    public ResponseEntity<?> createBooking(@RequestBody BookingDto bookingDto) {
        // Cari objek Camera dan User berdasarkan ID dari DTO
        Optional<Camera> cameraOptional = cameraRepository.findById(bookingDto.getCameraId());
        Optional<User> renterOptional = userRepository.findById(bookingDto.getRenterId());

        // Periksa apakah Camera dan User ada
        if (cameraOptional.isEmpty()) {
            return new ResponseEntity<>("Camera not found with ID: " + bookingDto.getCameraId(), HttpStatus.NOT_FOUND);
        }
        if (renterOptional.isEmpty()) {
            return new ResponseEntity<>("User (renter) not found with ID: " + bookingDto.getRenterId(),
                    HttpStatus.NOT_FOUND);
        }

        // Buat objek Booking baru dan isi dengan data dari DTO dan entitas
        Booking newBooking = new Booking();
        newBooking.setCamera(cameraOptional.get());
        newBooking.setRenter(renterOptional.get());
        newBooking.setStartDate(bookingDto.getStartDate()); // PENTING: Mengisi startDate
        newBooking.setEndDate(bookingDto.getEndDate()); // PENTING: Mengisi endDate
        newBooking.setBookingDate(bookingDto.getBookingDate());
        newBooking.setDurationDays(bookingDto.getDurationDays());

        // Simpan booking
        return new ResponseEntity<>(bookingRepository.save(newBooking), HttpStatus.CREATED);
    }

    @GetMapping
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }
}