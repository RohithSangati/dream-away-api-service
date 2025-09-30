package com.dreamaway.api.utils;

import com.dreamaway.api.entity.User;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;
import java.util.UUID;

public class AppUtil {

    public static String generateUniqueId() {
        return UUID.randomUUID().toString();
    }

    public static int generateOtp() {
        Random random = new Random();
        return 100000 + random.nextInt(900000);
    }

    public static long toEpoch(String dateStr) {
        return toEpoch(dateStr, "dd/MM/yyyy");
    }

    public static long toEpoch(String dateStr, String format) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat(format);
            Date date = sdf.parse(dateStr);
            return date.getTime();
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    public static String fromEpoch(long epoch) {
        return fromEpoch(epoch, "dd/MM/yyyy");
    }

    public static String fromEpoch(long epoch, String format) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat(format);
            return sdf.format(new Date(epoch));
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    public static String formattedValue(String value) {
        return (value == null || value.isEmpty()) ? null : value;
    }

    public static User getCurrentLoggedInUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) {
            return null;
        }
        Object principal = authentication.getPrincipal();
        if (principal instanceof CustomUserDetails) {
            return ((CustomUserDetails) principal).getUser();
        }
        return null;
    }

    public static String getCurrentLoggedInUserId() {
        User user = getCurrentLoggedInUser();
        return user == null ? "System" : user.getId().toString();
    }

    public static String getDownloadPathByKey(String key) {
        return ServletUriComponentsBuilder.fromCurrentContextPath()
                .path("/common-api/files/download/")
                .build().toUriString() + key;
    }

}
