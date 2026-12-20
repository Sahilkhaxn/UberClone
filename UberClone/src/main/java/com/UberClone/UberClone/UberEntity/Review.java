package com.UberClone.UberClone.UberEntity;

import jakarta.persistence.Entity;
import lombok.*;
import org.springframework.stereotype.Service;


@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Review extends BaseModel {
    private String Content;
    private int Rating;
}
