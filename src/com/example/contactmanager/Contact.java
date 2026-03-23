package com.example.contactmanager;


public class Contact {
  private String phoneNumber;
  private String name;
  
  public Contact(Contact baseContact) {
    this.name = new String(baseContact.name);
    this.phoneNumber = new String(baseContact.phoneNumber);
  }

  public Contact(String name, String phoneNumber) {
    String trimmedName = name.trim();
    String trimmedPhoneNumber = phoneNumber.trim();
    if (trimmedName.isEmpty()) {
      throw new IllegalArgumentException("Name must not be empty");
    }
    
    PhoneValidationStatus phoneValidationStatus = PhoneValidationStatus.validatePhone(trimmedPhoneNumber);

    if (phoneValidationStatus != PhoneValidationStatus.OK) {
      throw new IllegalArgumentException(phoneValidationStatus.getMessage());
    }

    this.name = trimmedName;
    this.phoneNumber = phoneNumber;

  }

  public String getName() { return name; }
  public void setName(String name) {
    String trimmedName = name.trim();
    if (trimmedName.isEmpty()) {
      throw new IllegalArgumentException("Name must not be empty");
    }

    this.name = trimmedName;
  }

  public String getPhoneNumber() { return phoneNumber; }
  public void setPhoneNumber(String phoneNumber) {
    String trimmedPhoneNumber = phoneNumber.trim();
    PhoneValidationStatus phoneValidationStatus = PhoneValidationStatus.validatePhone(trimmedPhoneNumber);

    if (phoneValidationStatus != PhoneValidationStatus.OK) {
      throw new IllegalArgumentException(phoneValidationStatus.getMessage());
    }

    this.phoneNumber = trimmedPhoneNumber;
  }
  
}
