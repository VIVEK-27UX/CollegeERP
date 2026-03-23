package collegeapplication.common;

import java.io.Serializable;

public class Person implements Serializable {
    private String firstName;
    private String lastName;
    private String emailId;
    private String contactNumber;
    private String dateOfBirth;
    private byte[] profilePic;

    // Getters and Setters
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getEmailId() { return emailId; }
    public void setEmailId(String emailId) { this.emailId = emailId; }

    public String getContactNumber() { return contactNumber; }
    public void setContactNumber(String contactNumber) { this.contactNumber = contactNumber; }

    public String getBirthDate() { return dateOfBirth; }
    public void setBirthDate(String dateOfBirth) { this.dateOfBirth = dateOfBirth; }

    public byte[] getProfilePic() { return profilePic; }
    public void setProfilePic(byte[] profilePic) { this.profilePic = profilePic; }
}