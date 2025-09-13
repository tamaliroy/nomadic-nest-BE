package com.nomadicnest.nomadic_nest.hotel.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class HotelListItem {
    private Long id;
    private String name;
    private String city;
    private String address;
    private Double rating;
    private BigDecimal pricePerNight;
    private String amenities;
    private String description;
    private String currency;
    private String primaryImageUrl;
    private OffsetDateTime createdAt;
}
