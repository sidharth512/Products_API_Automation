
Feature: Get Product Data using GET method
  @Login
  Scenario: Verify the get api for the Products
    Given Enter the url of Products api
    When Enter the end path pram for the Products
    Then validate the response code as 200
@Login
  Scenario Outline: Verify the Employees Details
    Given Enter the url of Products api
    When Enter the end path pram for get the product data
    Then Validate the Name of first product <title>
    Examples:
      | title |
      | Fjallraven - Foldsack No. 1 Backpack, Fits 15 Laptops |
