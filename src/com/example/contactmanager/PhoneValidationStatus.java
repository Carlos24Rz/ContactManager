package com.example.contactmanager;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public enum PhoneValidationStatus {
  OK(""),
  EMPTY("Phone number must not be empty"),
  INVALID_LENGTH("Phone number must contain only 10 digits"),
  NOT_NUMERIC("Phone number must be numeric");
  
  private static final int NUMBER_MAX_DIGITS = 10;

  private String message;

  private PhoneValidationStatus(String message) {
    this.message = message;
  }

  public String getMessage() {
    return message;
  }

  public static PhoneValidationStatus validatePhone(String phoneNumber) {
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
