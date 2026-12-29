*** Settings ***
Documentation     Data-driven coupon matrix, evaluated against SRS 5.3.
Resource          ../resources/checkout_keywords.resource
Suite Setup       Open Checkout Application
Suite Teardown    Close Checkout Application
Test Setup        Reset Portal State


*** Test Cases ***
Coupon Validation Matrix
    [Documentation]    Each row applies one coupon code and checks the expected outcome.
    [Tags]             DataDriven    Coupon
    [Template]         Coupon Should Be
    BRAUDE10                    accepted
    BRAUDE20                    accepted
    ${SPACE}BRAUDE10${SPACE}    accepted

Coupon Validation Matrix 1
    [Documentation]    Each row applies one coupon code and checks the expected outcome.
    [Tags]             DataDriven    Coupon
    [Template]         Coupon Should Be
    braude10                    rejected
    !@#$%                       rejected
    INVALID_CODE                rejected

*** Keywords ***
Coupon Should Be
    [Documentation]    Applies ${code} and verifies it was accepted or rejected.
    [Arguments]    ${code}    ${expected}
    Apply Discount Coupon And Wait For Resolution    ${code}
    IF    '${expected}' == 'accepted'
        Verify Coupon Applied Successfully
    ELSE
        Verify Coupon Rejection Message
    END
