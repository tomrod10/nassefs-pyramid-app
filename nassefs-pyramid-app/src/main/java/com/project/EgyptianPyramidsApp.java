package com.project;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;

public class EgyptianPyramidsApp {

  // I've used two arrays here for O(1) reading of the pharaohs and pyramids.
  // other structures or additional structures can be used
  protected Pharaoh[] pharaohArray;
  protected Pyramid[] pyramidArray;
  protected HashSet<Integer> requestedPyramid = new HashSet<>();
  protected HashMap<String, String> Contributors = new HashMap<>();

  public static void main(String[] args) {
    // create and start the app
    EgyptianPyramidsApp app = new EgyptianPyramidsApp();
    app.start();
  }

  // main loop for app
  public void start() {
    Scanner scan = new Scanner(System.in);
    Character command = '_';

    // loop until user quits
    while (command != 'q') {
      printMenu();
      System.out.print("Enter a command: ");
      command = menuGetCommand(scan);

      executeCommand(scan, command);
    }
  }

  // constructor to initialize the app and read commands
  public EgyptianPyramidsApp() {
    // read egyptian pharaohs
    String pharaohFile = "/Users/tomasrodriguez/Documents/college/SJCC/Spring 2026/CIS-055 Data Structures & Algorithms/Module 10/projects/nassefs-pyramid-app/pyramid-app/nassefs-pyramid-app/src/main/java/com/project/pharaoh.json";
    JSONArray pharaohJSONArray = JSONFile.readArray(pharaohFile);

    // create and intialize the pharaoh array
    initializePharaoh(pharaohJSONArray);

    // read pyramids
    String pyramidFile = "/Users/tomasrodriguez/Documents/college/SJCC/Spring 2026/CIS-055 Data Structures & Algorithms/Module 10/projects/nassefs-pyramid-app/pyramid-app/nassefs-pyramid-app/src/main/java/com/project/pyramid.json";
    JSONArray pyramidJSONArray = JSONFile.readArray(pyramidFile);

    // create and initialize the contributors hashmap
    initializeContributor(Contributors);

    // create and initialize the pyramid array
    initializePyramid(pyramidJSONArray);

  }

  // initialize the pharaoh array
  private void initializePharaoh(JSONArray pharaohJSONArray) {
    // create array and hash map
    pharaohArray = new Pharaoh[pharaohJSONArray.size()];

    // initalize the array
    for (int i = 0; i < pharaohJSONArray.size(); i++) {
      // get the object
      JSONObject o = (JSONObject) pharaohJSONArray.get(i);

      // parse the json object
      Integer id = toInteger(o, "id");
      String name = o.get("name").toString();
      Integer begin = toInteger(o, "begin");
      Integer end = toInteger(o, "end");
      Integer contribution = toInteger(o, "contribution");
      String hieroglyphic = o.get("hieroglyphic").toString();

      // add a new pharoah to array
      Pharaoh p = new Pharaoh(id, name, begin, end, contribution, hieroglyphic);
      pharaohArray[i] = p;
    }
  }

  // initialize the pyramid array
  private void initializePyramid(JSONArray pyramidJSONArray) {
    // create array and hash map
    pyramidArray = new Pyramid[pyramidJSONArray.size()];

    // initalize the array
    for (int i = 0; i < pyramidJSONArray.size(); i++) {
      // get the object
      JSONObject o = (JSONObject) pyramidJSONArray.get(i);

      // parse the json object
      Integer id = toInteger(o, "id");
      String name = o.get("name").toString();
      JSONArray contributorsJSONArray = (JSONArray) o.get("contributors");
      String[] contributors = new String[contributorsJSONArray.size()];
      for (int j = 0; j < contributorsJSONArray.size(); j++) {
        String c = contributorsJSONArray.get(j).toString();
        contributors[j] = Contributors.get(c);
      }

      // add a new pyramid to array
      Pyramid p = new Pyramid(id, name, contributors);
      pyramidArray[i] = p;
    }
  }

  // initialize contributors hashmap
  private void initializeContributor(HashMap<String, String> Contributors) {
    for (int i = 0; i < pharaohArray.length; i++) {
      Contributors.put(pharaohArray[i].hieroglyphic, pharaohArray[i].name);
    }
  }

