package ru.netology;

public class Radio {
    private int volume;
    private int numberRadioStation;

    public int getVolume() {
        return volume;
    }

    public void setVolume(int volume) {
        if (volume > 100) {
            return;
        }
        if (volume < 0) {
            return;
        }
        this.volume = volume;
    }

    public void increaseVolume() {
        setVolume(getVolume() + 1);
    }

    public void decreaseVolume() {
        setVolume(getVolume() - 1);
    }

    public int getNumberRadioStation() {
        return numberRadioStation;
    }

    public void setNumberRadioStation(int numberRadioStation) {
        if (numberRadioStation > 9) {
            numberRadioStation = 0;
        }
        if (numberRadioStation < 0) {
            numberRadioStation = 9;
        }
        this.numberRadioStation = numberRadioStation;
    }

    public void nextRadioStation() {
        setNumberRadioStation(getNumberRadioStation() + 1);
    }

    public void previousRadioStation() {
        setNumberRadioStation(getNumberRadioStation() - 1);
    }
}


