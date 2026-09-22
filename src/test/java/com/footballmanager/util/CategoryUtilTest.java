package com.footballmanager.util;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CategoryUtilTest {
    @Test
    void matchesEquivalentCategorySpellings() {
        assertTrue(CategoryUtil.matches("U-19 Men", "U_19 Male"));
        assertTrue(CategoryUtil.matches("Senior Women", "SENIOR WOMENS"));
        assertTrue(CategoryUtil.matches("Senior Men", "SENIOR"));
    }

    @Test
    void rejectsDifferentAgeOrGenderCategories() {
        assertFalse(CategoryUtil.matches("Senior Men", "U-14 Men"));
        assertFalse(CategoryUtil.matches("U-19 Women", "U-19 Men"));
    }
}
