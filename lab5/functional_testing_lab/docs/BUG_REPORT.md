# Defect Investigation Report
**Course:** Introduction to Software Testing  
**Students:** [Student 1 Name & ID] | [Student 2 Name & ID]  
**Date:** [Submission Date]

---

## Defect Summary
| Defect ID | Associated Test Suite | Affected Feature | Severity |
| :--- | :--- | :--- | :--- |
| **DEF-01** | `smoke_tests.robot` | VAT & Total calculation with coupon | High |
| **DEF-02** | `validation_tests.robot` | Seat quantity upper boundary limit | Medium |

---

### Defect 1: Incorrect VAT Base on Discounted Orders
* **Test Case Name:** `Smoke Purchase With BRAUDE10 Coupon` (`tests/smoke_tests.robot`)
* **Steps to Reproduce:**
  1. Select course: Software Testing (300 ILS, option value `300`)
  2. Set quantity: 1
  3. Apply coupon code: `BRAUDE10` (10%)
  4. Inspect summary section.
* **Mathematical Discrepancy (SRS vs. Actual):**
  * Expected Discounted Subtotal: 300 − 30 = **270 ILS**
  * Expected VAT (18% of Discounted Subtotal): 270 × 0.18 = **48.60 ILS** (expected total **318.60 ILS**)
  * Actual VAT displayed in AUT: **54.00 ILS** (= 300 × 0.18)
  * Actual Total displayed in AUT: **324.00 ILS** (= 270 + 54.00)
* **Root Cause Analysis (from `log.html` & code inspection):**
  * `log.html` shows the failing assertion on `${LBL_VAT}`: `Text '54.00 ILS' (str) should be '48.60 ILS' (str)`.
  * In `recalculate()` (`aut/checkout_portal.html`) VAT is computed as `subtotal * 0.18` instead of `discountedSubtotal * 0.18`. This breaks SRS 5.1: "VAT (18%) must always be calculated on the discounted subtotal, never on the gross subtotal."
  * Any order with a coupon is overcharged by 18% of the discount amount (here 5.40 ILS). Orders without a coupon are not affected, which is why the baseline smoke test passes.
  * Fix: `const vat = discountedSubtotal * 0.18;`

---

### Defect 2: Missing Upper Boundary Enforcement on Seats
* **Test Case Name:** `Eleven Seats Exceeds Upper Boundary` (`tests/validation_tests.robot`)
* **Steps to Reproduce:**
  1. Enter seat quantity of: 11 (course: Software Testing)
  2. Fill valid customer details (`Israel Israeli`, `student@e.braude.ac.il`).
  3. Click "Confirm and Pay".
* **Expected Result (per SRS):**
  * Expected Error Locator / Message: `#quantityBoundaryError` visible with "Maximum 10 seats per booking."
  * Expected Section Visibility: `#confirmationSection` stays hidden and `#orderFormSection` stays visible (submission blocked).
* **Actual Result:**
  * Did the order pass to confirmation? **Yes.** The order is confirmed with an `ORD-` id. `log.html` shows `${SEC_CONFIRMATION}` states `['attached', 'defocused', 'enabled', 'visible']` where `hidden` was expected. The boundary error message is never shown.
* **Impact & Root Cause:**
  * Impact: a single booking can exceed the 10-seat business limit (SRS 5.2), and the user gets no warning.
  * Root cause: the submit handler in `aut/checkout_portal.html` only rejects `isNaN(qty) || qty <= 0`. There is no `qty > 10` check, and no code ever displays `#quantityBoundaryError` (it is only hidden, in the reset handler).
  * Fix: add a `qty > 10` guard that shows `#quantityBoundaryError` and returns before confirmation, and show the message from the quantity `input` handler as well.
  * Note: the valid boundaries pass (`Zero Seats Clears Summary And Blocks Order`, `Ten Seats Maximum Is Accepted`), so the defect is only above the upper limit.
