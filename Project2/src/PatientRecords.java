import java.util.Scanner;

/**
 * PatientRecords is a program that allows a user to manage a small list
 * of patients for a medical practice. The program allows users to add
 * patients, list all stored patients, and search for patients by name.
 *
 * Each patient has a unique id, a name, and a birthdate in the format
 * MM/DD/YYYY. Patient data is stored using parallel arrays with a
 * maximum capacity of five patients.
 *
 * The program continually displays a menu until the user chooses to quit.
 *
 * @author Aanya Tomar
 */
public class PatientRecords {

    /** Maximum number of patients. */
    public static final int MAX_PATIENTS = 5;

    /** First patient id. */
    public static final int START_ID = 1001;

    /** Minimum valid year. */
    public static final int MIN_YEAR = 1900;

    /** Maximum valid year. */
    public static final int MAX_YEAR = 2050;

    /** Length of a valid birthdate string. */
    public static final int BIRTHDATE_LENGTH = 10;

    /** Index of first slash in birthdate. */
    public static final int FIRST_SLASH_INDEX = 2;

    /** Index of second slash in birthdate. */
    public static final int SECOND_SLASH_INDEX = 5;

    /** Index of first day digit in birthdate. */
    public static final int DAY_TENS_INDEX = 3;

    /** Index of second day digit in birthdate. */
    public static final int DAY_ONES_INDEX = 4;

    /** Index of first year digit in birthdate. */
    public static final int YEAR_THOUSANDS_INDEX = 6;

    /** Index of second year digit in birthdate. */
    public static final int YEAR_HUNDREDS_INDEX = 7;

    /** Index of third year digit in birthdate. */
    public static final int YEAR_TENS_INDEX = 8;

    /** Index of fourth year digit in birthdate. */
    public static final int YEAR_ONES_INDEX = 9;

    /** Value used to build two-digit numbers. */
    public static final int TEN = 10;

    /** Value used to build three-digit place values. */
    public static final int HUNDRED = 100;

    /** Value used to build four-digit place values. */
    public static final int THOUSAND = 1000;

    /** Month value for February. */
    public static final int FEBRUARY = 2;

    /** Month value for April. */
    public static final int APRIL = 4;

    /** Month value for June. */
    public static final int JUNE = 6;

    /** Month value for September. */
    public static final int SEPTEMBER = 9;

    /** Month value for November. */
    public static final int NOVEMBER = 11;

    /** Maximum month value. */
    public static final int MAX_MONTH = 12;

    /** Maximum days in a 31-day month. */
    public static final int DAYS_IN_LONG_MONTH = 31;

    /** Maximum days in a 30-day month. */
    public static final int DAYS_IN_SHORT_MONTH = 30;

    /** Maximum days in February during a leap year. */
    public static final int DAYS_IN_LEAP_FEBRUARY = 29;

    /** Maximum days in February during a non-leap year. */
    public static final int DAYS_IN_FEBRUARY = 28;

    /** Number used in leap year divisibility check. */
    public static final int LEAP_YEAR_DIVISOR = 4;

    /** Number used in century divisibility check. */
    public static final int CENTURY_DIVISOR = 100;

    /** Number used in 400-year divisibility check. */
    public static final int FOUR_HUNDRED_YEAR_DIVISOR = 400;

