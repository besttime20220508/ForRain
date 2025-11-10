package com.tist.security.otp;

import org.springframework.security.authentication.AuthenticationDetailsSource;
import org.springframework.stereotype.Component;

import javax.servlet.http.HttpServletRequest;

@Component("com.tist.security.otp.PinAuthenticationDetailsSource")
public class PinAuthenticationDetailsSource
        implements AuthenticationDetailsSource<HttpServletRequest, PinAuthenticationDetails> {

    @Override
    public PinAuthenticationDetails buildDetails(HttpServletRequest context) {
        return new PinAuthenticationDetails(context);
    }

}
