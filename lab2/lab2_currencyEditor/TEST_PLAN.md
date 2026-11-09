# Test Plan: `addMoney()` and Related Money Operations

`addMoney()` is declared by `IMoney` and implemented by `Money` and `MoneyBag`.
This plan describes the cases documented in `MoneyTest.java` and
`MoneyBagTest.java`, along with the requested `Money.addMoney()` cases.

## Test Cases for `Money.addMoney()`

### Test 1: Add two positive amounts of the same currency

**Checking functionality:** Add money of the same currency when both values are positive.  
**Input data:** `this`: `Money(10, "CHF")`; argument: `Money(15, "CHF")`.  
**Expected result:** `25 CHF` (`Money(25, "CHF")`).

### Test 2: Add a negative argument of the same currency

**Checking functionality:** Add a negative amount of the same currency.  
**Input data:** `this`: `Money(10, "CHF")`; argument: `Money(-5, "CHF")`.  
**Expected result:** `5 CHF` (`Money(5, "CHF")`).

### Test 3: Add to a negative amount of the same currency

**Checking functionality:** Add to a negative amount of the same currency.  
**Input data:** `this`: `Money(-10, "CHF")`; argument: `Money(5, "CHF")`.  
**Expected result:** `-5 CHF` (`Money(-5, "CHF")`).

### Test 4: Add zero of the same currency

**Checking functionality:** Adding zero of the same currency does not change the amount.  
**Input data:** `this`: `Money(10, "CHF")`; argument: `Money(0, "CHF")`.  
**Expected result:** `10 CHF` (`Money(10, "CHF")`).

### Test 5: Add amounts that cancel each other out

**Checking functionality:** Add opposite amounts of the same currency.  
**Input data:** `this`: `Money(10, "CHF")`; argument: `Money(-10, "CHF")`.  
**Expected result:** `0 CHF` (`Money(0, "CHF")`).

### Test 6: Add money of a different currency

**Checking functionality:** Adding a different currency creates a `MoneyBag`.  
**Input data:** `this`: `Money(10, "CHF")`; argument: `Money(15, "USD")`.  
**Expected result:** `10 CHF + 15 USD` (`MoneyBag` containing `Money(10, "CHF")` and `Money(15, "USD")`).

### Test 7: Add a null argument

**Checking functionality:** Handle a null argument.  
**Input data:** `this`: `Money(10, "CHF")`; argument: `null`.  
**Expected result:** `NullPointerException` thrown.

## Test Cases for `MoneyBag.addMoney()`

The initial bag for these cases is `MoneyBag(Money(10, "USD"), Money(15, "CHF"))`.

### Test 8: Add an existing currency

**Checking functionality:** Add an amount to a currency already in the bag.  
**Input data:** `this`: the initial bag; argument: `Money(5, "USD")`.  
**Expected result:** `15 USD + 15 CHF` (`MoneyBag` containing `Money(15, "USD")` and `Money(15, "CHF")`).

### Test 9: Add a null argument

**Checking functionality:** Handle a null argument.  
**Input data:** `this`: the initial bag; argument: `null`.  
**Expected result:** `NullPointerException`.

### Test 10: Add a new currency

**Checking functionality:** Add a currency not already in the bag.  
**Input data:** `this`: the initial bag; argument: `Money(15, "NIS")`.  
**Expected result:** `15 NIS + 10 USD + 15 CHF` (`MoneyBag` containing all three amounts).

### Test 11: Add a negative amount that cancels an existing currency

**Checking functionality:** Adding a negative amount removes the existing currency when the amounts sum to zero.  
**Input data:** `this`: the initial bag; argument: `Money(-10, "USD")`.  
**Expected result:** `15 CHF` (`Money(15, "CHF")`).

## Test Cases for `MoneyBag.contains()`

The initial bag for these cases is `MoneyBag(Money(10, "USD"), Money(15, "CHF"))`.

### Test 12: Bag contains the exact amount and currency

**Checking functionality:** Check for an amount and currency present in the bag.  
**Input data:** the initial bag; argument: `Money(10, "USD")`.  
**Expected result:** `true`.

### Test 13: Bag does not contain the requested amount

**Checking functionality:** Check for an amount that differs from the amount stored for that currency.  
**Input data:** the initial bag; argument: `Money(20, "USD")`.  
**Expected result:** `false`.

### Test 14: Check whether the bag contains null

**Checking functionality:** Handle a null query value.  
**Input data:** the initial bag; argument: `null`.  
**Expected result:** `false`, as stated in the test comment.

### Test 15: Check whether the bag contains a zero amount

**Checking functionality:** Check for zero amount in a currency whose non-zero amount is in the bag.  
**Input data:** the initial bag; argument: `Money(0, "USD")`.  
**Expected result:** `false`.

## Test Cases for `Money.equals()`

The fixture money is `Money(12, "CHF")`; the second fixture money is `Money(14, "CHF")`.

### Test 16: Compare money objects with the same value

**Checking functionality:** Objects with equal amount and currency are equal.  
**Input data:** `Money(12, "CHF")` compared with `Money(12, "CHF")`.  
**Expected result:** `true`.

### Test 17: Compare a money object with null

**Checking functionality:** A money object is not equal to null.  
**Input data:** `Money(12, "CHF")` compared with `null`.  
**Expected result:** `false`.

### Test 18: Compare money objects with different amounts

**Checking functionality:** Objects with different amounts are not equal.  
**Input data:** `Money(12, "CHF")` compared with `Money(14, "CHF")`.  
**Expected result:** `false`.

## Notes

- The `testContains_Null()` implementation currently accepts either a `true` result
  or a `NullPointerException`, although its comment says the expected result is
  `false`. The test should be aligned with the intended behavior.
- `MoneyTest.java` currently implements only the positive addition case among
  the six `Money.addMoney()` cases above; the other five are planned cases.
