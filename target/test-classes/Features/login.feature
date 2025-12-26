Feature: Login Functionality

  


  Scenario Outline: Verify Login page functionality
   Given the user is on the login page
   When the user enter the username "<username>"
   And the user enter te password "<password>"
   And click on the loginbutton
   And the user login successfully
   
    Examples:
    
    |username|password|
    |Rajit27 |Loc27   |