package com.kaktus.ticketbookingsystem.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Ticket extends BaseEntity{
    private String sector;
    private Integer rowNumber;
    private Integer seatNumber;
    private LocalDateTime dateTime;
    @ManyToMany(mappedBy = "tickets")
    private List<Order> orders;
    @ManyToOne
    @JoinColumn(name = "event_id")
    private Event event;

}
