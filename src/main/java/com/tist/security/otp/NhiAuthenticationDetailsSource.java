package com.tist.security.otp;

import org.springframework.security.authentication.AuthenticationDetailsSource;
import org.springframework.stereotype.Component;

import javax.servlet.http.HttpServletRequest;

@Component("com.tist.security.otp.NhiAuthenticationDetailsSource")
public class NhiAuthenticationDetailsSource implements AuthenticationDetailsSource<HttpServletRequest, NhiAuthenticationDetails> {

    @Override
    public NhiAuthenticationDetails buildDetails(HttpServletRequest context) {
        return new NhiAuthenticationDetails(context);
    }
}