  // get a integer from a json object, and parse it
  private Integer toInteger(JSONObject o, String key) {
    String s = o.get(key).toString();
    Integer result = Integer.parseInt(s);
    return result;
  }

  // get first character from input
  private static Character menuGetCommand(Scanner scan) {
    Character command = '_';

    String rawInput = scan.nextLine();

    if (rawInput.length() > 0) {
      rawInput = rawInput.toLowerCase();
      command = rawInput.charAt(0);
    }

    return command;
  }

  private static Integer getId(Scanner scan, String msg) {
    Integer Id = -1;
    Boolean isValid = false;

    while (!isValid) {
      try {
        System.out.printf("%s", msg);
        String rawInput = scan.nextLine();

        if (rawInput.length() > 0) {
          Id = Integer.parseInt(rawInput);
          isValid = true;
        } else {
          System.out.println("Input cannot be empty, try again!");
        }

      } catch (NumberFormatException e) {
        System.out.println("Invalid ID, try again!");
      }
    }
    return Id;
  }

  // print all pharaohs
  private void printAllPharaoh() {
    for (int i = 0; i < pharaohArray.length; i++) {
      printLine();
      pharaohArray[i].print();
      printLine();
    }
  }

  // print specific pharaoh
  private void printSpecificPharaoh(Scanner scan) {
    Integer pharaohId = getId(scan, "Enter pharaoh ID: ");
    // System.out.printf("Enter pharaoh ID: ");
    // Integer pharaohId = Character.getNumericValue(menuGetCommand(scan));
    Pharaoh pharaoh = pharaohArray[pharaohId];
    pharaoh.print();
  }

  private void printPyramid(Pyramid pyramid) {
    System.out.printf("Pyramid %s\n", pyramid.name);
    System.out.printf("id: %d\n", pyramid.id);

    String[] contributorArr = pyramid.contributors;
    for (int i = 0; i < contributorArr.length; i++) {
      System.out.printf("Contributor %d %s\n", i + 1, contributorArr[i]);
    }
  }

  private void printAllPyramid() {
    for (int i = 0; i < pyramidArray.length; i++) {
      printLine();
      printPyramid(pyramidArray[i]);
      printLine();
    }
  }

  private void printSpecificPyramid(Scanner scan) {
    System.out.printf("Enter pyramid ID: ");
    Integer pyramidId = Character.getNumericValue(menuGetCommand(scan));
    requestedPyramid.add(pyramidId);
    printPyramid(pyramidArray[pyramidId]);
  }

  private void printRequestedPyramid() {
    System.out.println("List of requested pyramids");
    System.out.printf("\tId\tName\n");
    System.out.printf("\t---\t------------------------\n");
    for (Integer id : requestedPyramid) {
      System.out.printf("\t%d\t%s\n", id, pyramidArray[id].name);
    }
    printLine();
  }

  private Boolean executeCommand(Scanner scan, Character command) {
    Boolean success = true;

    switch (command) {
      case '1':
        printAllPharaoh();
        break;
      case '2':
        printSpecificPharaoh(scan);
        break;
      case '3':
        printAllPyramid();
        break;
      case '4':
        printSpecificPyramid(scan);
        break;
      case '5':
        printRequestedPyramid();
        break;
      case 'q':
        System.out.println("Thank you for using Nassef's Egyptian Pyramid App!");
        break;
      default:
        System.out.println("ERROR: Unknown commmand");
        success = false;
    }

    return success;
  }

  private static void printMenuCommand(Character command, String desc) {
    System.out.printf("%s\t\t%s\n", command, desc);
  }

  private static void printLine() {
    System.out.println(
        "--------------------------------------------------------------------------");
  }

  // prints the menu
  public static void printMenu() {
    printLine();
    System.out.println("Nassef's Egyptian Pyramids App");
    printLine();
    System.out.printf("Command\t\tDescription\n");
    System.out.printf("-------\t\t---------------------------------------\n");
    printMenuCommand('1', "List all the pharaohs");
    printMenuCommand('2', "Displays a specific Egyptian pharaoh");
    printMenuCommand('3', "List all the pyramids");
    printMenuCommand('4', "Displays a specific pyramid");
    printMenuCommand('5', "Displays a list of requested pyramids");
    printMenuCommand('q', "Quit");
    printLine();
  }
}
