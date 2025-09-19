package com.hoptalk.setting;

import lombok.Data;

/**
 * @author Saugat Thapaliya
 */
@Data
public abstract class AbstractDbSetting {
    private String databaseDriverName;
    private String url;
    private String username;
    private String password;
    private int maxPool = 50;
    private int maxWait = 40000;
    private int abandonTimeout = 120;
    private boolean logAbandon = true;
    private long leakDetectionThresholdMs = 600000;
    private boolean testOnBorrow = true;
}
