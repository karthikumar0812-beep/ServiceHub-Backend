package com.servicehub.rating.service;

import com.servicehub.booking.entity.Booking;
import com.servicehub.booking.enums.BookingStatus;
import com.servicehub.booking.repository.BookingRepository;
import com.servicehub.entity.User;
import com.servicehub.rating.dto.CreateRatingRequest;
import com.servicehub.rating.dto.RatingResponse;
import com.servicehub.rating.entity.Rating;
import com.servicehub.rating.repository.RatingRepository;
import com.servicehub.worker.entity.WorkerProfile;
import com.servicehub.worker.repository.WorkerProfileRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Service
@RequiredArgsConstructor
public class RatingService {


    private final RatingRepository ratingRepository;
    private final BookingRepository bookingRepository;
    private final WorkerProfileRepository workerProfileRepository;


    @Transactional
    public RatingResponse createRating(CreateRatingRequest request, User customer) {


        // 1. Find booking
        Booking booking = bookingRepository.findById(request.getBookingId())
                .orElseThrow(() ->
                        new RuntimeException("Booking not found")
                );


        // 2. Check booking belongs to customer
        if (!booking.getUser().getId().equals(customer.getId())) {
            throw new RuntimeException(
                    "You cannot rate this booking"
            );
        }


        // 3. Check service completed
        if (booking.getStatus() != BookingStatus.COMPLETED) {
            throw new RuntimeException(
                    "You can rate only completed services"
            );
        }


        // 4. Prevent duplicate rating
        if (ratingRepository.findByBooking(booking).isPresent()) {
            throw new RuntimeException(
                    "Already rated this service"
            );
        }


        // 5. Get worker profile

        WorkerProfile workerProfile =
                booking.getWorker()
                        .getProfile();


        Rating rating = Rating.builder()
                .booking(booking)
                .customer(customer)
                .workerProfile(workerProfile)
                .rating(request.getRating())
                .review(request.getReview())
                .build();


        Rating savedRating =
                ratingRepository.save(rating);


        // 6. Update worker rating summary

        int oldReviews = workerProfile.getTotalReviews();

        double oldAverage =
                workerProfile.getAverageRating();


        double newAverage =
                ((oldAverage * oldReviews) + request.getRating())
                        /
                        (oldReviews + 1);


        workerProfile.setAverageRating(newAverage);
        workerProfile.setTotalReviews(oldReviews + 1);


        workerProfileRepository.save(workerProfile);


        return RatingResponse.builder()
                .id(savedRating.getId())
                .customerName(customer.getName())
                .rating(savedRating.getRating())
                .review(savedRating.getReview())
                .createdAt(savedRating.getCreatedAt())
                .build();

    }

    public List<RatingResponse> getWorkerReviews(Long workerId) {

        WorkerProfile profile = workerProfileRepository
                .findByWorkerId(workerId)
                .orElseThrow(() ->
                        new RuntimeException("Worker profile not found"));

        List<Rating> reviews =
                ratingRepository.findByWorkerProfileOrderByCreatedAtDesc(profile);

        return reviews.stream()
                .map(review -> RatingResponse.builder()
                        .id(review.getId())
                        .customerName(review.getCustomer().getName())
                        .rating(review.getRating())
                        .review(review.getReview())
                        .createdAt(review.getCreatedAt())
                        .build())
                .toList();
    }
}