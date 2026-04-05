import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;


/**
 * Program to test PatientRecords methods.
 *
 * @author Suzanne Balik
 * @author Michelle Glatz
 * @author Aanya Tomar
 */
public class PatientRecordsTest {

    /** Array of patient names. */
    public static final String[] NAMES = {"Joseph Jones", "Brittany Brown",
                                          "Joel Williams", "Shannon Smith", "JoBeth Johnson"};

    /** Array of patient birthdates. */
    public static final String[] BIRTHDATES = {"06/10/1958", "08/14/1990", "02/01/1952",
                                               "12/25/2025", "10/16/1937"};

    /** Array of patient ids. */
    public static final int[] IDS = {1001, 1002, 1003, 1004, 1005};

    /**
     * Tests isLeapYear with a non-leap year.
     */
    @Test
    public void testIsLeapYear2026() {
        assertFalse(PatientRecords.isLeapYear(2026), "PatientRecords.isLeapYear(2026)");
    }

    /**
     * Tests isLeapYear with a leap year divisible by 4.
     */
    @Test
    public void testIsLeapYear2024() {
        assertTrue(PatientRecords.isLeapYear(2024), "PatientRecords.isLeapYear(2024)");
    }

    /**
     * Tests isLeapYear with a leap year divisible by 400.
     */
    @Test
    public void testIsLeapYear2000() {
        assertTrue(PatientRecords.isLeapYear(2000), "PatientRecords.isLeapYear(2000)");
    }

    /**
     * Tests isLeapYear with 1900, which is not a leap year.
     */
    @Test
    public void testIsLeapYear1900() {
        assertFalse(PatientRecords.isLeapYear(1900), "PatientRecords.isLeapYear(1900)");
    }

    /**
     * Tests invalid birthdate with incorrect month format.
     */
    @Test
    public void testIsValidBirthdateInvalidMonthFormat() {
        assertFalse(PatientRecords.isValidBirthdate("1/30/2026"),
                    "PatientRecords.isValidBirthdate(\"1/30/2026\")");
    }

    /**
     * Tests invalid birthdate with incorrect day format.
     */
    @Test
    public void testIsValidBirthdateInvalidDayFormat() {
        assertFalse(PatientRecords.isValidBirthdate("02/3/1949"),
                    "PatientRecords.isValidBirthdate(\"02/3/1949\")");
    }

    /**
     * Tests invalid birthdate with incorrect separators.
     */
    @Test
    public void testIsValidBirthdateInvalidSeparators() {
        assertFalse(PatientRecords.isValidBirthdate("05-30-2000"),
                    "PatientRecords.isValidBirthdate(\"05-30-2000\")");
    }

    /**
     * Tests invalid birthdate with month greater than 12.
     */
    @Test
    public void testIsValidBirthdateInvalidMonth() {
        assertFalse(PatientRecords.isValidBirthdate("13/13/2013"),
                    "PatientRecords.isValidBirthdate(\"13/13/2013\")");
    }

    /**
     * Tests invalid birthdate with invalid day for the month.
     */
    @Test
    public void testIsValidBirthdateInvalidDay() {
        assertFalse(PatientRecords.isValidBirthdate("06/31/2042"),
                    "PatientRecords.isValidBirthdate(\"06/31/2042\")");
    }

    /**
     * Tests invalid birthdate with year below valid range.
     */
    @Test
    public void testIsValidBirthdateInvalidYearTooLow() {
        assertFalse(PatientRecords.isValidBirthdate("10/31/1800"),
                    "PatientRecords.isValidBirthdate(\"10/31/1800\")");
    }

    /**
     * Tests invalid birthdate with year above valid range.
     */
    @Test
    public void testIsValidBirthdateInvalidYearTooHigh() {
        assertFalse(PatientRecords.isValidBirthdate("03/31/2051"),
                    "PatientRecords.isValidBirthdate(\"03/31/2051\")");
    }

