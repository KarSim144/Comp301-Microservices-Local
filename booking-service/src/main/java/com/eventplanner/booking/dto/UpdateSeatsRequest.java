package com.eventplanner.booking.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
//dto event servicea gidenler
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateSeatsRequest {
    private Integer seatsToBook;
}