package com.developersboard.backend.persistent.domain.ticket;

import com.developersboard.backend.persistent.domain.base.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.io.Serial;
import java.io.Serializable;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Seat represents a single seat within a venue.
 */
@Entity
@Getter
@Setter
@Table(
    name = "seats",
    uniqueConstraints = {
      @UniqueConstraint(name = "uk_seat_venue_seat_number", columnNames = {"venue_id", "seatNumber"})
    })
@ToString(callSuper = true)
public class Seat extends BaseEntity<Long> implements Serializable {

  @Serial private static final long serialVersionUID = 1L;

  @Column(nullable = false)
  @NotBlank
  @Size(min = 1, max = 20)
  private String seatNumber; // e.g., "A12"

  @Column
  @Size(max = 50)
  private String section;

  @Column
  @Size(max = 50)
  private String rowLabel;

  @Column
  @Size(max = 50)
  private String seatType; // e.g., "Regular", "VIP", "Accessible"

  @Column
  @Size(max = 50)
  private String status; // e.g., "AVAILABLE", "RESERVED", "BLOCKED"

  @ToString.Exclude
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "venue_id", nullable = false)
  private Venue venue;
}