package com.UberClone.UberClone.UberEntity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Passengers extends BaseModel {
    private String  PassengerName;
    @OneToMany(cascade = CascadeType.ALL,mappedBy = "passengers")
    private List<Booking> bookings=new ArrayList<>();
}
