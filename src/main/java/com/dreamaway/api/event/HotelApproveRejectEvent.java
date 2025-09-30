package com.dreamaway.api.event;

import com.dreamaway.api.entity.Hotel;
import lombok.Getter;
import org.springframework.context.ApplicationEvent;

@Getter
public class HotelApproveRejectEvent extends ApplicationEvent {

    private final Hotel hotel;

    public HotelApproveRejectEvent(Object object,Hotel hotel) {
        super(object);
        this.hotel = hotel;
    }

}
