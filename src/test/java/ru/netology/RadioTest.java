package ru.netology;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RadioTest {


    @Test
    void shouldIncreaseVolume() {
        Radio radio = new Radio();
        radio.setVolume(50);
        int expected = 51;
        radio.increaseVolume();
        Assertions.assertEquals(expected, radio.getVolume());
    }

    @Test
    void decreaseVolume() {
        Radio radio = new Radio();
        radio.setVolume(50);
        int expected = 49;

        radio.decreaseVolume();

        Assertions.assertEquals(expected, radio.getVolume());
    }

    @Test
    void shouldNotIncreaseVolume() {
        Radio radio = new Radio();
        radio.setVolume(100);
        int expected = 100;

        radio.increaseVolume();

        Assertions.assertEquals(expected, radio.getVolume());
    }

    @Test
    void shouldNotDecreaseVolume() {
        Radio radio = new Radio();
        radio.setVolume(0);
        int expected = 0;

        radio.decreaseVolume();

        Assertions.assertEquals(expected, radio.getVolume());
    }

    @Test
    void shouldSetNumberRadioStation() {
        Radio radio = new Radio();
        radio.setNumberRadioStation(5);
        int expected = 5;

        Assertions.assertEquals(expected, radio.getNumberRadioStation());

    }

    @Test
    void shouldNextRadioStation() {
        Radio radio = new Radio();
        radio.setNumberRadioStation(5);
        radio.nextRadioStation();
        int expected = 6;

        Assertions.assertEquals(expected, radio.getNumberRadioStation());
    }

    @Test
    void shouldPreviousRadioStation() {
        Radio radio = new Radio();
        radio.setNumberRadioStation(5);
        radio.previousRadioStation();
        int expected = 4;

        Assertions.assertEquals(expected, radio.getNumberRadioStation());

    }

    @Test
    void shouldNotSetNumberRadioStationUnder() {
        Radio radio = new Radio();
        radio.setNumberRadioStation(0);
        radio.previousRadioStation();
        int expected = 9;

        Assertions.assertEquals(expected, radio.getNumberRadioStation());
    }

    @Test
    void shouldNotSetNumberRadioStationAbove() {
        Radio radio = new Radio();
        radio.setNumberRadioStation(9);
        radio.nextRadioStation();
        int expected = 0;

        Assertions.assertEquals(expected, radio.getNumberRadioStation());
    }
}
