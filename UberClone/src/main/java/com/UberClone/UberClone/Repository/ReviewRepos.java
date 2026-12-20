package com.UberClone.UberClone.Repository;

import com.UberClone.UberClone.UberEntity.Review;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReviewRepos extends JpaRepository<Review,Long> {
}
