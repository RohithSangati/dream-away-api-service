package com.dreamaway.api.listener;

import com.dreamaway.api.entity.Hotel;
import com.dreamaway.api.entity.User;
import com.dreamaway.api.enums.EmailSubject;
import com.dreamaway.api.event.HotelApproveRejectEvent;
import com.dreamaway.api.service.implementations.NotificationDispatcher;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class HotelApproveRejectEventListener {

    private final NotificationDispatcher notificationDispatcher;

    public HotelApproveRejectEventListener(NotificationDispatcher notificationDispatcher) {
        this.notificationDispatcher = notificationDispatcher;
    }

    @EventListener
    public void handleApproveRejectEvent(HotelApproveRejectEvent event) {
        Hotel hotel = event.getHotel();
        User owner = hotel.getOwner();
        Map<String, Object> map = new HashMap<>();
        map.put("userName", owner.getFirstName());
        map.put("hotelName", hotel.getName());
        map.put("status", hotel.getStatus().toString());
        notificationDispatcher.dispatchAsPerUserPreference(owner.getUserName(), EmailSubject.ADMIN_ACTION_ON_HOTEL_REQUEST.getSubject(), "approve-reject-property", map,true);
    }

}
