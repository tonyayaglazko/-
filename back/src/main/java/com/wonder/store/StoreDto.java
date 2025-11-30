package com.wonder.store;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

public record StoreDto(
        Long id,

        @Size(min = 1, max = 255, message = "name is required length 1-255")
        @NotEmpty(message = "name is required")
        String name,
        @Size(min = 1, max = 255, message = "address is required length 1-255")
        @NotEmpty(message = "address is required")
        String address,
        @Size(min = 1, max = 255, message = "tel is required length 1-255")
        @NotEmpty(message = "tel is required")
        String tel,
        @Size(min = 1, max = 255, message = "timeStart is required length 1-255")
        @NotEmpty(message = "timeStart is required")
        String timeStart,
        @Size(min = 1, max = 255, message = "timeStop is required length 1-255")
        @NotEmpty(message = "timeStop is required")
        String timeStop,

        String img
) {
}