    /**
     * Main method that runs the program.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {

        Scanner scnr = new Scanner(System.in);

        int[] ids = new int[MAX_PATIENTS];
        String[] names = new String[MAX_PATIENTS];
        String[] birthdates = new String[MAX_PATIENTS];

        int numberOfPatients = 0;
        String option = "";

        while (!option.equalsIgnoreCase("Q")) {

            displayMenu();
            option = scnr.next();

            if (option.equalsIgnoreCase("A")) {

                if (numberOfPatients >= MAX_PATIENTS) {
                    System.out.println("Patient list is full");
                    System.out.println();
                }
                else {

                    scnr.nextLine();
                    System.out.print("Name: ");
                    String name = scnr.nextLine();

                    System.out.print("Birthdate (MM/DD/YYYY): ");
                    String birthdate = scnr.next();

                    if (!isValidBirthdate(birthdate)) {
                        System.out.println("Invalid birthdate");
                        System.out.println();
                    }
                    else {
                        numberOfPatients = addPatient(numberOfPatients, ids,
                                names, birthdates, name, birthdate);
                        System.out.println();
                    }
                }

            }
            else if (option.equalsIgnoreCase("L")) {

                System.out.println();
                System.out.println(" Id       Name         Birthdate");
                System.out.println("--------------------------------");

                System.out.print(getPatientList(numberOfPatients, ids,
                        names, birthdates));

                System.out.println();
                System.out.println();
            }
            else if (option.equalsIgnoreCase("S")) {

                scnr.nextLine();
                System.out.print("Name (contains/is): ");
                String search = scnr.nextLine();

                System.out.println();
                System.out.println(" Id       Name         Birthdate");
                System.out.println("--------------------------------");

                System.out.print(searchPatientList(numberOfPatients, ids,
                        names, birthdates, search));

                System.out.println();
                System.out.println();
            }
            else if (!option.equalsIgnoreCase("Q")) {

                System.out.println("Invalid option");
                System.out.println();
            }
        }

        scnr.close();
    }

    /**
     * Displays the program menu.
     */
    public static void displayMenu() {

        System.out.println("PatientRecords - Please choose an option.");
        System.out.println();
        System.out.println("A - Add patient");
        System.out.println("L - List patients");
        System.out.println("S - Search for patient");
        System.out.println("Q - Quit");
        System.out.println();
        System.out.print("Option: ");
    }

    /**
     * Returns true if the given year is a leap year.
     *
     * @param year year to check
     * @return true if the year is a leap year and false otherwise
     * @throws IllegalArgumentException if year is less than 1900 or greater than 2050
     */
    public static boolean isLeapYear(int year) {

        if (year < MIN_YEAR || year > MAX_YEAR) {
            throw new IllegalArgumentException("Invalid year");
        }

        if (year % LEAP_YEAR_DIVISOR == 0
                && (year % CENTURY_DIVISOR != 0
                || year % FOUR_HUNDRED_YEAR_DIVISOR == 0)) {
            return true;
        }

        return false;
    }

    /**
     * Returns true if birthdate is a valid date in the format MM/DD/YYYY
     * between 01/01/1900 and 12/31/2050 inclusive.
     *
     * @param birthdate birthdate string to validate
     * @return true if birthdate is valid and false otherwise
     * @throws IllegalArgumentException if birthdate is null
     */
    public static boolean isValidBirthdate(String birthdate) {

        if (birthdate == null) {
            throw new IllegalArgumentException("Null birthdate");
        }

        if (birthdate.length() != BIRTHDATE_LENGTH) {
            return false;
        }

        if (birthdate.charAt(FIRST_SLASH_INDEX) != '/'
                || birthdate.charAt(SECOND_SLASH_INDEX) != '/') {
            return false;
        }

        if (!Character.isDigit(birthdate.charAt(0))
                || !Character.isDigit(birthdate.charAt(1))
                || !Character.isDigit(birthdate.charAt(DAY_TENS_INDEX))
                || !Character.isDigit(birthdate.charAt(DAY_ONES_INDEX))
                || !Character.isDigit(birthdate.charAt(YEAR_THOUSANDS_INDEX))
                || !Character.isDigit(birthdate.charAt(YEAR_HUNDREDS_INDEX))
                || !Character.isDigit(birthdate.charAt(YEAR_TENS_INDEX))
                || !Character.isDigit(birthdate.charAt(YEAR_ONES_INDEX))) {
            return false;
        }

        int month = (birthdate.charAt(0) - '0') * TEN
                + (birthdate.charAt(1) - '0');

        int day = (birthdate.charAt(DAY_TENS_INDEX) - '0') * TEN
                + (birthdate.charAt(DAY_ONES_INDEX) - '0');

        int year = (birthdate.charAt(YEAR_THOUSANDS_INDEX) - '0') * THOUSAND
                + (birthdate.charAt(YEAR_HUNDREDS_INDEX) - '0') * HUNDRED
                + (birthdate.charAt(YEAR_TENS_INDEX) - '0') * TEN
                + (birthdate.charAt(YEAR_ONES_INDEX) - '0');

        if (year < MIN_YEAR || year > MAX_YEAR) {
            return false;
        }

        if (month < 1 || month > MAX_MONTH) {
            return false;
        }

        int maxDay = DAYS_IN_LONG_MONTH;

        if (month == APRIL || month == JUNE
                || month == SEPTEMBER || month == NOVEMBER) {
            maxDay = DAYS_IN_SHORT_MONTH;
        }
        else if (month == FEBRUARY) {

            if (isLeapYear(year)) {
                maxDay = DAYS_IN_LEAP_FEBRUARY;
            }
            else {
                maxDay = DAYS_IN_FEBRUARY;
            }
        }

        if (day < 1 || day > maxDay) {
            return false;
        }

        return true;
    }

