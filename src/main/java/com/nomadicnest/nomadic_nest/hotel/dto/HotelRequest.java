package com.nomadicnest.nomadic_nest.hotel.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record HotelRequest(
        @NotBlank String name,
        @NotBlank String city,
        String address,
        @DecimalMin("0.0") @DecimalMax("5.0") Double rating,
        @DecimalMin("0.0") BigDecimal pricePerNight,
        String amenities
) {}
