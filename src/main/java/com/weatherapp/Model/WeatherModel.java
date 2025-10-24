package com.weatherapp.Model;

import java.util.List;

public class WeatherModel {
    private String resolvedAddress;
    private String address;
    private String timezone;
    private String description;
    private List<DayWeather> days;

    public String getResolvedAddress() {
        return resolvedAddress;
    }

    public void setResolvedAddress(String resolvedAddress) {
        this.resolvedAddress = resolvedAddress;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<DayWeather> getDays() {
        return days;
    }

    public void setDays(List<DayWeather> days) {
        this.days = days;
    }
}