    /**
     * Adds the given patient to the arrays and returns the new number of patients.
     *
     * @param numberOfPatients current number of patients
     * @param ids array of patient ids
     * @param names array of patient names
     * @param birthdates array of patient birthdates
     * @param name patient name to add
     * @param birthdate patient birthdate to add
     * @return updated number of patients
     * @throws IllegalArgumentException if any parameter or existing data is invalid
     */
    public static int addPatient(int numberOfPatients, int[] ids,
                                 String[] names, String[] birthdates,
                                 String name, String birthdate) {

        if (numberOfPatients < 0) {
            throw new IllegalArgumentException("Negative number of patients");
        }

        if (ids == null) {
            throw new IllegalArgumentException("Null ids");
        }

        if (names == null) {
            throw new IllegalArgumentException("Null names");
        }

        if (birthdates == null) {
            throw new IllegalArgumentException("Null birthdates");
        }

        if (numberOfPatients >= ids.length) {
            throw new IllegalArgumentException("No room for id");
        }

        if (numberOfPatients >= names.length) {
            throw new IllegalArgumentException("No room for name");
        }

        if (numberOfPatients >= birthdates.length) {
            throw new IllegalArgumentException("No room for birthdate");
        }

        for (int i = 0; i < numberOfPatients; i++) {
            if (ids[i] != START_ID + i) {
                throw new IllegalArgumentException("Invalid id");
            }
        }

        for (int i = 0; i < numberOfPatients; i++) {
            if (names[i] == null) {
                throw new IllegalArgumentException("Null name");
            }
        }

        for (int i = 0; i < numberOfPatients; i++) {
            if (birthdates[i] == null) {
                throw new IllegalArgumentException("Null birthdate");
            }
        }

        for (int i = 0; i < numberOfPatients; i++) {
            if (!isValidBirthdate(birthdates[i])) {
                throw new IllegalArgumentException("Invalid birthdate");
            }
        }

        if (name == null) {
            throw new IllegalArgumentException("Cannot add null name");
        }

        if (birthdate == null) {
            throw new IllegalArgumentException("Cannot add null birthdate");
        }

        if (!isValidBirthdate(birthdate)) {
            throw new IllegalArgumentException("Cannot add invalid birthdate");
        }

        ids[numberOfPatients] = START_ID + numberOfPatients;
        names[numberOfPatients] = name;
        birthdates[numberOfPatients] = birthdate;

        return numberOfPatients + 1;
    }

