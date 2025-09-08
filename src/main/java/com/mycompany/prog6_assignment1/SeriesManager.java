/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author RC_Student_lab
 */
package com.mycompany.prog6_assignment;

import java.util.ArrayList;
import java.util.List;

public class SeriesManager {
    private final List<SeriesModel> seriesList;

    public SeriesManager() {
        this.seriesList = new ArrayList<>();
    }

    public boolean captureSeries(SeriesModel model) {
        if (searchSeries(model.getSeriesId()) != null) return false;
        seriesList.add(model);
        return true;
    }

    public SeriesModel searchSeries(String id) {
        if (id == null) return null;
        for (SeriesModel s : seriesList) {
            if (s.getSeriesId().equalsIgnoreCase(id)) return s;
        }
        return null;
    }

    public boolean updateSeries(String id, String newName, Integer newAge, Integer newEpisodes) {
        SeriesModel found = searchSeries(id);
        if (found == null) return false;
        if (newName != null && !newName.isBlank()) found.setSeriesName(newName);
        if (newAge != null) found.setSeriesAge(newAge);
        if (newEpisodes != null) found.setNumberOfEpisodes(newEpisodes);
        return true;
    }

    public boolean deleteSeries(String id) {
        SeriesModel found = searchSeries(id);
        if (found == null) return false;
        return seriesList.remove(found);
    }

    public String seriesReport() {
        StringBuilder sb = new StringBuilder();
        sb.append("--- TV Series Report ---\n");
        if (seriesList.isEmpty()) sb.append("No series captured.\n");
        else {
            for (SeriesModel s : seriesList) sb.append(s.toString()).append("\n");
            sb.append(String.format("Total series: %d\n", seriesList.size()));
        }
        return sb.toString();
    }

    public static boolean isValidAge(String ageStr) {
        if (ageStr == null) return false;
        try {
            int age = Integer.parseInt(ageStr);
            return age >= 2 && age <= 18;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public List<SeriesModel> getAllSeries() {
        return new ArrayList<>(seriesList);
    }
}
