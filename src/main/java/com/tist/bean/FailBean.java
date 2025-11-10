package com.tist.bean;

import lombok.Data;

@Data
public class FailBean {

    public FailBean() {
        failCount = 0;
    }

    private int failCount;

    private String failString;
}
