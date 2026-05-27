package org.example.entities;
import java.sql.Time;
import java.util.*;

public class Train {

    private String trainId;

    private String trainNumber;

    private Date trainArrivalTime;

    private String trainDepartureTime;

    private List<List<Integer>> seats;

    private Map<String, String> stationTimes;

    private List<String> stations;

    public Train(String trainDepartureTime, String trainId, String trainNumber, Date trainArrivalTime, List<List<Integer>> seats, Map<String, String> stationTimes, List<String> stations) {
        this.trainDepartureTime = trainDepartureTime;
        this.trainId = trainId;
        this.trainNumber = trainNumber;
        this.trainArrivalTime = trainArrivalTime;
        this.seats = seats;
        this.stationTimes = stationTimes;
        this.stations = stations;
    }

    public Train() {}

    public String getTrainId() {
        return trainId;
    }

    public void setTrainId(String trainId) {
        this.trainId = trainId;
    }

    public String getTrainNumber() {
        return trainNumber;
    }

    public void setTrainNumber(String trainNumber) {
        this.trainNumber = trainNumber;
    }

    public Date getTrainArrivalTime() {
        return trainArrivalTime;
    }

    public void setTrainArrivalTime(Date trainArrivalTime) {
        this.trainArrivalTime = trainArrivalTime;
    }

    public String getTrainDepartureTime() {
        return trainDepartureTime;
    }

    public void setTrainDepartureTime(String trainDepartureTime) {
        this.trainDepartureTime = trainDepartureTime;
    }

    public List<List<Integer>> getSeats() {
        return seats;
    }

    public void setSeats(List<List<Integer>> seats) {
        this.seats = seats;
    }

    public Map<String, String> getStationTimes() {
        return stationTimes;
    }

    public void setStationTimes(Map<String, String> stationTimes) {
        this.stationTimes = stationTimes;
    }

    public List<String> getStations() {
        return stations;
    }

    public void setStations(List<String> stations) {
        this.stations = stations;
    }

    public String getTrainInfo(){
            return String.format("Train Id: %s Train No: %s", trainId, trainNumber);
    }

}
