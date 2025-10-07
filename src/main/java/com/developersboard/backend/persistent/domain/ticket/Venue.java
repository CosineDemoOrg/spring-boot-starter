package com.developersboard.backend.persistent.domain.ticket;

import com.developersboard.backend.persistent.domain.base.BaseEntity;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.io.Serial;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Venue represents a physical location where events are held.
 */
@Entity
@Getter
@Setter
@Table(name = "venues")
@ToString(callSuper = true)
public class Venue extends BaseEntity<Long> implements Serializable {

  @Serial private static final long serialVersionUID = 1L;

  @Column(nullable = false, unique = true)
  @NotBlank
  @Size(min = 2, max = 100)
  private String name;

  @Column
  @Size(max = 255)
  private String addressLine1;

  @Column
  @Size(max = 255)
  private String addressLine2;

  @Column
  @Size(max = 100)
  private String city;

  @Column
  @Size(max = 100)
  private String state;

  @Column
  @Size(max = 20)
  private String zipCode;

  @Column
  private Integer capacity;

  @ToString.Exclude
  @OneToMany(mappedBy = "venue", cascade = CascadeType.ALL, orphanRemoval = true)
  private Set<Seat> seats = new HashSet<>();
}