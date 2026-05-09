Feature: Search and place the order for products

  @PlaceOrder
  Scenario: Search experience for product search in both home and offers page
    Given User on Greenkart landing page
    When User searched with product Shortname <Veg> and extracted actual name of the product
    And Added "3" items of the selected product to cart
    Then User proceeds to checkout and validate the <Veg> items in in checkout page
    And Verify user has ability to enter promo code and place the order

    Examples:
      | Veg  |
      | Tom  |
      | Beet |