    /**
     * Tests invalid birthdate with February 29 on a non-leap year.
     */
    @Test
    public void testIsValidBirthdateInvalidLeapYear() {
        assertFalse(PatientRecords.isValidBirthdate("02/29/2001"),
                    "PatientRecords.isValidBirthdate(\"02/29/2001\")");
    }

    /**
     * Tests valid birthdate with February 29 on a leap year.
     */
    @Test
    public void testIsValidBirthdateValidLeapYear() {
        assertTrue(PatientRecords.isValidBirthdate("02/29/2000"),
                    "PatientRecords.isValidBirthdate(\"02/29/2000\")");
    }

    /**
     * Tests valid birthdate with a future year in range.
     */
    @Test
    public void testIsValidBirthdateValidFutureYear() {
        assertTrue(PatientRecords.isValidBirthdate("11/29/2030"),
                    "PatientRecords.isValidBirthdate(\"11/29/2030\")");
    }

    /**
     * Tests invalid birthdate with day 00.
     */
    @Test
    public void testIsValidBirthdateDay00() {
        assertFalse(PatientRecords.isValidBirthdate("05/00/2000"),
                    "PatientRecords.isValidBirthdate(\"05/00/2000\")");
    }

    /**
     * Tests adding the first patient.
     */
    @Test
    public void testAddPatientFirstPatient() {
        int[] ids = new int[5];
        String[] names = new String[5];
        String[] birthdates = new String[5];

        int actual = PatientRecords.addPatient(0, ids, names, birthdates,
                                               "Donald Duck", "12/31/2050");

        assertEquals(1, actual, "PatientRecords.addPatient() to add first patient");
        String expected = "1001 Donald Duck      12/31/2050\n";
        String patientList = PatientRecords.getPatientList(1, ids, names, birthdates);
        assertEquals(expected, patientList,
                     "PatientRecords.getPatientList after adding first Patient");
    }

    /**
     * Tests adding the final patient to fill the arrays.
     */
    @Test
    public void testAddPatientFinalPatient() {

        int[] ids = {1001, 1002, 1003, 1004, 0};
        String[] names = {"Donald Duck", "Mickey Mouse", "Goofy", "Peter Pan", null};
        String[] birthdates = {"12/31/2050", "01/01/1900", "03/26/1959",
                               "06/17/1993", null};

        String name = "Elsa";
        String birthdate = "11/14/2022";

        int actual = PatientRecords.addPatient(4, ids, names, birthdates,
                                               name, birthdate);

        assertEquals(5, actual, "addPatient() that fills up Patient arrays");
        String expected = "1001 Donald Duck      12/31/2050\n" +
                          "1002 Mickey Mouse     01/01/1900\n" +
                          "1003 Goofy            03/26/1959\n" +
                          "1004 Peter Pan        06/17/1993\n" +
                          "1005 Elsa             11/14/2022\n";

        String patientList = PatientRecords.getPatientList(5, ids, names, birthdates);
        assertEquals(expected, patientList,
                     "getPatientList() after adding maximum number of patients.");
    }

    /**
     * Tests adding a third patient to partially filled arrays.
     */
    @Test
    public void testAddPatientThirdPatient() {
        int[] ids = {1001, 1002, 0, 0, 0};
        String[] names = {"Anna Bell", "Chris Cross", null, null, null};
        String[] birthdates = {"01/15/2001", "02/20/2002", null, null, null};

        int actual = PatientRecords.addPatient(2, ids, names, birthdates,
                                               "Daisy Duke", "03/25/2003");

        assertEquals(3, actual, "PatientRecords.addPatient() to add third patient");

        String expected = "1001 Anna Bell        01/15/2001\n" +
                          "1002 Chris Cross      02/20/2002\n" +
                          "1003 Daisy Duke       03/25/2003\n";
        String patientList = PatientRecords.getPatientList(3, ids, names, birthdates);
        assertEquals(expected, patientList,
                     "PatientRecords.getPatientList after adding third patient");
    }

