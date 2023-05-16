# Group 2 Report

## Table of Contents

1. [Team Members and Roles](#team-members-and-roles)
2. [Summary of Individual Contributions](#summary-of-individual-contributions)
3. [Conflict Resolution Protocol](#conflict-resolution-protocol)
4. [Application Description](#application-description)
5. [Application UML](#application-uml)
6. [Application Design and Decisions](#application-design-and-decisions)
7. [Testing Summary](#testing-summary)
8. [Implemented Features](#implemented-features)
9. [Conclusion](#conclusion) 
10. [Team Meetings](#team-meetings)

## Team Members and Roles
| UID | Name | Role |
| :--- | :----: | ---: |
| u7447218 | Alvin Tang | Login, UI Design and Testing |
| u7467739 | Divyam Pahuja | Login, Peer to Peer Messaging, Firebase |
| u7416833 | Yiran Mao | Firebase |
| u6427001 | Cormac Kikkert | Search, Red-black tree data structure |
| u7442650 | Pratham Roy | Tokenizer/Parser for search, Report |

## Summary of Individual Contributions

*[Summarise the contributions made by each member to the project, e.g. code implementation, code design, UI design, report writing, etc.]*

*[Code Implementation. Which features did you implement? Which classes or methods was each member involved in? Provide an approximate proportion in pecentage of the contribution of each member to the whole code implementation, e.g. 30%.]*

*Here is an example:*

*UID1, Name1, I contribute 30% of the code. Here are my contributions:*
* A.class
* B.class: function1(), function2(), ...
* ....

*you should ALSO provide links to the specified classes and/or functions*

*[Code Design. What design patterns, data structures, did the involved member propose?]*

*[UI Design. Specify what design did the involved member propose? What tools were used for the design?]*

*[Report Writing. Which part of the report did the involved member write?]*

*[Slide preparation. Were you responsible for the slides?]*

*[Miscellaneous contributions. You are welcome to provide anything that you consider as a contribution to the project or team.]*

## Conflict Resolution Protocol
To ensure effective collaboration and smooth progress, the group functions were divided and assigned based on individual strengths and interests. 

Initially, a meeting was held to discuss the project's scope, objectives, and deliverables. Each member expressed their preferences, and tasks were assigned accordingly. To ensure effective communication and coordination, weekly meetings were scheduled, but their frequency was conditional on the group's agreement. In the meantime, a group chat was established to keep everyone updated on ongoing progress and discussions.
To address potential conflicts or disagreements within the group, an open communication policy was adopted. In case of conflicting opinions, discussions were encouraged to ensure a common understanding. If necessary, a standard voting process was implemented to resolve disagreements.
The group established a conflict resolution protocol in various scenarios. If someone fell behind in their tasks, the group agreed to work together to support and help that individual, while being understanding and not taking over their responsibilities. Aggressive checkpoints were put in place to ensure timely progress, but the group also acknowledged the importance of prioritizing health, and if someone fell ill, they were encouraged to seek medical attention and receive necessary rest, with other members willing to fill in where needed.
To work effectively in the same repository, the group followed a structured approach. Initially, we created a code base together to establish a common understanding. For the general and basic features, each member worked independently on their assigned tasks in separate branches, using a naming convention that included the task name. Once the task was completed, a merge request was created to combine the changes into the main code base.
Overall, the group adopted a collaborative and understanding approach, emphasizing effective communication, flexibility, and teamwork to ensure the successful implementation of the MyEduApp.


## Application Description
The MyEduApp is a mobile application designed to facilitate remote learning for students. In today's digital era, traditional learning methods are being augmented and transformed by technology, and our app aims to provide a comprehensive platform that encompasses various features to enhance the educational experience.
This project serves as an opportunity to apply the concepts and skills learned throughout the software construction course. It involves the complete software development life cycle, from design and specification to documentation, implementation, and testing. By undertaking this project, practical experience is gained in developing a graphical user interface (GUI) application using Java and essential development tools such as Android Studio and Git. The application aims to offer a unique and innovative approach by incorporating our very own creative ideas and features.
While the primary objective of this project is not merely to develop the best app, it is to showcase our understanding of the course concepts and apply them effectively during the app's implementation. The journey of developing this app involves regular meetings, contributions, and commits, emphasizing the significance of teamwork and collaboration in software engineering.

The login page where users can sign up with their names and phone number, or login, incase they already have an account.
![Login](./images/Login.jpeg) <br>
![LoginScreenLight](./images/LoginScreenLight.jpg) <br>

After loggin in/signing up, we have the dashboard for our application, which contains icons for all its separate functionalities.
![Dashboard](./images/Dashboard.jpeg) <br>

By clicking on the **Search** icon, we come across the search functionality which implements a search for users and a search for courses.
![Search](./images/Search.jpeg) <br>

The search for courses functionality is integrated with more than 3000 data instances and the search for users method is ported to the Firebase RegisteredUsers collection.
![Search courses](./images/Search courses.jpeg) <br>
![Search Users](./images/Search Users.jpeg) <br>

A user can view the details of the courses from the local JSON database and enrol in the course for themselves. Additionaly, once enrolled, the user is also able to withdraw from the course for themselves.
![Course details](./images/Course details.jpeg) <br>
![Course withdrawal](./images/Course withdrawal.jpeg) <br>

Users can also view others' details and click on the messaging icon beside their name to start a direct messaging conversation with them.
![User details](./images/User details.jpeg) <br>

By clicking on the **Your Profile** icon, a user can view their own personal information with the courses in which they have enrolled.
![Your profile](./images/Your profile.jpeg) <br>

By clicking on the **Course Info** icon, a user can view the courses in which they have enrolled.
![Course info](./images/Course info.jpeg) <br>

By clicking on the **Chat with Peers** icon, a user can access the functionality of directly messaging with staff members and their peers.
The search for user function is also available for this feature.
![Messaging](./images/Messaging.jpeg) <br>

The app also supports the landscape layout variant for the UI.
![Search horizontal](./images/Search horizontal.jpeg) <br>

## Application UML

![ClassDiagramExample](./images/ClassDiagramExample.png) <br>
*[Replace the above with a class diagram. You can look at how we have linked an image here as an example of how you can do it too.]*

## Application Design and Decisions

*Please give clear and concise descriptions for each subsections of this part. It would be better to list all the concrete items for each subsection and give no more than `5` concise, crucial reasons of your design. Here is an example for the subsection `Data Structures`:*

*I used the following data structures in my project:*

1. *LinkedList*

   * *Objective: It is used for storing xxxx for xxx feature.*

   * *Locations: line xxx in XXX.java, ..., etc.*

   * *Reasons:*

     * *It is more efficient than Arraylist for insertion with a time complexity O(1)*

     * *We don't need to access the item by index for this feature*

2. ...

3. ...

**Data Structures**

*[What data structures did your team utilise? Where and why?]*

**Design Patterns**

*[What design patterns did your team utilise? Where and why?]*

**Grammar(s)**

Production Rules:
    
    <Non-Terminal> ::= <some output>
    <Non-Terminal> ::= <some output>

*[How do you design the grammar? What are the advantages of your designs?]*

*If there are several grammars, list them all under this section and what they relate to.*

**Tokenizer and Parsers**

*[Where do you use tokenisers and parsers? How are they built? What are the advantages of the designs?]*

**Surprise Item**

*[If you implement the surprise item, explain how your solution addresses the surprise task. What decisions do your team make in addressing the problem?]*

**Other**

*[What other design decisions have you made which you feel are relevant? Feel free to separate these into their own subheadings.]*

## Testing Summary
The testing approach for the MyEduApp includes both unit tests and integration tests to ensure the proper functioning of individual packages and the app as a whole.
For instance in case of the login system package, the unit tests focus on each individual class within the package. Four test classes are created, corresponding to the four classes in the login package. Mockito is utilized in the JUnit4 tests to simulate the use of the Firebase connection and the Android app context, eliminating the need to interact with actual external components like a Firebase project. For example, a HashMap is created to mimic the behavior of the SharedPreferences API in Android, which is used to save users' credentials in the LoggedInStateTest class.
The purpose of these unit tests is two-fold. Firstly, they aim to ensure that every method within each class functions as expected, verifying the correctness of the implementation. Secondly, they check if the states in the state design pattern integrate well with the LoginSystem class, validating the overall behavior and interaction of the components.
The LoginSystemTest class specifically includes both valid and invalid cases for the login() and logout() methods to achieve statement completeness. This means that different scenarios are tested, covering successful logins with correct credentials and unsuccessful logins with various types of invalid credentials (e.g., empty email address, empty password, valid email address with an incorrect password). By including these cases, the test coverage is comprehensive, ensuring that the login system is thoroughly tested.
In addition to unit tests, integration tests are conducted using Espresso to validate the functioning of the entire app. For the login system, these tests focus on verifying that logins are successful with correct credentials and unsuccessful with incorrect ones. Moreover, the integration tests also ensure that all elements that display in portrait view are also properly shown in horizontal view. This helps identify and prevent any mistakes or missing elements in the res/layout-land configuration files that could result in certain text or buttons being absent in the horizontal view.

![Testing1](./images/Testing1.jpeg) <br>
![Testing2](./images/Testing2.jpeg) <br>
## Implemented Features
Feature                             | Difficulty | Description                                                        | Main contributor(s)
------------------------------------|------------|--------------------------------------------------------------------|--------------------
Basic feature 1 (Login)             | Easy       | Log in to the app (Sign up for new user)                           | Divyam, Alvin
Basic feature 2 (Data file)         | Easy       | Data file with 2500 valid data instances, simulating a data stream | Frank
Basic feature 3 (Visualise)         | Medium     | Load and visualise data                                            | Everyone
Basic feature 4 (Search feature)    | Medium     | Search for information with tokeniser and parser                   | Pratham
General feature 1 [UI-Layout]       | Easy       | Portrait and landscape layout variants for the UI, including support for different screen sizes                             | Alvin
General feature 2 [UI-Test]         | Hard       | Espresso integration tests for UI                                  | Alvin
General feature 3 [Data-Deletion]   | Hard       | Deletion method of a Red-Black Tree                                | Cormac
General feature 4 [P2P-DM]          | Hard       | Ability to message each other directly in private                  | Divyam
General feature 5 [P2P-Block]       | Medium     | Ability to block others from messaging the user                    | Divyam
General feature 6 [FB-Auth]         | Easy       | Firebase for user authentication/authorisation                     | Divyam
General feature 7 [FB-Persist]      | Medium     | Data persistence with Firebase                                     | Frank

## Conclusion
The possibilities for the content and features of the MyEduApp were vast and open-ended. We had the freedom to explore various aspects of learning systems, including data structures, tokenizer/parser, data persistence, design patterns, software testing, and more. By reflecting on the overall design and software engineering process, we looked to manifest our knowledge and skills gained throughout the course and create an educational app that stands out in terms of functionality and user experience.
In the future, as more time is allocated for the development of the MyEduApp, there are several ways in which its functionalities can be enhanced and improved. One area of focus could be the refinement and expansion of the existing features. For example, the app can benefit from incorporating personalized learning experiences. By leveraging user data and preferences, the app can offer tailored recommendations for courses, resources, and study materials. Implementing machine learning algorithms and data analytics techniques can help analyze user behavior and patterns to provide personalized suggestions that cater to individual learning needs and goals.
Another aspect that can be enhanced in the future is the user interface and user experience. Conducting user research, usability testing, and gathering feedback from users can provide valuable insights into areas that can be improved. Based on this feedback, the app's interface can be refined to be more intuitive, visually appealing, and responsive across different devices and screen sizes.
Expanding the app's content library is also crucial for future improvements. This can involve collaborating with educational institutions, subject matter experts, and content creators to continuously add new courses, lectures, quizzes, and interactive learning materials. By diversifying the content, the app can cater to a broader range of subjects and topics, ensuring that users have access to a comprehensive educational resource.
In summary, with more time and resources, the MyEduApp can be enhanced in several ways. By refining existing features, incorporating personalized learning experiences, improving the user interface, expanding the content library, and optimizing performance, the app can evolve into a comprehensive and indispensable tool for remote learning.
In conclusion, the My Educational App is a project that combines the realms of education and technology, aiming to redefine remote learning for students. It serves as a platform for us to showcase our understanding of software construction principles while providing a valuable tool for learners seeking a comprehensive and engaging educational experience.

## Team Meetings

- [Team Meeting 1](./meeting1.md)
- [Team Meeting 2](./meeting2.md)
- [Team Meeting 3](./meeting3.md)
- [Team Meeting 4](./meeting4.md)
- [Team Meeting 5](./meeting5.md)
