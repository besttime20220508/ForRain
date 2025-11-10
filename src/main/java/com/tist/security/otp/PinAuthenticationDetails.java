package com.tist.security.otp;

import lombok.Getter;

import javax.servlet.http.HttpServletRequest;
import java.io.Serializable;

@Getter
public class PinAuthenticationDetails extends OtpAuthenticationDetails implements Serializable {

    private static final long serialVersionUID = -8176073086796623848L;

    private final String pinCode;
    private final String sernum;
    private final String oidCode;

    public PinAuthenticationDetails(HttpServletRequest req) {
        super(req);
        pinCode = req.getParameter("pinCode");
        sernum = req.getParameter("sernum");
        oidCode = req.getParameter("oidCode");
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

}