    /**
     * Test searchPatientList multiple matching items.
     */
    @Test
    public void testSearchPatientListMultipleMatches() {
        String expected = "1001 Joseph Jones     06/10/1958\n" +
                          "1003 Joel Williams    02/01/1952\n" +
                          "1005 JoBeth Johnson   10/16/1937\n";

        String actual = PatientRecords.searchPatientList(5, IDS, NAMES, BIRTHDATES, "Jo");
        assertEquals(expected, actual,
                "PatientRecords.searchPatientList(5, IDS, NAMES, BIRTHDATES, \"Jo\")");

        int[] patientIds = {1001, 1002, 1003, 1004, 1005};

        String[] patientNames = {"Joseph Jones", "Brittany Brown",
                                 "Joel Williams", "Shannon Smith", "JoBeth Johnson"};

        String[] patientBirthdates = {"06/10/1958", "08/14/1990", "02/01/1952",
                                      "12/25/2025", "10/16/1937"};

        assertArrayEquals(patientIds, IDS,
                "IDS array modified in searchPatientList() when it shouldn't be");
        assertArrayEquals(patientNames, NAMES,
                "NAMES array modified in searchPatientList() when it shouldn't be");
        assertArrayEquals(patientBirthdates, BIRTHDATES,
                "BIRTHDATES array modified in searchPatientList() when it shouldn't be");

    }

    /**
     * Test searchPatientList when no patients match.
     */
    @Test
    public void testSearchPatientListNoMatch() {
        String expected = "";
        String actual = PatientRecords.searchPatientList(5, IDS, NAMES, BIRTHDATES, "BROWN");
        assertEquals(expected, actual,
                "PatientRecords.searchPatientList(5, IDS, NAMES, BIRTHDATES, \"BROWN\")");

        int[] patientIds = {1001, 1002, 1003, 1004, 1005};

        String[] patientNames = {"Joseph Jones", "Brittany Brown",
                                 "Joel Williams", "Shannon Smith", "JoBeth Johnson"};

        String[] patientBirthdates = {"06/10/1958", "08/14/1990", "02/01/1952",
                                      "12/25/2025", "10/16/1937"};

        assertArrayEquals(patientIds, IDS,
                "IDS array modified in searchPatientList() when it shouldn't be");
        assertArrayEquals(patientNames, NAMES,
                "NAMES array modified in sesrchPatientList() when it shouldn't be");
        assertArrayEquals(patientBirthdates, BIRTHDATES,
                "BIRTHDATES array modified in searchPatientList() when it shouldn't be");
    }

    /**
     * Test searchPatientList with a two-token search string.
     */
    @Test
    public void testSearchPatientTwoTokens() {
        String expected = "1001 Joseph Jones     06/10/1958\n" +
                           "1005 JoBeth Johnson   10/16/1937\n";

        String actual = PatientRecords.searchPatientList(5, IDS, NAMES, BIRTHDATES, "h J");
        assertEquals(expected, actual,
                "PatientRecords.searchPatientList(5, IDS, NAMES, BIRTHDATES, \"h J\")");

        int[] patientIds = {1001, 1002, 1003, 1004, 1005};

        String[] patientNames = {"Joseph Jones", "Brittany Brown",
                                 "Joel Williams", "Shannon Smith", "JoBeth Johnson"};

        String[] patientBirthdates = {"06/10/1958", "08/14/1990", "02/01/1952",
                                      "12/25/2025", "10/16/1937"};

        assertArrayEquals(patientIds, IDS,
                "IDS array modified in searchPatientList() when it shouldn't be");
        assertArrayEquals(patientNames, NAMES,
                "NAMES array modified in sesrchPatientList() when it shouldn't be");
        assertArrayEquals(patientBirthdates, BIRTHDATES,
                "BIRTHDATES array modified in searchPatientList() when it shouldn't be");
    }

    /**
     * Tests searchPatientList with exactly one matching patient.
     */
    @Test
    public void testSearchPatientListOneMatch() {
        String expected = "1004 Shannon Smith    12/25/2025\n";
        String actual = PatientRecords.searchPatientList(5, IDS, NAMES, BIRTHDATES, "Shannon");
        assertEquals(expected, actual,
                "PatientRecords.searchPatientList(5, IDS, NAMES, BIRTHDATES, \"Shannon\")");
    }

