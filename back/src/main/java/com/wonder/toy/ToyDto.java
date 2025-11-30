package com.wonder.toy;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

public record ToyDto(
        Long id,

        @Size(min = 1, max = 255, message = "name is required length 1-255")
        @NotEmpty(message = "name is required")
        String name,
        @Min(value = 0, message = "price is required min 0.01")
        @Max(value = 1000000, message = "price is required min 1000000")
        float price,
        @Min(value = 0, message = "age is required min 0")
        @Max(value = 21, message = "age is required min 21")
        int age,
        @Min(value = 1, message = "warranty is required min 1")
        @Max(value = 100, message = "warranty is required min 100")
        int warranty,
        @Size(min = 1, max = 5000, message = "description is required length 1-5000")
        @NotEmpty(message = "description is required")
        String description,

        String img,

        int doneCount,
        float donePrice
) {
}
