package com.tist.security.otp;

import lombok.Getter;

import javax.servlet.http.HttpServletRequest;
import java.io.Serializable;

@Getter
public class NhiAuthenticationDetails extends OtpAuthenticationDetails implements Serializable {
    private static final long serialVersionUID = 3838946195210466120L;
    private final String nhiCode;
    private final String nhiId;
    private final String idNum;

    public NhiAuthenticationDetails(HttpServletRequest req) {
        super(req);
        nhiCode = req.getParameter("nhiCode");
        nhiId = req.getParameter("nhiId");
        idNum = req.getParameter("idNum");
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