    /**
     * Test getPatientList with arrays not full.
     */
    @Test
    public void testGetPatientListThreePatients() {

        int[] ids = {1001, 1002, 1003, 0, 0};
        String[] names = {"Amy Apple", "Bill Brook", "Carly Cook", null, null};
        String[] birthdates = {"01/11/2011", "02/22/2022", "03/31/2033", null, null};
        int[] idsCopy = {1001, 1002, 1003, 0, 0};
        String[] namesCopy = {"Amy Apple", "Bill Brook", "Carly Cook", null, null};
        String[] birthdatesCopy = {"01/11/2011", "02/22/2022", "03/31/2033", null, null};

        String expected = "1001 Amy Apple        01/11/2011\n" +
                          "1002 Bill Brook       02/22/2022\n" +
                          "1003 Carly Cook       03/31/2033\n";

        String actual = PatientRecords.getPatientList(3, ids, names, birthdates);
        assertEquals(expected, actual,
                     "PatientRecords.getPatientList when arrays not full");

        assertArrayEquals(idsCopy, ids,
                "ids modified in PatientRecords.getPatientList when it shouldn't be");
        assertArrayEquals(namesCopy, names,
                "names modified in PatientRecords.getPatientList when it shouldn't be");
        assertArrayEquals(birthdatesCopy, birthdates,
                "birthdates modified in PatientRecords.getPatientList when it shouldn't be");
    }

    /**
     * Test getPatientList when there are no patients.
     */
    @Test
    public void testGetPatientListEmpty() {

        String expected = "";

        int[] noInts = new int[5];
        String[] noStrings = new String[5];
        String actual = PatientRecords.getPatientList(0, noInts, noStrings, noStrings);
        assertEquals(expected, actual,
                 "PatientRecords.getPatientList(0, emptyIds, emptyNames, emptyBirthdates);");

        int[] noIntsCopy = new int[5];
        String[] noStringsCopy = new String[5];
        assertArrayEquals(noIntsCopy, noInts,
              "ids array modified in PatientRecords.getPatientList when it shouldn't be");
        assertArrayEquals(noStringsCopy, noStrings,
              "names and/or birthdates array modified in getPatientList() when it shouldn't be");

    }

    /**
     * Tests getPatientList with full arrays.
     */
    @Test
    public void testGetPatientListFull() {
        String expected = "1001 Joseph Jones     06/10/1958\n" +
                          "1002 Brittany Brown   08/14/1990\n" +
                          "1003 Joel Williams    02/01/1952\n" +
                          "1004 Shannon Smith    12/25/2025\n" +
                          "1005 JoBeth Johnson   10/16/1937\n";

        String actual = PatientRecords.getPatientList(5, IDS, NAMES, BIRTHDATES);
        assertEquals(expected, actual,
                "PatientRecords.getPatientList with full arrays");
    }

    /**
     * Test given toString() method.
     */
    @Test
    public void testToString() {
        String expected = "1001 Amy Apple        01/11/1111";
        String actual = PatientRecords.toString(1001, "Amy Apple", "01/11/1111");
        assertEquals(expected, actual, "Tests that program is using given toString method");
    }

