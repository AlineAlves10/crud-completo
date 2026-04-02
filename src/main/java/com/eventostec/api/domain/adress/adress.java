package com.eventostec.api.domain.adress;

import com.eventostec.api.domain.event.Event;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;
import java.util.UUID;

@Table(name = "adress")
@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class adress {

    @Id
    @GeneratedValue
    private UUID id;

    private String cidade;
    private String uf;

    @ManyToOne
    @JoinColumn(name = "event_id")
    private Event event;
}
