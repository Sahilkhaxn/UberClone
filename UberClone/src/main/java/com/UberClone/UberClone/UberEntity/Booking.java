package com.UberClone.UberClone.UberEntity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

import java.sql.Date;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Booking extends BaseModel {

    @OneToOne(cascade = CascadeType.ALL)
    private Review review;

    @Enumerated(EnumType.STRING)
    private BookigStatus bookigStatus;
    private Date StartTime;
    private LocalDate endTime;
    private LocalDate TotalDistance;

    @ManyToOne(cascade = CascadeType.ALL)
    private Driver driver;

    @ManyToOne(cascade = CascadeType.ALL)
    private Passengers passengers;
}
