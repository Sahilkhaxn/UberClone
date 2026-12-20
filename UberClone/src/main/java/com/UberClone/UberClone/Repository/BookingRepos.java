package com.UberClone.UberClone.Repository;

import com.UberClone.UberClone.UberEntity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookingRepos  extends JpaRepository<Booking,Long> {

}
