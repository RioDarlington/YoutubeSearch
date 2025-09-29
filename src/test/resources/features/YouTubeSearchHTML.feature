Feature: This feature will search and compile a youtubers recent videos with a maximum amount of 27

  #    Background
  Background:
    Given I have opened a browser

    # Scenario
  Scenario:
    When I navigate to the homepage
    And I search for the following youtuber and extract their most recent videos and export to HTML:
      | youtuber | amount |
      | Smii7y   | 5      |
    Then I open the html page

