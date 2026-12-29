*** Settings ***
Documentation     Smoke testing suite: Verifying critical Happy-Path user journeys.
...               Notice: Contains 1 working baseline test, and 1 assigned student test.
Resource          ../resources/checkout_keywords.resource
Suite Setup       Open Checkout Application
Suite Teardown    Close Checkout Application
Test Setup        Reset Portal State

*** Test Cases ***
Baseline Smoke Purchase Without Coupon (Passed)
    [Documentation]    Baseline test: 1 seat of Software Testing with no discount.
    ...                Verifies basic calculation and successful order confirmation.
    [Tags]             Smoke    HappyPath
    Select Course By Value                 300
    Set Seat Quantity                      1
    Verify Order Summary                   expected_subtotal=300 ILS
    ...                                    expected_discount=0 ILS
    ...                                    expected_vat=54.00 ILS
    ...                                    expected_total=354.00 ILS
    Fill Customer Details                  name=Israel Israeli    email=israel@e.braude.ac.il
    Submit Order
    Verify Order Confirmation Displayed    expected_customer_name=Israel Israeli

Smoke Purchase With BRAUDE10 Coupon
    [Documentation]    1 seat of Software Testing with BRAUDE10 (10%).
    ...                SRS 5.1: discount 30, taxable 270, VAT 270 x 0.18 = 48.60, total 318.60.
    [Tags]             Smoke    Coupon    DEF-01
    Select Course By Value                 300
    Set Seat Quantity                      1
    Apply Discount Coupon And Wait For Resolution    BRAUDE10
    Verify Coupon Applied Successfully
    Verify Order Summary                   expected_subtotal=300 ILS
    ...                                    expected_discount=30 ILS
    ...                                    expected_vat=48.60 ILS
    ...                                    expected_total=318.60 ILS
    Fill Customer Details                  name=Israel Israeli    email=israel@e.braude.ac.il
    Submit Order
    Verify Order Confirmation Displayed    expected_customer_name=Israel Israeli