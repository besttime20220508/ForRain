package com.tist.security;

import com.tist.domain.User;
import com.tist.security.domain.UserDetails;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

public final class SecurityContext {

    public static User getUser() {
        User user = null;
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null) {
            Object principal = auth.getPrincipal();
            if (principal instanceof UserDetails) {
                user = ((UserDetails) principal).getUser();
            }
        }
        return user;
    }

    public static String getUserId() {
        String userId = null;
        User user = getUser();
        if (user != null) {
            userId = user.getUserId();
        }
        return userId;
    }

    public static String getUsername() {
        String username = null;
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null) {
            Object principal = auth.getPrincipal();
            if (principal instanceof UserDetails) {
                username = ((UserDetails) principal).getUser().getName();
            } else {
                username = principal.toString();
            }
        }
        return username;
    }
}
