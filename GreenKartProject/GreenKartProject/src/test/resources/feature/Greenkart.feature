Feature: Home Page Test

  Scenario: Add product to cart and place order
    Given user is on the product page
    When user validates the URL
    Then user validates "Apple" title
    Then user click on add to cart button for "Apple"
    Then user validates "Orange" title
    Then user click on add to cart button for "Orange"
    Then user validates "Pears" title
    And user click on add to cart button for "Pears"
    And user clicks on cart icon
    Then user clicks on proceed to checkout
    And user validates page url is "/cart"
    Then user validates number of items added to cart is 3
    And user clicks on place order
    Then user validates page url is "/checkout"
    Then user clicks on choose country dropdown and selects country
    Then user clicks on Agree to the Terms & Conditions checkbox
    And user clicks on proceed button
    Then user validates success message

