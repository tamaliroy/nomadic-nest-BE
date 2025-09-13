package com.nomadicnest.nomadic_nest.hotel;

import com.nomadicnest.nomadic_nest.hotel.dto.HotelListItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface HotelRepository extends JpaRepository<Hotel, Long> {
    List<Hotel> findByCityIgnoreCase(String city);

    @Query("""
      select new com.nomadicnest.nomadic_nest.hotel.dto.HotelListItem(
        h.id, h.name, h.city, h.address, h.rating, h.pricePerNight, h.amenities, h.description, h.currency,
        (select i.url from HotelImage i
           where i.hotel = h and i.isPrimary = true
           order by i.id asc
        ),
        h.createdAt
      )
      from Hotel h
    """)
    List<HotelListItem> findAllForList();

    @Query("""
      select new com.nomadicnest.nomadic_nest.hotel.dto.HotelListItem(
        h.id, h.name, h.city, h.address, h.rating, h.pricePerNight, h.amenities, h.description, h.currency,
        (select i.url from HotelImage i
           where i.hotel = h and i.isPrimary = true
           order by i.id asc
        ),
        h.createdAt
      )
      from Hotel h
      where lower(h.city) = lower(:city)
    """)
    List<HotelListItem> findAllForListByCity(String city);

    @Query("""
      select new com.nomadicnest.nomadic_nest.hotel.dto.HotelListItem(
        h.id, h.name, h.city, h.address,
        h.rating, h.pricePerNight,
        h.amenities, h.description, h.currency,
        (select i.url from HotelImage i
           where i.hotel = h and i.isPrimary = true
           order by i.id asc
        ),
        h.createdAt
      )
      from Hotel h
      where h.id = :id
    """)
    HotelListItem findHotelDetailsById(Long id);

}
