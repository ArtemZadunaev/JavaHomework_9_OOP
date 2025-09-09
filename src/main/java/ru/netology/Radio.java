package ru.netology;

public class Radio {
    private int volume;
    private int currentRadioStation;
    private int numberOfRadioStations;

    public Radio(int numberOfRadioStations) {
        this.numberOfRadioStations = numberOfRadioStations ;
    }

    public Radio() {
        this.numberOfRadioStations = 10;
    }

    public int getNumberOfRadioStations() {
        return numberOfRadioStations;
    }

    public int getCurrentVolume() {
        return volume;
    }

    public void setCurrentVolume(int volume) {
        if (volume > 100) {
            return;
        }
        if (volume < 0) {
            return;
        }
        this.volume = volume;
    }

    public void increaseVolume() {
        setCurrentVolume(getCurrentVolume() + 1);
    }

    public void decreaseVolume() {
        setCurrentVolume(getCurrentVolume() - 1);
    }

    public int getNumberOfCurrentRadioStation() {
        return currentRadioStation;
    }

    public void setCurrentRadioStation(int currentRadioStation) {
        if (currentRadioStation > numberOfRadioStations-1) {
            currentRadioStation = 0;
        }
        if (currentRadioStation < 0) {
            currentRadioStation = numberOfRadioStations-1 ;
        }
        this.currentRadioStation = currentRadioStation;
    }

    public void nextRadioStation() {
        setCurrentRadioStation(getNumberOfCurrentRadioStation() + 1);
    }

    public void previousRadioStation() {
        setCurrentRadioStation(getNumberOfCurrentRadioStation() - 1);
    }
}


