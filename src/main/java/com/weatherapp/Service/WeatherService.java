package com.weatherapp.Service;

import com.weatherapp.Model.WeatherModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;

@Service
public class WeatherService {
    @Value("${weather.api.key}")
    private String apiKey;

    @Value("${weather.api.base-url}")
    private String baseUrl;

    private final RestTemplate restTemplate = new RestTemplate();

//    public WeatherModel getWeather(String city) {
//        String url = String.format("%s/%s?unitGroup=metric&key=%s&contentType=json", baseUrl, city, apiKey);
//        return restTemplate.getForObject(url, WeatherModel.class);
//    }
//
//    public WeatherModel getTodaysWeather(String city) {
//        LocalDate today= LocalDate.now();
//        String url = String.format("%s/%s/%s?unitGroup=metric&key=%s&contentType=json",
//                baseUrl, city, today, apiKey);
//        return restTemplate.getForObject(url, WeatherModel.class);
//    }
//
//    public WeatherModel nextSevenDaysWeather(String city) {
//        LocalDate today= LocalDate.now();
//        LocalDate nextSevenDays=today.plusDays(6);
//        String url = String.format("%s/%s/%s/%s?unitGroup=metric&key=%s&contentType=json",
//                baseUrl, city, today,nextSevenDays,apiKey);
//        return restTemplate.getForObject(url, WeatherModel.class);
//    }
//
//    public WeatherModel customWeather(String city,LocalDate startdate,LocalDate enddtae) {
//        String url = String.format("%s/%s/%s/%s?unitGroup=metric&key=%s&contentType=json",
//                baseUrl, city, startdate,enddtae,apiKey);
//        return restTemplate.getForObject(url, WeatherModel.class);
//    }


    @Cacheable(value = "weather_current", key = "#city")
    public WeatherModel getWeather(String city) {
        String url = String.format("%s/%s?unitGroup=metric&key=%s&contentType=json", baseUrl, city, apiKey);
        return restTemplate.getForObject(url, WeatherModel.class);
    }

    @Cacheable(value = "weather_today", key = "#city")
    public WeatherModel getTodaysWeather(String city) {
        LocalDate today = LocalDate.now();
        String url = String.format("%s/%s/%s?unitGroup=metric&key=%s&contentType=json",
                baseUrl, city, today, apiKey);
        return restTemplate.getForObject(url, WeatherModel.class);
    }

    @Cacheable(value = "weather_week", key = "#city")
    public WeatherModel nextSevenDaysWeather(String city) {
        LocalDate today = LocalDate.now();
        LocalDate nextSevenDays = today.plusDays(6);
        String url = String.format("%s/%s/%s/%s?unitGroup=metric&key=%s&contentType=json",
                baseUrl, city, today, nextSevenDays, apiKey);
        return restTemplate.getForObject(url, WeatherModel.class);
    }

    @Cacheable(value = "weather_custom", key = "#city + '-' + #startdate + '-' + #enddtae")
    public WeatherModel customWeather(String city, LocalDate startdate, LocalDate enddtae) {
        String url = String.format("%s/%s/%s/%s?unitGroup=metric&key=%s&contentType=json",
                baseUrl, city, startdate, enddtae, apiKey);
        return restTemplate.getForObject(url, WeatherModel.class);
    }
}
