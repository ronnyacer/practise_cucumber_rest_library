Feature: Validating Place API's

  @tag1
  Scenario Outline: Verifying the Book is being added to the library
    Given I want to build the request with "<name>" "<isbn>"
    When user calls "addBookAPi" with "POST"
    Then the API call success with status code is 200
    And the "Msg"  in response body is "successfully added"
    And Verify Book Name created "<name>" matches using "GetBookAPI"
    Examples:
      | name      | isbn |
      | Jai111121 | Isbn |
#    | Janardy11121| Isbn1|

  @tag2
  Scenario: Verify if the Delete Book Functionality is working properly
    Given I want to Build Request with Delete Payload
    When user calls "deleteBookAPI" with "DELETE"
    Then the API call success with status code is 200
    And the "msg"  in response body is "book is successfully deleted"


