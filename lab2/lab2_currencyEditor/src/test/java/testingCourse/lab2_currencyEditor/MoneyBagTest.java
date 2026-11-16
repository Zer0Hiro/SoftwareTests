package testingCourse.lab2_currencyEditor;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MoneyBagTest {
    private MoneyBag mb10usd15chf;


    @BeforeEach
    void setUp() {
        mb10usd15chf = new MoneyBag(new Money(10, "USD"), new Money(15, "CHF"));

    }

    @AfterEach
    void tearDown() {
    }


    //Test 8:
    //- Checking functionality: Adding existing currency to the MoneyBag object.
    //- Input Data: this: Object MoneyBag with 10USD and 15CHF (Object MoneyBag(new Money(10, "USD"), new Money(15, "CHF"))).
    //  Argument: object Money amount 5 and type USD (object Money(5, "USD"))
    //- Expected result: 15USD + 15CHF (object MoneyBag(new Money(15, "USD"), new Money(15, "CHF")))
    @Test
    void testAddMoney_ExistingCurrency() {
        MoneyBag expected = new MoneyBag(new Money(15, "USD"), new Money(15, "CHF"));
        IMoney result = mb10usd15chf.addMoney(new Money(5, "USD"));
        // assertTrue(expected.equals(result));
        assertEquals(expected, result);
//        System.out.println("testAddMoney_ExistingCurrency: " + result);
    }


    @Test
    // Test X:
    // Checking functionality: Adding non-existing currency with amount 0 to the MoneyBag object.
    // Input Data: this: Object MoneyBag with 10USD and 15CHF (Object MoneyBag(new Money(10, "USD"), new Money(15, "CHF"))).
    //             Argument: object Money amount 0 and type EUR (object Money(0, "EUR"))
    // Expected result: 10USD + 15CHF (object MoneyBag(new Money(10, "USD"), new Money(15, "CHF")))
    void testAddMoney_NonExistingZeroCurrency() {
        MoneyBag expected = mb10usd15chf;
        IMoney result = mb10usd15chf.addMoney(new Money(0, "EUR"));
        // assertTrue(expected.equals(result));
        assertEquals(expected, result);
//        System.out.println("testAddMoney_ExistingCurrency: " + result);
    }



    // Test 9:
    // Checking functionality: Getting null as argument.
    // Input Data: this: Object MoneyBag with 10USD and 15CHF (Object MoneyBag(new Money(10, "USD"), new Money(15, "CHF"))).
    //             Argument: null
    // Expected result: NullPointerException thrown.
    @Test
    void testAddMoney_NullArgument() {
        try {
            mb10usd15chf.addMoney(null);
            // assertTrue(false); // Should not reach this line unless the exception was not thrown.
            fail("Expected NullPointerException to be thrown, but it wasn't");
        } catch (NullPointerException e) {
            assertTrue(true); // Exception was thrown as expected. Test passed.
        }

    }

    //    Test: 10
//    Checking functionality: Adding new type of Money to MoneyBag
//    Input Data: this: Object MoneyBag 10 USD and 15 CHF (object MoneyBag())
//                Argument:Object Money amount 15 and type NIS (object Money(15,"NIS")
//    Expected result: 15NIS + 10USD + 15CHF (object MoneyBag(new Money(15, "NIS"), new Money(10, "USD"), new Money(15, "CHF")))
    @Test
    void testAddMoney_NewCurrency() {
        MoneyBag expected = new MoneyBag(new Money(15, "NIS"), mb10usd15chf);
        IMoney result = mb10usd15chf.addMoney(new Money(15, "NIS"));
//        assertTrue(expected.equals(result));
        assertEquals(expected, result);
//        System.out.println("testAddMoney_NewCurrency: " + result);
    }

    //Test: 11
    // Checking functionality: Adding negative amount of Money to MoneyBag summing to zero
    // Input Data: this: Object MoneyBag 10 USD and 15 CHF (object MoneyBag())
    //             Argument: Object Money amount -10 and type USD (object Money(-10,"USD")
    // Expected result: {15CHF} (object MoneyBag(new Money(15, "CHF")))
    @Test
    void testAddMoney_NegativeAmount() {
        Money expected = new Money(15, "CHF");
        IMoney result = mb10usd15chf.addMoney(new Money(-10, "USD"));
//        assertTrue(expected.equals(result));
        assertEquals(expected, result);
//        System.out.println("testAddMoney_NegativeAmount: " + result);
    }


    // Test 12:
    // Checking functionality: Checking if the MoneyBag contains a specific amount of money.
    // Input Data: this: Object MoneyBag with 10USD and 15CHF (Object MoneyBag(new Money(10, "USD"), new Money(15, "CHF"))).
    //             Argument: object Money amount 10 and type USD (object Money(10, "USD"))
    // Expected result: true
    @Test
    void testContains_BagContainsExactAmount() {
        boolean expected = true;
        boolean result = mb10usd15chf.contains(new Money(10, "USD"));
        assertEquals(expected, result);
//        System.out.println("testContains_BagContainsExactAmount: " + result);
    }

    // Test 13:
    // Checking functionality: Checking if the MoneyBag contains a specific amount of money that is not in the bag.
    // Input Data: this: Object MoneyBag with 10USD and 15CHF (Object MoneyBag(new Money(10, "USD"), new Money(15, "CHF"))).
    //             Argument: object Money amount 20 and type USD (object Money(20, "USD"))
    // Expected result: false
    @Test
    void testContains_BagDoesNotContainAmount() {
        boolean expected = false;
        boolean result = mb10usd15chf.contains(new Money(20, "USD"));
        assertEquals(expected, result);
//        System.out.println("testContains_BagDoesNotContainAmount: " + result);
    }

    //Test: 14
    // Checking functionality: Checking if MoneyBag contains Null
    // Input Data: this: Object MoneyBag 10 USD and 15 CHF (object MoneyBag())
    // Expected result: false
    @Test
    void testContains_Null() {
        try {
            assertTrue(mb10usd15chf.contains(null));

        } catch (NullPointerException e) {
            assertTrue(true);
        }
    }

    //Test: 15
    // Checking functionality: Checking if MoneyBag contains Money with amount 0
    // Input Data: this: Object MoneyBag 10 USD and 15 CHF (object MoneyBag())
    //                   Object Money amount 0 and type USD (object Money(0,"USD")
    // Expected result: false
    @Test
    void testContains_ZeroAmount() {
        assertFalse(mb10usd15chf.contains(new Money(0, "USD")));
//        System.out.println("testContains_ZeroAmount: " + false);
    }


}