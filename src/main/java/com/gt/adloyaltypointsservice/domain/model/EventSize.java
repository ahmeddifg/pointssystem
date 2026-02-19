package com.gt.adloyaltypointsservice.domain.model;

public class EventSize {
    private long eventSizeId;
    private String eventSizeName;

    public EventSize(long eventSizeId, String eventSizeName) {
        this.eventSizeId = eventSizeId;
        this.eventSizeName=eventSizeName;
    }

    public long getEventSizeId() {
        return eventSizeId;
    }

    public void setEventSizeId(int eventSizeId) {
        this.eventSizeId = eventSizeId;
    }

    public String getEventSizeName() {
        return eventSizeName;
    }

    public void setEventSizeName(String eventSizeName) {
        this.eventSizeName = eventSizeName;
    }
}
