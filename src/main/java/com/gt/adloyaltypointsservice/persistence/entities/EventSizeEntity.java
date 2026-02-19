package com.gt.adloyaltypointsservice.persistence.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "event_size", schema = "loyalty")
public class EventSizeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "event_size_id")
    private Long eventSizeId;

    @Column(name = "event_size_name", nullable = false, length = 50, unique = true)
    private String eventSizeName;



    public Long getEventSizeId() { return eventSizeId; }
    public void setEventSizeId(Long eventSizeId) { this.eventSizeId = eventSizeId; }
    public String getEventSizeName() { return eventSizeName; }
    public void setEventSizeName(String eventSizeName) { this.eventSizeName = eventSizeName; }
}
