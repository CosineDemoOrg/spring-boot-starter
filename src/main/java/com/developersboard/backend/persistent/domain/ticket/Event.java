package com.developersboard.backend.persistent.domain.ticket;

import com.developersboard.backend.persistent.domain.base.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Event represents a show or performance with scheduled dates at a venue.
 */
@Entity
@Getter
@Setter
@Table(name = "events")
@ToString(callSuper = true)
public class Event extends BaseEntity<Long> implements Serializable {

  @Serial private static final long serialVersionUID = 1L;

  @Column(nullable = false)
  @NotBlank
  @Size(min = 2, max = 150)
  private String title;

  @Column
  @Size(max = 500)
  private String description;

  @Future
  @Column(nullable = false)
  private LocalDateTime startDateTime;

  @Future
  @Column(nullable = false)
  private LocalDateTime endDateTime;

  @ToString.Exclude
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "venue_id", nullable = false)
  private Venue venue;
}