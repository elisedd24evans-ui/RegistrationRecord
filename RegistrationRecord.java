package org.example;

public class RegistrationRecord {
    private String firstName;
    private String lastName;
    private String car;
    private String licensePlate;

    public RegistrationRecord(String firstName, String lastName, String car, String licensePlate) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.car = car;
        this.licensePlate = licensePlate;
    }
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    public String getFirstName() {
        return firstName;
    }
    String getLastName(){
        return lastName;
    }
    String getCar() {
        return car;
    }
    String getLicensePlate() {
        return licensePlate;
    }

    public String printRegistrationRecord() {
        return String.format("First Name: %s \nLast Name: %s \nCar: %s \nLicense Plate: %s \n", firstName, lastName, car, licensePlate);
    }
}