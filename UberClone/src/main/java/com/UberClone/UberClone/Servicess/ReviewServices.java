package com.UberClone.UberClone.Servicess;


import com.UberClone.UberClone.UberEntity.Booking;
import com.UberClone.UberClone.UberEntity.Review;
import org.springframework.stereotype.Service;

import java.awt.print.Book;
import java.sql.Date;
import java.time.LocalDate;

@Service
public class ReviewServices {

    Review review=Review.builder()
            .Content("Amazon Content")
            .Rating(4)
            .build();

    Booking b = Booking.builder()
            .review(review)
            .endTime(LocalDate.now())
            .build();

}
