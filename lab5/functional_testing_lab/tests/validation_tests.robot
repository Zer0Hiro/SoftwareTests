*** Settings ***
Documentation     Edge-case suite: seat quantity boundaries, evaluated against SRS 5.2.
Resource          ../resources/checkout_keywords.resource
Suite Setup       Open Checkout Application
Suite Teardown    Close Checkout Application
Test Setup        Reset Portal State


*** Test Cases ***
Zero Seats Clears Summary And Blocks Order
    [Documentation]    quantity <= 0 zeroes the summary and blocks submission.
    [Tags]             Validation    Boundary
    Select Course By Value    300
    Set Seat Quantity         0
    Verify Order Summary      expected_subtotal=0 ILS
    ...                       expected_discount=0 ILS
    ...                       expected_vat=0.00 ILS
    ...                       expected_total=0.00 ILS
    Fill Customer Details     Israel Israeli    ${VALID_EMAIL}
    Submit Order
    Verify Order Is Blocked

Ten Seats Maximum Is Accepted
    [Documentation]    10 seats is the highest valid quantity.
    ...                10 x 300 = 3000, VAT 3000 x 0.18 = 540.00, total 3540.00.
    [Tags]             Validation    Boundary
    Select Course By Value    300
    Set Seat Quantity         10
    Verify Order Summary      expected_subtotal=3000 ILS
    ...                       expected_discount=0 ILS
    ...                       expected_vat=540.00 ILS
    ...                       expected_total=3540.00 ILS
    Fill Customer Details     Israel Israeli    ${VALID_EMAIL}
    Submit Order
    Verify Order Confirmation Displayed    expected_customer_name=Israel Israeli

Eleven Seats Exceeds Upper Boundary
    [Documentation]    more than 10 seats must show #quantityBoundaryError
    ...                ("Maximum 10 seats per booking.") and block submission.
    [Tags]             Validation    Boundary    DEF-02
    Select Course By Value    300
    Set Seat Quantity         11
    Fill Customer Details     Israel Israeli    ${VALID_EMAIL}
    Submit Order
    Verify Order Is Blocked
    Verify Quantity Boundary Error Displayed
