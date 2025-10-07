package com.developersboard.backend.persistent.repository;

import com.developersboard.backend.persistent.domain.ticket.Seat;
import com.developersboard.backend.persistent.domain.ticket.Venue;
import java.util.List;
import java.util.Optional;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.rest.core.annotation.RestResource;
import org.springframework.stereotype.Repository;

@Repository
@RepositoryRestResource(exported = false)
public interface SeatRepository extends JpaRepository<Seat, Long> {

  @NonNull
  @Override
  @RestResource(exported = false)
  Optional<Seat> findById(@NonNull Long id);

  Seat findByPublicId(String publicId);

  List<Seat> findByVenueOrderByRowLabelAscSectionAscSeatNumberAsc(Venue venue);

  boolean existsByVenueAndSeatNumber(Venue venue, String seatNumber);
}