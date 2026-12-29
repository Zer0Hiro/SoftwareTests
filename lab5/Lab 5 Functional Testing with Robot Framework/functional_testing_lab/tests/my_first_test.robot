*** Settings ***
Documentation    My first own tests for the Checkout Portal.
Resource    ../resources/checkout_keywords.resource
Suite Setup    Open Checkout Application
Suite Teardown    Close Checkout Application
Test Setup    Reset Portal State

*** Test Cases ***
Place Order Without Coupon
    [Documentation]    2 seats of Software Testing, no coupon. 
    [Tags]    MyTests Calculation
    Select Course By Value    300
    Set Seat Quantity    2
    Verify Order Summary    expected_subtotal=600 ILS
    ...    expected_discount=0 ILS
    ...    expected_vat=108.00 ILS
    ...    expected_total=708.00 ILS
    

