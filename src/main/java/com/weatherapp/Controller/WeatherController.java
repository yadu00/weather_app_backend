package com.weatherapp.Controller;

import com.weatherapp.Model.WeatherModel;
import com.weatherapp.Service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/weather")
@CrossOrigin
public class WeatherController {
    @Autowired
    private WeatherService weatherService;


    //fetch todays weather
    @GetMapping("/today/{city}")
    public WeatherModel getTodaysWeather(@PathVariable String city) {

        return weatherService.getTodaysWeather(city);
    }

    //fetch next 7 days weather
    @GetMapping("/customDate/{city}")
    public WeatherModel nextSevenDaysWeather(@PathVariable String city) {
        return weatherService.nextSevenDaysWeather(city);
    }

    //custom date weather
    @GetMapping("/customWeather/{city}/{startDate}/{endDate}")
    public WeatherModel customWeather(@PathVariable String city,@PathVariable LocalDate startDate,@PathVariable LocalDate endDate) {
        return weatherService.customWeather(city,startDate,endDate);
    }
}
