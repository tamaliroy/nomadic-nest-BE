package com.nomadicnest.nomadic_nest.hotel;

import com.nomadicnest.nomadic_nest.hotel.dto.HotelRequest;
import com.nomadicnest.nomadic_nest.hotel.dto.HotelListItem;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hotels")
public class HotelController {

    private final HotelRepository repo;

    public HotelController(HotelRepository repo) { this.repo = repo; }

    @GetMapping
    public List<HotelListItem> list(@RequestParam(required = false) String city) {
        return (city == null || city.isBlank())
                ? repo.findAllForList()
                : repo.findAllForListByCity(city);
    }

    @GetMapping("/{id}")
    public HotelListItem get(@PathVariable Long id) {
        var h = repo.findHotelDetailsById(id);
        return new HotelListItem(
                h.getId(), h.getName(), h.getCity(), h.getAddress(),
                h.getRating(), h.getPricePerNight(), h.getAmenities(),
                h.getDescription(), h.getCurrency(),
                h.getPrimaryImageUrl(),
                h.getCreatedAt()
        );
    }

    @PostMapping
    public HotelListItem create(@Valid @RequestBody HotelRequest req) {
        var saved = repo.save(Hotel.builder()
                .name(req.name())
                .city(req.city())
                .address(req.address())
                .rating(req.rating())
                .pricePerNight(req.pricePerNight())
                .amenities(req.amenities())
                .build());
        return new HotelListItem(
                saved.getId(), saved.getName(), saved.getCity(), saved.getAddress(),
                saved.getRating(), saved.getPricePerNight(), saved.getAmenities(), saved.getDescription(), saved.getCurrency(), null, saved.getCreatedAt()
        );
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }
}
