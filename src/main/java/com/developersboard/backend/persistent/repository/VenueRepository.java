package com.developersboard.backend.persistent.repository;

import com.developersboard.backend.persistent.domain.ticket.Venue;
import java.util.Optional;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.rest.core.annotation.RestResource;
import org.springframework.stereotype.Repository;

@Repository
@RepositoryRestResource(exported = false)
public interface VenueRepository extends JpaRepository<Venue, Long> {

  @NonNull
  @Override
  @RestResource(exported = false)
  Optional<Venue> findById(@NonNull Long id);

  Venue findByPublicId(String publicId);

  Venue findByName(String name);

  boolean existsByName(String name);
}