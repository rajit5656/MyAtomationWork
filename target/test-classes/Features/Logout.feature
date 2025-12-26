Feature: Logout Functionality

  Background:
 Given the user is on the login page
   When the user enter the username "Rajit27"
   And the user enter te password "Loc_27"
    And click on the loginbutton


@Login
  Scenario: Verify that the user is able to logout the pag
    Given the user is on the Homepage
   When Click on the Profile icon
   And Click on the Yes button
   And the user logout successfully
   
  
  
    