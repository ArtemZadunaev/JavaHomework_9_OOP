package ru.netology;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class Radio {
    private int volume;
    private int currentRadioStation;
    private int numberOfRadioStations = 9;

    public void increaseVolume() {
        if (volume == 100) {
            return;
        }
        setVolume(getVolume() + 1);
    }

    public void decreaseVolume() {
        if (volume == 0) {
            return;
        }
        setVolume(getVolume() - 1);
    }


    public void setCurrentRadioStation(int currentRadioStation) {
        if (currentRadioStation > numberOfRadioStations) {
            currentRadioStation = 0;
        }
        if (currentRadioStation < 0) {
            currentRadioStation = numberOfRadioStations;
        }
        this.currentRadioStation = currentRadioStation;
    }

    public void nextRadioStation() {
        setCurrentRadioStation(getCurrentRadioStation() + 1);
    }

    public void previousRadioStation() {
        setCurrentRadioStation(getCurrentRadioStation() - 1);
    }
}



