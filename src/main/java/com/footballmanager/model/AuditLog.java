package com.footballmanager.model;

import java.time.LocalDateTime;

/**
 * Enterprise Audit Trail Logging Model.
 */
public class AuditLog {

    private int logId;
    private Integer userId;
    private String username;
    private String action;
    private String module;
    private String description;
    private String ipOrDevice;
    private LocalDateTime createdAt;

    public AuditLog() {
        this.ipOrDevice = "Desktop Client";
        this.createdAt = LocalDateTime.now();
    }

    public AuditLog(int logId, Integer userId, String username, String action, String module, String description, String ipOrDevice, LocalDateTime createdAt) {
        this.logId = logId;
        this.userId = userId;
        this.username = username;
        this.action = action;
        this.module = module;
        this.description = description;
        this.ipOrDevice = ipOrDevice;
        this.createdAt = createdAt;
    }

    public AuditLog(Integer userId, String action, String module, String description) {
        this();
        this.userId = userId;
        this.action = action;
        this.module = module;
        this.description = description;
    }

    public int getLogId() {
        return logId;
    }

    public void setLogId(int logId) {
        this.logId = logId;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public String getModule() {
        return module;
    }

    public void setModule(String module) {
        this.module = module;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getIpOrDevice() {
        return ipOrDevice;
    }

    public void setIpOrDevice(String ipOrDevice) {
        this.ipOrDevice = ipOrDevice;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "[" + action + "] " + module + ": " + description;
    }
}
