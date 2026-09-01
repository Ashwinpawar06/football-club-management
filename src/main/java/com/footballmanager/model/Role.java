package com.footballmanager.model;

/**
 * Role-Based Access Control (RBAC) Roles
 */
public enum Role {
    SUPER_ADMIN(1, "Super Admin"),
    ASSOCIATION_ADMIN(2, "Sports Association Admin"),
    CLUB_ADMIN(3, "Club Admin"),
    COACH(4, "Coach"),
    PLAYER(5, "Player");

    private final int id;
    private final String displayName;

    Role(int id, String displayName) {
        this.id = id;
        this.displayName = displayName;
    }

    public int getId() {
        return id;
    }

    public String getDisplayName() {
        return displayName;
    }

    public static Role fromId(int id) {
        for (Role role : values()) {
            if (role.id == id) {
                return role;
            }
        }
        return PLAYER;
    }

    public static Role fromString(String name) {
        if (name == null) return PLAYER;
        String normalized = name.trim().toUpperCase().replace(" ", "_");
        try {
            return Role.valueOf(normalized);
        } catch (IllegalArgumentException e) {
            if (normalized.contains("SUPER")) return SUPER_ADMIN;
            if (normalized.contains("ASSOCIATION") || normalized.contains("SPORTS")) return ASSOCIATION_ADMIN;
            if (normalized.contains("CLUB")) return CLUB_ADMIN;
            if (normalized.contains("COACH")) return COACH;
            return PLAYER;
        }
    }

    public static Role fromDisplayName(String name) {
        return fromString(name);
    }
}
