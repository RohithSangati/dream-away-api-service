package com.dreamaway.api.repository;

import com.dreamaway.api.entity.Hotel;
import com.dreamaway.api.entity.User;
import com.dreamaway.api.enums.HotelStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface HotelRepository extends JpaRepository<Hotel, Long> {

    public List<Hotel> findByOwnerAndStatus(User owner, HotelStatus status);

    Optional<Hotel> findByIdAndStatus(Long hotelId, HotelStatus status);

    Long countByOwnerAndStatus(User owner, HotelStatus status);

    Long countByStatus(HotelStatus status);

    Page<Hotel> findAllByStatus(HotelStatus status, Pageable pageable);

}
