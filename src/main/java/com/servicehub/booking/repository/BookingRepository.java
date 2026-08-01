package com.servicehub.booking.repository;

import com.servicehub.booking.entity.Booking;
import com.servicehub.booking.enums.BookingStatus;
import com.servicehub.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.servicehub.worker.entity.Worker;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;


@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByWorker_Id(Long workerId);

    List<Booking> findByWorker_IdAndStatus(Long workerId, BookingStatus status);

    List<Booking> findByWorker_IdAndServiceDate(Long workerId, LocalDate serviceDate);

    List<Booking> findByWorker_IdAndStatusAndServiceDate(
            Long workerId,
            BookingStatus status,
            LocalDate serviceDate);
    Optional<Booking> findByIdAndWorker_Id(Long bookingId, Long workerId);


    List<Booking> findByUserAndStatusOrderByCreatedAtDesc(
            User user,
            BookingStatus status
    );


}


