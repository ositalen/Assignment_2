package cmsc203;

/*
 * Class: CMSC203 32324
 * Instructor:Grigoriy Grinberg
 * Description: This class stores patient information.
 * Due:2/23/26
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming assignment independently.
 * Print your Name here: Olha Sitalenko
 */

public class Patient {

    private String firstName;
    private String middleName;
    private String lastName;

    private String streetAddress;
    private String city;
    private String state;
    private String zip;

    private String phoneNumber;

    private String emergencyName;
    private String emergencyPhone;

    public Patient() {
    }

    // full name of the patient
    public Patient(String first, String middle, String last) 
    {
        firstName = first;
        middleName = middle;
        lastName = last;
    }

    // all the personal info
    public Patient(String first, String middle, String last,
                   String street, String city, String state, String zip,
                   String phone, String eName, String ePhone) 
    {

        firstName = first;
        middleName = middle;
        lastName = last;

        streetAddress = street;
        this.city = city;
        this.state = state;
        this.zip = zip;

        phoneNumber = phone;

        emergencyName = eName;
        emergencyPhone = ePhone;
    }

    // Getters and setters

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getMiddleName() { return middleName; }
    public void setMiddleName(String middleName) { this.middleName = middleName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getStreetAddress() { return streetAddress; }
    public void setStreetAddress(String streetAddress) { this.streetAddress = streetAddress; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    public String getZip() { return zip; }
    public void setZip(String zip) { this.zip = zip; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getEmergencyName() { return emergencyName; }
    public void setEmergencyName(String emergencyName) { this.emergencyName = emergencyName; }

    public String getEmergencyPhone() { return emergencyPhone; }
    public void setEmergencyPhone(String emergencyPhone) { this.emergencyPhone = emergencyPhone; }

    public String buildFullName() {
        return firstName + " " + middleName + " " + lastName;
    }

    public String buildAddress() {
        return streetAddress + " " + city + " " + state + " " + zip;
    }

    public String buildEmergencyContact() {
        return emergencyName + " " + emergencyPhone;
    }

    @Override
    public String toString() {
        return "Patient Information\n" +
               "Name: " + buildFullName() + "\n" +
               "Address: " + buildAddress() + "\n" +
               "Phone: " + phoneNumber + "\n" +
               "Emergency Contact: " + buildEmergencyContact() + "\n";
    }
}