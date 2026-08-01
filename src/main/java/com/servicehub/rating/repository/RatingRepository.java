package com.servicehub.rating.repository;

import com.servicehub.rating.entity.Rating;
import com.servicehub.worker.entity.WorkerProfile;
import com.servicehub.entity.User;
import com.servicehub.booking.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RatingRepository extends JpaRepository<Rating, Long> {


    // Get all ratings of a worker
    List<Rating> findByWorkerProfile(WorkerProfile workerProfile);


    // Check whether a customer already rated this booking
    Optional<Rating> findByBooking(Booking booking);


    // Get ratings given by a customer
    List<Rating> findByCustomer(User customer);

    List<Rating> findByWorkerProfileOrderByCreatedAtDesc(
            WorkerProfile workerProfile);

}