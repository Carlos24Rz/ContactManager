package com.example.contactmanager;

import java.nio.file.Paths;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.Scanner;
import java.nio.file.Path;
import java.io.IOException;
import java.nio.file.Files;

public class App {
  private static final String FILE = "test.txt";

  private static void showOptions() {
    System.out.println("Available Options:");
    System.out.println("1 - Show options");
    System.out.println("2 - Load from file");
    System.out.println("3 - List all contacts");
    System.out.println("4 - Add a contact");
    System.out.println("5 - Search a contact");
    System.out.println("6 - Save to file");
    System.out.println("7 - Exit");
  }

  private static ContactManager loadFromFile(Scanner inputScanner) {
    System.out.println("Enter the path of the file to load [" + FILE + "]: ");

    String path = inputScanner.nextLine();
    Path contacts_file;

    if (path.trim().isEmpty()) {
      contacts_file = Paths.get(FILE);
    } else {
      contacts_file = Paths.get(path);
    }

    ContactManager manager = ContactManager.fromFile(contacts_file);

    System.out.println("Loaded " + manager.getNumberContacts() + " from file " + contacts_file);

    return manager;
  }

  private static void addContact(ContactManager manager, Scanner inputScanner) {
    System.out.print("Enter the contact name: ");

    String contactName = inputScanner.nextLine();

    System.out.print("Enter the phone number (10 digits): ");

    String contactPhoneNumber = inputScanner.nextLine();

    try {
      manager.addContact(contactName, contactPhoneNumber);
      System.out.println("Contact has been added");
    } catch (IllegalArgumentException e) {
      System.err.println(e.getMessage());
    }
  }

  private static void searchContact(ContactManager manager, Scanner inputScanner) {
    System.out.print("Enter the phone number to look for: ");

    String phoneNumber = inputScanner.nextLine();

    try {
      Optional<Contact> foundContact = manager.findByPhoneNumber(phoneNumber);

      String contactStr = foundContact
      .map(contact -> "Found: " + contact.getName() + " - " + contact.getPhoneNumber())
      .orElse("Not Found");

      System.out.println(contactStr);
    } catch (IllegalArgumentException e) {
      System.err.println("Error: " + e.getMessage());
    }    
  }

  private static void saveToFile(ContactManager manager, Scanner inputScanner) {
    System.out.print("Enter the path of the file to write [" + FILE + "]: ");

    String path = inputScanner.nextLine();
    Path contacts_file;
    
    if (path.trim().isEmpty()) {
      contacts_file = Paths.get(FILE);
    } else {
      contacts_file = Paths.get(path);
    }

    try {
      manager.writeToFile(contacts_file);

      System.out.println(manager.getNumberContacts() + " have been written to " + contacts_file);
    } catch (IOException e) {
      System.err.println("Failed to write contacts to " + contacts_file + ": " + e);
    }
  }

  private static void run(ContactManager manager) {
    System.out.println("Contact Manager");

    ContactManager currentManager = manager;
    

    try {
      Scanner inputScanner = new Scanner(System.in);
      boolean continueRun = true;

      while (continueRun) {
        showOptions();

        System.out.print("Enter the option number [1]: ");

        String option = inputScanner.nextLine();

        try {
          int optionNumber;
          if (option.trim().isEmpty()) {
            optionNumber = 1;
          } else {
            optionNumber = Integer.parseInt(option);
          }

          switch (optionNumber) {
            case 1:
              break;
            case 2:
              currentManager = loadFromFile(inputScanner);
              break;
            case 3:
              if (currentManager.getNumberContacts() == 0) {
                System.err.println("Contact list is empty");
              } else {
                System.out.println("Contact list:");
                Iterator<Contact> contactIterator = currentManager.getContactIterator();
                
                while (contactIterator.hasNext()) {
                  Contact contact = contactIterator.next();

                  System.out.println(contact.getName() + " - " + contact.getPhoneNumber());

                }
              }
              break;
            case 4:
              addContact(currentManager, inputScanner);
              break;
            case 5:
              searchContact(currentManager, inputScanner);
              break;
            case 6:
              saveToFile(currentManager, inputScanner);
              break;
            case 7:
              continueRun = false;
              System.out.println("Bye!");
              break;
            default:
              System.err.println("Invalid option. Plese choose from the available options.");
              break;
          }
        } catch (NumberFormatException e) {
          System.err.println("Invalid option. Please enter digits only.");
        }
      }

      try {
        currentManager.writeToFile(Paths.get(FILE));
      } catch (IOException ioException) {}

    } catch (NoSuchElementException e) {
      try {
        currentManager.writeToFile(Paths.get(FILE));
      }
      catch (IOException ioException) {}
    }
  }

  public static void main(String[] args) {
    try {
      Path contacts_file = Paths.get(FILE);

      ContactManager manager;

      if (Files.exists(contacts_file)) {
        manager = ContactManager.fromFile(Paths.get(FILE));
      } else {
        manager = new ContactManager();
      }

      run(manager);

    } catch (Exception e) {
      System.err.println("Unexpected error ocurred: " + e);
      System.exit(1);
    }
  }
}