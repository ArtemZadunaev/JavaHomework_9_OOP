package ru.netology;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RadioTest {
    Radio radio = new Radio(5, 10, 20);

    @Test
    void shouldIncreaseVolume() {
        radio.setVolume(50);
        int expected = 51;
        radio.increaseVolume();

        Assertions.assertEquals(expected, radio.getVolume());
    }

    @Test
    void decreaseVolume() {
        radio.setVolume(50);
        int expected = 49;

        radio.decreaseVolume();

        Assertions.assertEquals(expected, radio.getVolume());
    }

    @Test
    void shouldNotIncreaseVolume() {
        radio.setVolume(100);
        int expected = 100;

        radio.increaseVolume();

        Assertions.assertEquals(expected, radio.getVolume());
    }

    @Test
    void shouldNotDecreaseVolume() {
        radio.setVolume(0);
        int expected = 0;

        radio.decreaseVolume();

        Assertions.assertEquals(expected, radio.getVolume());
    }

    @Test
    void shouldSetNumberRadioStation() {
        radio.setCurrentRadioStation(5);
        int expected = 5;

        Assertions.assertEquals(expected, radio.getCurrentRadioStation());

    }

    @Test
    void shouldNextRadioStation() {
        radio.setCurrentRadioStation(5);
        radio.nextRadioStation();
        int expected = 6;

        Assertions.assertEquals(expected, radio.getCurrentRadioStation());
    }

    @Test
    void shouldPreviousRadioStation() {
        radio.setCurrentRadioStation(5);
        radio.previousRadioStation();
        int expected = 4;

        Assertions.assertEquals(expected, radio.getCurrentRadioStation());

    }

    @Test
    void shouldNotSetNumberRadioStationUnder() {
        radio.setCurrentRadioStation(0);
        radio.previousRadioStation();
        int expected = radio.getNumberOfRadioStations();

        Assertions.assertEquals(expected, radio.getCurrentRadioStation());
    }

    @Test
    void shouldNotSetNumberRadioStationAbove() {
        radio.setCurrentRadioStation(radio.getNumberOfRadioStations());
        radio.nextRadioStation();
        int expected = 0;

        Assertions.assertEquals(expected, radio.getCurrentRadioStation());
    }

    @Test
    void shouldAddWithDefaultConstructor() {
        Radio radioDefault = new Radio();
        int expected = 9;
        Assertions.assertEquals(expected, radioDefault.getNumberOfRadioStations());
    }
}
