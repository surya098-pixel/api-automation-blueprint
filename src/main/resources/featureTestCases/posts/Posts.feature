Feature: Posts API — chained requests
  Demonstrates the most common real-world API test pattern:
  make request A, extract a value from the response, use it in request B,
  then verify the two responses are consistent with each other.

  @smoke @posts @chained
  Scenario: A user's posts all reference that user's id
    Given I fetch the user list
    When I extract the id of the first user
    And I list posts for the extracted user
    Then the response status should be 200
    And every post in the response belongs to the extracted user
    And the response contains at least 1 posts
