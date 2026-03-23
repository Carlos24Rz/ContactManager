package com.example.contactmanager;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Contact {
  private String phoneNumber;
  private String name;
  private static final int NUMBER_MAX_DIGITS = 10;

  private enum PhoneValidationStatus {
    OK(""),
    EMPTY("Phone number must not be empty"),
    INVALID_LENGTH("Phone number must contain only " + String.valueOf(NUMBER_MAX_DIGITS) + " digits"),
    NOT_NUMERIC("Phone number must be numeric");

    private String message;

    private PhoneValidationStatus(String message) {
      this.message = message;
    }

    public String getMessage() {
      return message;
    }

  }

  public Contact(String name, String phoneNumber) {
    String trimmedName = name.trim();
    String trimmedPhoneNumber = phoneNumber.trim();
    if (trimmedName.isEmpty()) {
      throw new IllegalArgumentException("Name must not be empty");
    }
    
    PhoneValidationStatus phoneValidationStatus = validatePhone(trimmedPhoneNumber);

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
    PhoneValidationStatus phoneValidationStatus = validatePhone(trimmedPhoneNumber);

    if (phoneValidationStatus != PhoneValidationStatus.OK) {
      throw new IllegalArgumentException(phoneValidationStatus.getMessage());
    }

    this.phoneNumber = trimmedPhoneNumber;
  }
  
  private PhoneValidationStatus validatePhone(String phoneNumber) {
    Pattern onlyNumbersPattern = Pattern.compile("\\d+");
    Matcher onlyNumbersMatcher = onlyNumbersPattern.matcher(phoneNumber);
    if (phoneNumber.isEmpty()) {
      return PhoneValidationStatus.EMPTY;
    } else if (phoneNumber.length() != NUMBER_MAX_DIGITS){
      return PhoneValidationStatus.INVALID_LENGTH;
    } else if (!onlyNumbersMatcher.matches()) {
      return PhoneValidationStatus.NOT_NUMERIC;
    }

    return PhoneValidationStatus.OK;
  }
  
}
