# Test Plan for method addMoney() in the IMoney interface

# Test cases for  class Money:

Test 1:

- Checking functionality: Adding the same type of money to the Money Object. Both values are positive.
- Input data: this: Object Money amount 10 and type CHF (object Money(10, "CHF")). Argument: object Money amount 15 and type CHF (object Money(15, "CHF"))
- Expected result: 25CHF (object Money(25, "CHF"))

Test 2:
- Checking functionality: Adding the same type of money to the Money Object. Argument value is negative.
- Input Data: this: Object Money amount 10 and type CHF (object Money(10, "CHF")). Argument: object Money amount -5 and type CHF (object Money(-5, "CHF"))
- Expected result: 5CHF (object Money(5, "CHF"))


Test 3:
- Checking functionality: Adding the same type of money to the Money object. this value is negative.
- Input Data: this: Object Money amount -10 and type CHF (object Money(-10, "CHF")). Argument: object Money amount 5 and type CHF (object Money(5, "CHF"))
- Expected result: -5CHF (object Money(-5, "CHF"))

Test 4:
- Checking functionality: Adding the same type of money to the Money Object. Argument value is zero.
- Input Data: this: Object Money amount 10 and type CHF (object Money(10, "CHF")). Argument: object Money amount 0 and type CHF (object Money(0, "CHF"))
- Expected result: 10CHF (object Money(10, "CHF"))

Test 5:
- Checking functionality: Adding the same type of money to the Money Object. Values cancel each other out.
- Input Data: this: Object Money amount 10 and type CHF (object Money(10, "CHF")). Argument: object Money amount -10 and type CHF (object Money(-10, "CHF"))
- Expected result: 0CHF (object Money(0, "CHF"))


Test 6:
- Checking functionality: Adding a different type of money to the Money Object. 
- Input Data: this: Object Money amount 10 and type CHF (object Money(10, "CHF")). Argument: object Money amount 15 and type USD (object Money(15, "USD"))
- Expected result: 10CHF + 15USD (object MoneyBag([Money(10, "CHF"), Money(15, "USD")]))
#  cases for class MoneyBag:

Test 7:
- Checking functionality: Getting null as argument.
- Input Data: this: Object Money amount 10 and type CHF (object Money(10, "CHF")). Argument: null
- Expected result: NullPointerException thrown.

# Test cases for class MoneyBag:
Test 8:
