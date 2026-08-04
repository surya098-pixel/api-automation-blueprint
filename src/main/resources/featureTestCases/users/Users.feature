Feature: Users API — CRUD lifecycle
  As a QA engineer
  I want to verify the Users API contract
  So that regressions are caught before release

  @smoke @users
  Scenario: List users returns a paginated response
    Given I request page 2 of users
    Then the response status should be 200
    And the response time should be under 3000 ms
    And the response should match schema "schema/users/user-list.schema.json"
    And the response field "page" should not be null

  @regression @users
  Scenario: Fetch a single user by id
    When I fetch user with id 2
    Then the response status should be 200
    And the response field "data.id" should not be null
    And the response field "data.email" should not be null

  @regression @users
  Scenario: Fetching a non-existent user returns 404
    When I fetch user with id 999
    Then the response status should be 404

  @smoke @users
  Scenario: Create a user
    When I create a user with name "morpheus" and job "leader"
    Then the response status should be 201
    And the response field "name" should equal "morpheus"
    And the response field "job" should equal "leader"

  @regression @users
  Scenario: Update a user with PUT
    When I update user 2 with name "morpheus" and job "zion resident"
    Then the response status should be 200
    And the response field "job" should equal "zion resident"

  @regression @users
  Scenario: Delete a user
    When I delete user 2
    Then the response status should be 204
