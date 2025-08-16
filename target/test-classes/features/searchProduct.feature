Feature: Search and Place the order for Products
@offerPage
Scenario: Search Exprience for product search in both home and Offers page 
Given User is on GreenCart Leading page 
When User searched with shortname "Tom" and extracted actual name of product 
Then user searched for shortname "Tom" in offers page
And validate product name in offers page matches with landing page 