    /**
     * Returns a formatted string of all patients in the arrays.
     *
     * @param numberOfPatients current number of patients
     * @param ids array of patient ids
     * @param names array of patient names
     * @param birthdates array of patient birthdates
     * @return formatted patient list or empty string if there are no patients
     * @throws IllegalArgumentException if any parameter or existing data is invalid
     */
    public static String getPatientList(int numberOfPatients, int[] ids,
                                        String[] names, String[] birthdates) {

        if (numberOfPatients < 0) {
            throw new IllegalArgumentException("Negative number of patients");
        }

        if (ids == null) {
            throw new IllegalArgumentException("Null ids");
        }

        if (names == null) {
            throw new IllegalArgumentException("Null names");
        }

        if (birthdates == null) {
            throw new IllegalArgumentException("Null birthdates");
        }

        if (numberOfPatients > ids.length) {
            throw new IllegalArgumentException("Too few ids");
        }

        if (numberOfPatients > names.length) {
            throw new IllegalArgumentException("Too few names");
        }

        if (numberOfPatients > birthdates.length) {
            throw new IllegalArgumentException("Too few birthdates");
        }

        for (int i = 0; i < numberOfPatients; i++) {
            if (ids[i] != START_ID + i) {
                throw new IllegalArgumentException("Invalid id");
            }
        }

        for (int i = 0; i < numberOfPatients; i++) {
            if (names[i] == null) {
                throw new IllegalArgumentException("Null name");
            }
        }

        for (int i = 0; i < numberOfPatients; i++) {
            if (birthdates[i] == null) {
                throw new IllegalArgumentException("Null birthdate");
            }
        }

        for (int i = 0; i < numberOfPatients; i++) {
            if (!isValidBirthdate(birthdates[i])) {
                throw new IllegalArgumentException("Invalid birthdate");
            }
        }

        String list = "";

        for (int i = 0; i < numberOfPatients; i++) {
            list += toString(ids[i], names[i], birthdates[i]) + "\n";
        }

        return list;
    }

    /**
     * Returns a formatted string of patients whose names contain the search string.
     *
     * @param numberOfPatients current number of patients
     * @param ids array of patient ids
     * @param names array of patient names
     * @param birthdates array of patient birthdates
     * @param searchString string to search for in patient names
     * @return formatted matching patient list or empty string if there are no matches
     * @throws IllegalArgumentException if any parameter or existing data is invalid
     */
    public static String searchPatientList(int numberOfPatients, int[] ids,
                                           String[] names, String[] birthdates,
                                           String searchString) {

        if (numberOfPatients < 0) {
            throw new IllegalArgumentException("Negative number of patients");
        }

        if (ids == null) {
            throw new IllegalArgumentException("Null ids");
        }

        if (names == null) {
            throw new IllegalArgumentException("Null names");
        }

        if (birthdates == null) {
            throw new IllegalArgumentException("Null birthdates");
        }

        if (numberOfPatients > ids.length) {
            throw new IllegalArgumentException("Too few ids");
        }

        if (numberOfPatients > names.length) {
            throw new IllegalArgumentException("Too few names");
        }

        if (numberOfPatients > birthdates.length) {
            throw new IllegalArgumentException("Too few birthdates");
        }

        for (int i = 0; i < numberOfPatients; i++) {
            if (ids[i] != START_ID + i) {
                throw new IllegalArgumentException("Invalid id");
            }
        }

        for (int i = 0; i < numberOfPatients; i++) {
            if (names[i] == null) {
                throw new IllegalArgumentException("Null name");
            }
        }

        for (int i = 0; i < numberOfPatients; i++) {
            if (birthdates[i] == null) {
                throw new IllegalArgumentException("Null birthdate");
            }
        }

        for (int i = 0; i < numberOfPatients; i++) {
            if (!isValidBirthdate(birthdates[i])) {
                throw new IllegalArgumentException("Invalid birthdate");
            }
        }

        if (searchString == null) {
            throw new IllegalArgumentException("Null searchString");
        }

        String list = "";

        for (int i = 0; i < numberOfPatients; i++) {
            if (names[i].contains(searchString)) {
                list += toString(ids[i], names[i], birthdates[i]) + "\n";
            }
        }

        return list;
    }

    /**
     * Returns a formatted string for one patient row.
     *
     * @param id patient id
     * @param name patient name
     * @param birthdate patient birthdate
     * @return formatted patient row
     */
    public static String toString(int id, String name, String birthdate) {
        return String.format("%4d %-16s %-10s", id, name, birthdate);
    }
}