    /**
     * Tests PatientRecords methods with invalid parameter values.
     */
    @Test
    public void testInvalidMethods() {

        String[] badNames = {"Name1", "Name2", null, null};
        String[] badBirthdates = {"01/01/3000", null, null, null};
        int[] badIds = {1001, 1003, 1003, 0};

        String name = "April Fool";
        String birthdate = "04/1/2001";

        Exception exception = assertThrows(IllegalArgumentException.class,
            () -> PatientRecords.isLeapYear(0),
                  "PatientRecords.isLeapYear(0)");
        assertEquals("Invalid year", exception.getMessage(),
                  "Testing isLeapYear() - Invalid year exception message");

        exception = assertThrows(IllegalArgumentException.class,
            () -> PatientRecords.isValidBirthdate(null),
                  "PatientRecords.isValidBirthdate(null)");
        assertEquals("Null birthdate", exception.getMessage(),
                  "Testing isValidBirthdate() - Null birthdate exception message");

        exception = assertThrows(IllegalArgumentException.class,
            () -> PatientRecords.addPatient(-5, IDS, NAMES, BIRTHDATES, name, birthdate),
                  "PatientRecords.addPatient(-5, IDS, NAMES, BIRTHDATES, name, birthdate)");
        assertEquals("Negative number of patients", exception.getMessage(),
                  "Testing addPatient() - Negative number of patients exception message");

        exception = assertThrows(IllegalArgumentException.class,
             () -> PatientRecords.getPatientList(-2, badIds, badNames, badBirthdates),
                  "PatientRecords.getPatientList(-2, badIds, badNames, badBirthdates)");
        assertEquals("Negative number of patients", exception.getMessage(),
                  "Testing getPatientList() - Negative number of patients exception message");

        exception = assertThrows(IllegalArgumentException.class,
             () -> PatientRecords.searchPatientList(-2, IDS, NAMES, BIRTHDATES, name),
                  "PatientRecords.searchPatientList(-2, IDS, NAMES, BIRTHDATES, name)");
        assertEquals("Negative number of patients", exception.getMessage(),
                  "Testing searchPatientList() - Negative number of patients exception message");

        exception = assertThrows(IllegalArgumentException.class,
            () -> PatientRecords.addPatient(5, null, NAMES, BIRTHDATES, name, birthdate),
                  "PatientRecords.addPatient(5, null, NAMES, BIRTHDATES, name, birthdate)");
        assertEquals("Null ids", exception.getMessage(),
                  "Testing addPatient() - Null ids exception message");

        exception = assertThrows(IllegalArgumentException.class,
             () -> PatientRecords.addPatient(5, null, null, null, null, null),
                  "PatientRecords.addPatient(5, null, null, null, null, null)");
        assertEquals("Null ids", exception.getMessage(),
                  "Testing addPatient() - Null ids exception tested before other null tests");

        exception = assertThrows(IllegalArgumentException.class,
             () -> PatientRecords.getPatientList(5, null, NAMES, BIRTHDATES),
                  "PatientRecords.getPatientList(5, null, NAMES, BIRTHDATES)");
        assertEquals("Null ids", exception.getMessage(),
                  "Testing getPatientList() - Null ids exception message");

        exception = assertThrows(IllegalArgumentException.class,
             () -> PatientRecords.searchPatientList(5, null, NAMES, BIRTHDATES, name),
                  "PatientRecords.searchPatientList(5, null, NAMES, BIRTHDATES, name)");
        assertEquals("Null ids", exception.getMessage(),
                  "Testing searchPatientList() - Null ids exception message");

        exception = assertThrows(IllegalArgumentException.class,
             () -> PatientRecords.searchPatientList(5, null, null, null, null),
                  "PatientRecords.searchPatientList(5, null, null, null, null)");
        assertEquals("Null ids", exception.getMessage(),
                  "Testing searchPatientList() - Null ids exception tested in correct order");

        exception = assertThrows(IllegalArgumentException.class,
            () -> PatientRecords.addPatient(5, IDS, null, BIRTHDATES, name, birthdate),
                  "PatientRecords.addPatient(5, IDS, null, BIRTHDATES, name, birthdate)");
        assertEquals("Null names", exception.getMessage(),
                  "Testing addPatient() - Null names exception message");

        exception = assertThrows(IllegalArgumentException.class,
             () -> PatientRecords.addPatient(5, IDS, null, null, null, null),
                  "PatientRecords.addPatient(5, IDS, null, null, null, null)");
        assertEquals("Null names", exception.getMessage(),
                  "Testing addPatient() - Null names exception tested in correct order");

        exception = assertThrows(IllegalArgumentException.class,
             () -> PatientRecords.getPatientList(5, IDS, null, null),
                  "PatientRecords.getPatientList(5, IDS, null, null)");
        assertEquals("Null names", exception.getMessage(),
                  "Testing getPatientList() - Null names exception message");

        exception = assertThrows(IllegalArgumentException.class,
             () -> PatientRecords.searchPatientList(5, IDS, null, BIRTHDATES, name),
                  "PatientRecords.searchPatientList(5, IDS, null, BIRTHDATES, name)");
        assertEquals("Null names", exception.getMessage(),
                  "Testing searchPatientList() - Null names exception message");

        exception = assertThrows(IllegalArgumentException.class,
             () -> PatientRecords.searchPatientList(5, IDS, null, null, null),
                  "PatientRecords.searchPatientList(5, IDS, null, null, null)");
        assertEquals("Null names", exception.getMessage(),
                  "Testing searchPatientList() - Null names exception tested in correct order");

        exception = assertThrows(IllegalArgumentException.class,
            () -> PatientRecords.addPatient(5, IDS, NAMES, null, name, birthdate),
                  "PatientRecords.addPatient(5, IDS, NAMES, null, name, birthdate)");
        assertEquals("Null birthdates", exception.getMessage(),
                  "Testing addPatient() - Null birthdates exception message");

        exception = assertThrows(IllegalArgumentException.class,
             () -> PatientRecords.addPatient(5, IDS, NAMES, null, null, null),
                  "PatientRecords.addPatient(5, IDS, NAMES, null, null, null)");
        assertEquals("Null birthdates", exception.getMessage(),
                  "Testing addPatient() - Null birthdates exception tested in correct order");

        exception = assertThrows(IllegalArgumentException.class,
             () -> PatientRecords.getPatientList(5, IDS, NAMES, null),
                  "PatientRecords.getPatientList(5, IDS, NAMES, null)");
        assertEquals("Null birthdates", exception.getMessage(),
                  "Testing getPatientList() - Null birthdates exception message");

        exception = assertThrows(IllegalArgumentException.class,
             () -> PatientRecords.searchPatientList(5, IDS, NAMES, null, name),
                  "PatientRecords.searchPatientList(5, IDS, NAMES, null, name)");
        assertEquals("Null birthdates", exception.getMessage(),
                  "Testing searchPatientList() - Null birthdates exception message");

        exception = assertThrows(IllegalArgumentException.class,
             () -> PatientRecords.searchPatientList(5, IDS, NAMES, null, null),
                  "PatientRecords.searchPatientList(5, IDS, NAMES, null, null)");
        assertEquals("Null birthdates", exception.getMessage(),
             "Testing searchPatientList() - Null birthdates exception tested in correct order");

        exception = assertThrows(IllegalArgumentException.class,
            () -> PatientRecords.addPatient(5, IDS, NAMES, BIRTHDATES, name, birthdate),
                  "PatientRecords.addPatient(5, IDS, NAMES, BIRTHDATES, name, birthdate)");
        assertEquals("No room for id", exception.getMessage(),
                  "Testing addPatient() - No room for id exception message");

        exception = assertThrows(IllegalArgumentException.class,
             () -> PatientRecords.getPatientList(6, IDS, NAMES, BIRTHDATES),
                  "PatientRecords.getPatientList(6, IDS, NAMES, BIRTHDATES)");
        assertEquals("Too few ids", exception.getMessage(),
                  "Testing getPatientList() - Too few ids exception message");

        exception = assertThrows(IllegalArgumentException.class,
             () -> PatientRecords.searchPatientList(6, IDS, NAMES, BIRTHDATES, name),
                  "PatientRecords.searchPatientList(6, IDS, NAMES, BIRTHDATES, name)");
        assertEquals("Too few ids", exception.getMessage(),
                  "Testing searchPatientList() - Too few ids exception message");

        exception = assertThrows(IllegalArgumentException.class,
            () -> PatientRecords.addPatient(4, IDS, badNames, badBirthdates, null, null),
                  "PatientRecords.addPatient(4, IDS, badNames, badBirthdates, null, null)");
        assertEquals("No room for name", exception.getMessage(),
                  "Testing addPatient() - No room for name exception message");

        exception = assertThrows(IllegalArgumentException.class,
             () -> PatientRecords.getPatientList(5, IDS, badNames, badBirthdates),
                  "PatientRecords.getPatientList(5, IDS, badNames, badBirthdates)");
        assertEquals("Too few names", exception.getMessage(),
                  "Testing getPatientList() - Too few names exception message");

        exception = assertThrows(IllegalArgumentException.class,
             () -> PatientRecords.searchPatientList(5, IDS, badNames, badBirthdates, null),
                  "PatientRecords.searchPatientList(5, IDS, badNames, badBirthdates, null)");
        assertEquals("Too few names", exception.getMessage(),
                  "Testing searchPatientList() - Too few names exception message");

        exception = assertThrows(IllegalArgumentException.class,
            () -> PatientRecords.addPatient(4, IDS, NAMES, badBirthdates, null, null),
                  "PatientRecords.addPatient(4, IDS, NAMES, badBirthdates, null, null)");
        assertEquals("No room for birthdate", exception.getMessage(),
                  "Testing addPatient() - No room for birthdate exception message");

        exception = assertThrows(IllegalArgumentException.class,
             () -> PatientRecords.getPatientList(5, IDS, NAMES, badBirthdates),
                  "PatientRecords.getPatientList(5, IDS, NAMES, badBirthdates)");
        assertEquals("Too few birthdates", exception.getMessage(),
                  "Testing getPatientList() - Too few birthdates exception message");

        exception = assertThrows(IllegalArgumentException.class,
             () -> PatientRecords.searchPatientList(5, IDS, NAMES, badBirthdates, null),
                  "PatientRecords.searchPatientList(5, IDS, NAMES, badBirthdates, null)");
        assertEquals("Too few birthdates", exception.getMessage(),
                  "Testing searchPatientList() - Too few birthdates exception message");

        exception = assertThrows(IllegalArgumentException.class,
            () -> PatientRecords.addPatient(2, badIds, badNames, badBirthdates, null, null),
                  "PatientRecords.addPatient(2,badIds, badNames, badBirthdates, null, null)");
        assertEquals("Invalid id", exception.getMessage(),
                  "Testing addPatient() - Invalid id exception message");

        exception = assertThrows(IllegalArgumentException.class,
             () -> PatientRecords.getPatientList(2, badIds, badNames, badBirthdates),
                  "PatientRecords.getPatientList(2, badIds, badNames, badBirthdates)");
        assertEquals("Invalid id", exception.getMessage(),
                  "Testing getPatientList() - Invalid id exception message");

        exception = assertThrows(IllegalArgumentException.class,
             () -> PatientRecords.searchPatientList(2, badIds, badNames, badBirthdates, null),
                  "PatientRecords.searchPatientList(2, badIds, badNames, badBirthdates, null)");
        assertEquals("Invalid id", exception.getMessage(),
                  "Testing searchPatientList() - Invalid id exception message");

        exception = assertThrows(IllegalArgumentException.class,
            () -> PatientRecords.addPatient(3, IDS, badNames, badBirthdates, null, null),
                  "PatientRecords.addPatient(3, IDS, badNames, badBirthdates, null, null)");
        assertEquals("Null name", exception.getMessage(),
                  "Testing addPatient() - Null name exception message");

        exception = assertThrows(IllegalArgumentException.class,
             () -> PatientRecords.getPatientList(3, IDS, badNames, badBirthdates),
                  "PatientRecords.getPatientList(3, IDS, badNames, badBirthdates)");
        assertEquals("Null name", exception.getMessage(),
                  "Testing getPatientList() -  Null name exception message");

        exception = assertThrows(IllegalArgumentException.class,
             () -> PatientRecords.searchPatientList(3, IDS, badNames, badBirthdates, null),
                  "PatientRecords.searchPatientList(3, IDS, badNames, badBirthdates, null)");
        assertEquals("Null name", exception.getMessage(),
                  "Testing searchPatientList() -  Null name exception message");

        exception = assertThrows(IllegalArgumentException.class,
            () -> PatientRecords.addPatient(3, IDS, NAMES, badBirthdates, null, null),
                  "PatientRecords.addPatient(3, IDS, NAMES, badBirthdates, null, null)");
        assertEquals("Null birthdate", exception.getMessage(),
                  "Testing addPatient() - Null birthdate exception message");

        exception = assertThrows(IllegalArgumentException.class,
             () -> PatientRecords.getPatientList(3, IDS, NAMES, badBirthdates),
                  "PatientRecords.getPatientList(3, IDS, NAMES, badBirthdates)");
        assertEquals("Null birthdate", exception.getMessage(),
                  "Testing getPatientList() -  Null birthdate name exception message");

        exception = assertThrows(IllegalArgumentException.class,
             () -> PatientRecords.searchPatientList(3, IDS, NAMES, badBirthdates, null),
                  "PatientRecords.searchPatientList(3, IDS, NAMES, badBirthdates, null)");
        assertEquals("Null birthdate", exception.getMessage(),
                  "Testing searchPatientList() -  Null birthdate exception message");

        exception = assertThrows(IllegalArgumentException.class,
            () -> PatientRecords.addPatient(1, IDS, NAMES, badBirthdates, null, null),
                  "PatientRecords.addPatient(1, IDS, NAMES, badBirthdates, null, null)");
        assertEquals("Invalid birthdate", exception.getMessage(),
                  "Testing addPatient() - Invalid birthdate exception message");

        exception = assertThrows(IllegalArgumentException.class,
             () -> PatientRecords.getPatientList(1, IDS, NAMES, badBirthdates),
                  "PatientRecords.getPatientList(1, IDS, NAMES, badBirthdates)");
        assertEquals("Invalid birthdate", exception.getMessage(),
                  "Testing getPatientList() -  Invalid birthdate name exception message");

        exception = assertThrows(IllegalArgumentException.class,
             () -> PatientRecords.searchPatientList(1, IDS, NAMES, badBirthdates, null),
                  "PatientRecords.searchPatientList(1, IDS, NAMES, badBirthdates, null)");
        assertEquals("Invalid birthdate", exception.getMessage(),
                  "Testing searchPatientList() -  Invalid birthdate exception message");

        exception = assertThrows(IllegalArgumentException.class,
            () -> PatientRecords.addPatient(1, IDS, NAMES, BIRTHDATES, null, null),
                  "PatientRecords.addPatient(1, IDS, NAMES, BIRTHDATES, null, null)");
        assertEquals("Cannot add null name", exception.getMessage(),
                  "Testing addPatient() - Cannot add null name exception message");

        exception = assertThrows(IllegalArgumentException.class,
             () -> PatientRecords.searchPatientList(1, IDS, NAMES, BIRTHDATES, null),
                  "PatientRecords.searchPatientList(1, IDS, NAMES, BIRTHDATES, null)");
        assertEquals("Null searchString", exception.getMessage(),
                  "Testing searchPatientList() -  null searchString exception message");

        exception = assertThrows(IllegalArgumentException.class,
            () -> PatientRecords.addPatient(1, IDS, NAMES, BIRTHDATES, name, null),
                  "PatientRecords.addPatient(1, IDS, NAMES, BIRTHDATES, name, null)");
        assertEquals("Cannot add null birthdate", exception.getMessage(),
                  "Testing addPatient() - Cannot add null birthdate exception message");

        exception = assertThrows(IllegalArgumentException.class,
            () -> PatientRecords.addPatient(1, IDS, NAMES, BIRTHDATES, name, birthdate),
                  "PatientRecords.addPatient(1, IDS, NAMES, BIRTHDATES, name, birthdate)");
        assertEquals("Cannot add invalid birthdate", exception.getMessage(),
                  "Testing addPatient() - Cannot add invalid birthdate exception message");
    }
}