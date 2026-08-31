package com.footballmanager.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RoleUtilTest {

    @Test
    void normalizeRole_should_canonicalize_variant_role_names() {
        assertEquals("Sports Association Admin", RoleUtil.normalizeRole(" sports association admin "));
        assertEquals("Sports Association Admin", RoleUtil.normalizeRole("SPORTS ASSOCIATION ADMIN"));
        assertEquals("Club Admin", RoleUtil.normalizeRole("club admin"));
        assertEquals("Coach", RoleUtil.normalizeRole(" coach "));
        assertEquals("Player", RoleUtil.normalizeRole("PLAYER"));
    }
}
