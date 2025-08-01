Feature: Create product using POST method
  @Post
  Scenario Outline: validate post product api status code works correctly
    Given Enter the url of Products api
    When Enter the end path pram for the Products
    And Enter the request body of product <ProductTitle> <ProductPrice> <description> <category>
    Then validate the response code For the post product api 200
    Then validate the product id

    Examples:
      | ProductTitle |ProductPrice| description | category   |
      | Bags        |10          |School Bags  | Leather      |

