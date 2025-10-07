package com.developersboard.backend.persistent.repository;

import com.developersboard.backend.persistent.domain.ticket.Event;
import com.developersboard.backend.persistent.domain.ticket.Venue;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.rest.core.annotation.RestResource;
import org.springframework.stereotype.Repository;

@Repository
@RepositoryRestResource(exported = false)
public interface EventRepository extends JpaRepository<Event, Long> {

  @NonNull
  @Override
  @RestResource(exported = false)
  Optional<Event> findById(@NonNull Long id);

  Event findByPublicId(String publicId);

  List<Event> findByVenueOrderByStartDateTimeAsc(Venue venue);

  List<Event> findByStartDateTimeBetweenOrderByStartDateTimeAsc(LocalDateTime start, LocalDateTime end);
}