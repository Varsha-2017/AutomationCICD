Feature: Search and place the order for products

  @OfferPage
  Scenario: Search experience for product search in both home and offers page
    Given User on Greenkart landing page
    When User searched with product Shortname <Veg> and extracted actual name of the product
    Then User searched same shortname <Veg> in offers page to check product exist
    And Validate both product name in home page and offers page

    Examples:
      | Veg  |
      | Tom  |
      | Beet |
