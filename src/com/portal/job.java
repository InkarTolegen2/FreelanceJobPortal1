package com.portal;

public class job {
    private int id;
    private String title;
    private double budget;

    public job(int id, String title, double budget) {
        this.id = id;
        this.title = title;
        this.budget = budget;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    @Override
    public String toString() {
        return "job{id=" + id + ", title='" + title + "', budget=" + budget + "}";
    }
}
