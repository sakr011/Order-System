1615 PGR209 - Backend Exam 2023

Candidate numbers of this project:
Student 1: 2048
Student 2: 2041

We have used JDK 17 for this project.
How to run the project:
1. There should be a box that says Maven build script found in the bottom right corner of IntelliJ.
2. Click on Load button.
3. If there's no box, then go to file > project structure > setup SDK.

How to use the application:
1. Go to localhost:8080/swagger-ui.html
2. Click on the controller you want to use.
3. Click on the method you want to use.
4. Click on the Try it out button.
5. Fill in the required fields. We have some examples below.
6. Click on Execute.
7. You should now see the response body and response code.

Example usage of pagination GET request:
The pagination is set to 10 items per page by default. 
If you want to change this, you can go to the GET request for the endpoints that return a list, 
and then repeat the steps above. There will be an option to try out and then change the page number and page size.

Examples:
Replace string with your desired input.
Replace additionalProps with the corresponding id of the object you want to add.

PART: 
{
  "name": "string"
}

SUBASSEMBLIES: 
{
  "name": "string",
  "parts": {
    "additionalProp1": 0,
    "additionalProp2": 0
  }
}

MACHINE: 
{
  "name": "string",
  "subassemblies": {
    "additionalProp1": 0,
    "additionalProp2": 0,
    "additionalProp3": 0
  }
}

ORDER:
{
   "customerId": 0,
   "machines": {
    "additionalProp1": 0,
    "additionalProp2": 0,
    "additionalProp3": 0
  }
}

ADDRESS:
{
"street": "string",
"customerIds": [
    0
    ]
}

CUSTOMER:
{
  "firstName": "string",
  "lastName": "string",
    "addressIds": [
    0
    ]
}