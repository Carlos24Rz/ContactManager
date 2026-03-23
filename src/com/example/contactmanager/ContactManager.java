package com.example.contactmanager;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Stream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ContactManager {

  private List<Contact> contacts;

  public ContactManager() {
    this.contacts = new ArrayList<Contact>();
  }

  private ContactManager(List<Contact> contacts) {
    this.contacts = contacts;
  }

  private String serializeContact(Contact contact) {
    return contact.getName() + ":" + contact.getPhoneNumber();
  }

  public int getNumberContacts() {
    return contacts.size();
  }

  public Optional<Contact> findByPhoneNumber(String phoneNumber) {
    String trimmedPhoneNumber = phoneNumber.trim();
    PhoneValidationStatus validationStatus = PhoneValidationStatus.validatePhone(trimmedPhoneNumber);

    if (validationStatus != PhoneValidationStatus.OK)
    {
      throw new IllegalArgumentException(validationStatus.getMessage());
    }

    for (Contact contact : contacts) {
      if (contact.getPhoneNumber().equals(trimmedPhoneNumber)) {
        return Optional.of(new Contact(contact));
      }
    }

    return Optional.empty();
  }

  public void addContact(String name, String phoneNumber) {
    try {
      Contact newContact = new Contact(name, phoneNumber);

      for (Contact contact : contacts) {
        String contactName = contact.getName();
        if (contactName.equals(newContact.getName())) {
          throw new IllegalArgumentException("Contact '" + contactName + "' already exists");
        }
      }

      contacts.add(newContact);
    } catch (IllegalArgumentException e) {
      throw new IllegalArgumentException("Failed to add contact: " + e.getMessage());
    }
  }

  public Iterator<Contact> getContactIterator() {
    return contacts.iterator();
  }

  public static ContactManager fromFile(Path filePath) {
    if (!Files.exists(filePath)) {
      throw new IllegalArgumentException("Filepath " + filePath.toString() + " does not exist");
    }

    List<Contact> newContacts = new ArrayList<Contact>();

    try (Stream<String> lines = Files.lines(filePath)) {
      AtomicInteger lineNumber = new AtomicInteger(0);
      lines.forEach(line-> {
        int currentLineNumber = lineNumber.incrementAndGet();
        String[] parsedLine = line.split(":", 2);

        if (parsedLine.length != 2)
        {
          throw new IllegalArgumentException("Failed to parse " + filePath.toString() + " at line number " + String.valueOf(currentLineNumber));
        }

        try {
          newContacts.add(new Contact(parsedLine[0], parsedLine[1]));
        } catch (IllegalArgumentException e) {
          throw new IllegalArgumentException("Failed to parse " + filePath + " at line number " + currentLineNumber + ": " + e.getMessage());
        }
      });
    } catch (IOException e) {
      throw new RuntimeException("Failed to read file " + filePath + e);
    }

    return new ContactManager(newContacts);
  }

  public void writeToFile(Path outPath) throws IOException {
    if (contacts.size() == 0) return;

    List<String> contactList = new ArrayList<>();

    for (Contact contact : contacts) {
      contactList.add(serializeContact(contact));
    }

    Files.write(outPath, contactList);
  }
}
