package ru.netology;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RadioTest {
Radio radio = new Radio(20);

    @Test
    void shouldIncreaseVolume() {
        radio.setCurrentVolume(50);
        int expected = 51;
        radio.increaseVolume();
        Assertions.assertEquals(expected, radio.getCurrentVolume());
    }

    @Test
    void decreaseVolume() {
        radio.setCurrentVolume(50);
        int expected = 49;

        radio.decreaseVolume();

        Assertions.assertEquals(expected, radio.getCurrentVolume());
    }

    @Test
    void shouldNotIncreaseVolume() {
        radio.setCurrentVolume(100);
        int expected = 100;

        radio.increaseVolume();

        Assertions.assertEquals(expected, radio.getCurrentVolume());
    }

    @Test
    void shouldNotDecreaseVolume() {
        radio.setCurrentVolume(0);
        int expected = 0;

        radio.decreaseVolume();

        Assertions.assertEquals(expected, radio.getCurrentVolume());
    }

    @Test
    void shouldSetNumberRadioStation() {
        radio.setCurrentRadioStation(5);
        int expected = 5;

        Assertions.assertEquals(expected, radio.getNumberOfCurrentRadioStation());

    }

    @Test
    void shouldNextRadioStation() {
        radio.setCurrentRadioStation(5);
        radio.nextRadioStation();
        int expected = 6;

        Assertions.assertEquals(expected, radio.getNumberOfCurrentRadioStation());
    }

    @Test
    void shouldPreviousRadioStation() {
        radio.setCurrentRadioStation(5);
        radio.previousRadioStation();
        int expected = 4;

        Assertions.assertEquals(expected, radio.getNumberOfCurrentRadioStation());

    }

    @Test
    void shouldNotSetNumberRadioStationUnder() {
        radio.setCurrentRadioStation(0);
        radio.previousRadioStation();
        int expected = radio.getNumberOfRadioStations()-1;

        Assertions.assertEquals(expected, radio.getNumberOfCurrentRadioStation());
    }

    @Test
    void shouldNotSetNumberRadioStationAbove() {
        radio.setCurrentRadioStation(radio.getNumberOfRadioStations()-1);
        radio.nextRadioStation();
        int expected = 0;

        Assertions.assertEquals(expected, radio.getNumberOfCurrentRadioStation());
    }
    @Test
    void shouldAddWithDefaultConstructor(){
        Radio radioDefault = new Radio();
        int expected =10;
        Assertions.assertEquals(expected,radioDefault.getNumberOfRadioStations());
    }
}
