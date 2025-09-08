/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

package com.mycompany.prog6_assignment;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class SeriesManagerTest {
    private SeriesManager manager;

    @BeforeEach
    void setup() {
        manager = new SeriesManager();
        manager.captureSeries(new SeriesModel("S001", "First Series", 12, 10));
    }

    @Test
    void testSearchSeries() {
        SeriesModel res = manager.searchSeries("S001");
        assertNotNull(res);
        assertEquals("First Series", res.getSeriesName());
    }

    @Test
    void testSearchSeries_SeriesNotFound() {
        assertNull(manager.searchSeries("INVALID"));
    }

    @Test
    void testUpdateSeries() {
        boolean updated = manager.updateSeries("S001", "Updated Name", 15, 20);
        assertTrue(updated);
        SeriesModel res = manager.searchSeries("S001");
        assertEquals("Updated Name", res.getSeriesName());
        assertEquals(15, res.getSeriesAge());
        assertEquals(20, res.getNumberOfEpisodes());
    }

    @Test
    void testDeleteSeries() {
        boolean deleted = manager.deleteSeries("S001");
        assertTrue(deleted);
        assertNull(manager.searchSeries("S001"));
    }

    @Test
    void testDeleteSeries_SeriesNotFound() {
        assertFalse(manager.deleteSeries("NOPE"));
    }

    @Test
    void testSeriesAgeRestriction_AgeValid() {
        assertTrue(SeriesManager.isValidAge("5"));
    }

    @Test
    void testSeriesAgeRestriction_AgeInvalid() {
        assertFalse(SeriesManager.isValidAge("20"));
        assertFalse(SeriesManager.isValidAge("abc"));
        assertFalse(SeriesManager.isValidAge("1"));
    }
}
