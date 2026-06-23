# System Alert Management

For the implementation of the API functionalities that allow the management of system alerts I made the following:

* Main class which reads the input, parses the commands and executes them;
* CommandsPlatform class which implements the commands for servers, groups and listeners;
* Database which I implemented with the Singleton design pattern in order to exist a single global instance. Within the database there is all the information of the application (servers, groups and alerts);
* User is the base class for users, which contains name, role and email for each one;
* Admin extends the Operator class which in turn extends the User class and represents the corresponding type of user;
* Server represents the subject from the Observer design pattern and notifies the group when an alert appears;
* ResourceGroup represents the observer from the same design pattern and contains the members and the list of alerts;
* Location represents the location of a server, and Alert is the alert associated with a server, this containing information about the type of the alert and severity, a message and the corresponding IP address;
* Also, in the implementation there are also the enumerations for AlertType, Severity, ServerStatus and PathTypes(in order to be able to find out which is the type of the input, servers, groups or listener). In case errors appear when performing one of the operations, the exceptions are thrown: MissingIpAddressException, UserException and LocationException;
* Factory class through which the Factory Method design pattern is implemented, creates objects of type Admin or Operator depending on the role of the user;
* Command class is an abstract class used for the Command design pattern and defines the execute() method which is implemented in the AddGroupCommand and AddMemberCommand classes which call the functions from the platform.

Design patterns used:

* Singleton: I used Singleton in Database so that the application has a single global instance which stores the data about servers, groups and alerts;
* Factory Method: I used Factory Method in the Factory class which contains the userCreate() method in order to create objects of type Admin or Operator depending on the role of the User;
* Observer: I used Observer in Server(which is the subject) and ResourceGroup(which is the observer) in order to implement the automatic notification of the group when the server receives a new alert. In case an alert appears, the server notifies the group and it updates the list of alerts through the update() method;
* Command: I used Command in the Command, AddGroupCommand and AddMemberCommand classes in order to realize the organization of the commands in objects of type Command. In the abstract Command class we have the execute() function which is later implemented in the created classes for adding a group or a member. Thus, the corresponding functions from CommandsPlatform are called and there is a delimitation between the execution of the commands and the logic from Main.
