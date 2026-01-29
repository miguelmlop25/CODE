package com.mmonroy.peliculas.controllers;

public class Show {
    private String title;
    private String episode;
    private double rating;
    private String imagen;

    public Show(String title, String episode, double rating, String imagen){
        this.title = title;
        this.episode = episode;
        this.rating = rating;
        this.imagen = imagen;

    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getEpisode() {
        return episode;
    }

    public void setEpisode(String episode) {
        this.episode = episode;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String imagen) {
        this.imagen = imagen;
    }

}
