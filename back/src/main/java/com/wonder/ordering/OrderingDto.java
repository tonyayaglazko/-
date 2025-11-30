package com.wonder.ordering;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

public record OrderingDto(
        Long id,

        @Size(min = 1, max = 255, message = "address is required length 1-255")
        @NotEmpty(message = "address is required")
        String address,
        @Size(min = 1, max = 255, message = "date is required length 1-255")
        @NotEmpty(message = "date is required")
        String date,
        @Size(min = 1, max = 255, message = "contact is required length 1-255")
        @NotEmpty(message = "contact is required")
        String contact,

        float price,
        boolean discount,
        String status,
        String statusName,

        Long toyId,
        String toyName,
        String toyImg,

        Long ownerId,
        String ownerUsername
) {
}
