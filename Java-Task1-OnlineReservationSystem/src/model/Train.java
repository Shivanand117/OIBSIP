package model;


import java.time.LocalTime;
public class Train {
 private int trainNumber;
 private String trainName;
 private String source;
 private String destination;
 private LocalTime departureTime;
 private LocalTime arrivalTime;	
 public Train() {
 }
 
 public Train(int trainNumber,
         String trainName,
         String source,
         String destination,
         LocalTime departureTime,
         LocalTime arrivalTime) {

this.trainNumber = trainNumber;
this.trainName = trainName;
this.source = source;
this.destination = destination;
this.departureTime = departureTime;
this.arrivalTime = arrivalTime;
}

 public int getTrainNumber() {
	return trainNumber;
 }

 public void setTrainNumber(int trainNumber) {
	this.trainNumber = trainNumber;
 }

 public String getTrainName() {
	return trainName;
 }

 public void setTrainName(String trainName) {
	this.trainName = trainName;
 }

 public String getSource() {
	return source;
 }

 public void setSource(String source) {
	this.source = source;
 }

 public String getDestination() {
	return destination;
 }

 public void setDestination(String destination) {
	this.destination = destination;
 }

 public LocalTime getDepartureTime() {
	return departureTime;
 }

 public void setDepartureTime(LocalTime departureTime) {
	this.departureTime = departureTime;
 }

 public LocalTime getArrivalTime() {
	return arrivalTime;
 }

 public void setArrivalTime(LocalTime arrivalTime) {
	this.arrivalTime = arrivalTime;
 }


}
