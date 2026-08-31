package com.footballmanager.controller;

public final class RoleUtil {

    private RoleUtil() {
    }

    public static String normalizeRole(String role) {
        if (role == null) {
            return "";
        }

        String trimmed = role.trim();
        if (trimmed.isEmpty()) {
            return "";
        }

        String[] parts = trimmed.split("\\s+");
        StringBuilder normalized = new StringBuilder();
        for (int i = 0; i < parts.length; i++) {
            String part = parts[i];
            if (part.isEmpty()) {
                continue;
            }
            if (i > 0) {
                normalized.append(" ");
            }
            normalized.append(Character.toUpperCase(part.charAt(0)))
                    .append(part.substring(1).toLowerCase());
        }

        return normalized.toString();
    }
}
