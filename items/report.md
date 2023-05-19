# Group 2 Report

<style>
  .vertical-img {
      max-width: 20%;
  }
  .horizontal-img {
      max-width: 30%;
  }
</style>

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

|   UID    |      Name      |                  Role                   |
|:--------:|:--------------:|:---------------------------------------:|
| u7447218 |   Alvin Tang   |      Login, UI design and testing       |
| u7467739 | Divyam Pahuja  | Login, peer-to-peer messaging, Firebase |
| u7416833 |   Yiran Mao    |       Firebase, data persistence        |
| u6427001 | Cormac Kikkert |  Search, Red-black tree data structure  |
| u7442650 |  Pratham Roy   | Tokeniser and parser for search, report |

## Summary of Individual Contributions

- **u6427001 Cormac Kikkert**

  I contributed about 20% of the code. The files I worked on:
  * [Iterator](app/src/main/java/au/edu/anu/g2/myeducationalapp/iterator/Iterator.java)
  * [Red-Black Tree Iterator](app/src/main/java/au/edu/anu/g2/myeducationalapp/iterator/RedBlackTreeIterator.java)
  * [Search Engine](app/src/main/java/au/edu/anu/g2/myeducationalapp/search/SearchEngine.java)
  * [Tree Search Engine](app/src/main/java/au/edu/anu/g2/myeducationalapp/search/TreeSearchEngine.java)
  * [Node](app/src/main/java/au/edu/anu/g2/myeducationalapp/tree/Node.java)
  * [Red-Black Colour](app/src/main/java/au/edu/anu/g2/myeducationalapp/tree/RedBlackColour.java)
  * [Red-Black Tree](app/src/main/java/au/edu/anu/g2/myeducationalapp/tree/RedBlackTree.java)
  * [Red-Black Tree Node](app/src/main/java/au/edu/anu/g2/myeducationalapp/tree/RedBlackTreeNode.java)
  * [Tree](app/src/main/java/au/edu/anu/g2/myeducationalapp/tree/Tree.java)
  * [TreeNode](app/src/main/java/au/edu/anu/g2/myeducationalapp/tree/TreeNode.java)
  * [SearchCourseActivity](app/src/main/java/au/edu/anu/g2/myeducationalapp/ui/SearchCourseActivity.java)
    * Originally written by me. Alvin later changed the types once we got Firebase integration going.
      Loading was done on a background thread via Async, which caused issues.
      Divyam fixed this by running it on a background thread without `async`.

  These files were written by Cormac entirely, though the red-black tree insertion 
  and deletion code follows the Red Black Tree algorithms presented in *Introduction to Algorithms (CLRS)*,
  with a few differences (cleaner and object orientated). Made design decisions regarding prefix search,
  and the implementation of the above. Described these in the report.

- **u7467739 Divyam Pahuja**
  
  I primarily worked on implementing the following features - 
    * [General feature 4 [P2P-DM]] Hard Ability to message each other directly in private. UI done by Alvin.
    * [General feature 5 [P2P-Block]] Medium Ability to block others from messaging the user.
    * [General feature 5 [P2P-Restriction]] Hard Ability to restrict who can message them based on some association.
    * [Basic Feature 1 [User login]] Log in to the app (Sign up for new user) along with Alvin.
    * UI animations.
    * Wrote p2p section of the report.  
  Which involves the following code -
    * [All files under p2p package](app/src/main/java/au/edu/anu/g2/myeducationalapp/p2p)
  
- **u7447218 Alvin Tang**
  
  I mainly contributed to the following tasks.
  - [login/](app/src/main/java/au/edu/anu/g2/myeducationalapp/login)
    - State design pattern implementation of for the login system
    - The login system is for the first basic feature and [FB-Auth].
  - [ui/](app/src/main/java/au/edu/anu/g2/myeducationalapp/ui),
    [res/layout/](app/src/main/res/layout) and [res/layout-land/](app/src/main/res/layout-land)
    - UI frontend design except for DirectMessageActivity and ConversationActivity, which are done mostly by Divyam. 
  - [values/](app/src/main/res/values)
    - [colors.xml](app/src/main/res/values/colors.xml) and [themes.xml](app/src/main/res/values/themes.xml):
      colour schemes to provide support for light and dark themes.
      - Including [themes.xml for dark mode](app/src/main/res/values-night/themes.xml)
    - [dimens.xml](app/src/main/res/values/dimens.xml):
      avoids hardcoding of dimensions used in layout XML files.
    - [strings.xml](app/src/main/res/values/strings.xml): avoids hardcoding of text shown on frontend,
      facilitates multilingual support.
      - To demonstrate benefits of using strings.xml, translations for
        [AU](app/src/main/res/values-en-rAU/strings.xml),
        [GB](app/src/main/res/values-en-rGB/strings.xml) and
        [US](app/src/main/res/values-en-rUS/strings.xml) locales are also included.

- **u7416833 Yiran Mao (Frank)**
  
  I mainly contributed to the following tasks:
  - Local Java class [Course](app/src/main/java/au/edu/anu/g2/myeducationalapp/data/Course.java)
    to instantiate each course data
  - Local Java class [User](app/src/main/java/au/edu/anu/g2/myeducationalapp/data/User.java)
    to instantiate each user information
  - [FB-Persist] Local database, the JSON files which store the data
  - Keep the local database (i.e. the JSON file) be synced with the remote database
    (We used [Firestore](https://console.firebase.google.com/u/0/project/comp2100-myeduapp/firestore/data/)
    in Google Firebase for storing the data)
    - [DataManager](app/src/main/java/au/edu/anu/g2/myeducationalapp/data/DataManager.java) to keep the data synced.
  - The UML graph
  - The introduction video to our app features: [features.mp4](items/features.mp4)

- **u7442650 Pratham Roy**
  
  I worked on the following parts of the project:-
  - Basic feature 4 (The search functionality for information on our app), [Search-Invalid], [Search-Filter] - The search functionality makes use of a tokenizer and parser with a formal grammar of our own creation.
      - [Parser](app/src/main/java/au/edu/anu/g2/myeducationalapp/parser/Parser.java)
      - [SearchUser](app/src/main/java/au/edu/anu/g2/myeducationalapp/parser/SearchUser.java)
  - Worked on compiling and writing the majority of the report (Team Members and Roles, Conflict Resolution Protocol,
    Application Description, Implemented Features, Conclusion, Compiling the sections "Application Design and Decisions",
    "Testing Summary").

## Conflict Resolution Protocol

To ensure efficient collaboration and smooth progress, the group functions were divided and
assigned based on individual strengths and interests.

Our initial meeting was held to discuss the project's scope, objectives, and deliverables.
Each member expressed their preferences, and tasks were assigned accordingly. To facilitate
effective communication and coordination, weekly meetings were scheduled, with the frequency
subject to agreement among group members. Additionally, a group chat on WhatsApp was established
to keep everyone updated on ongoing progress and discussions.

To address potential conflicts and disagreements within the group, we adopted an open
communication policy. In cases of differing opinions, discussions were encouraged to
foster a common understanding. If necessary, a standard voting process was implemented
to resolve disagreements.

The group developed a conflict resolution protocol for various scenarios.
If a member fell behind on their tasks, the group agreed to provide support and
assistance while remaining understanding and refraining from taking over their
responsibilities. To ensure timely progress, we implemented regular checkpoints.
However, the group also recognised the importance of prioritizing health. If
someone felt unwell, they were encouraged to seek medical attention and take
necessary rest, with other members ready to step in when needed.

To work effectively in the same repository, our group established a development
structure. We began by creating a code base collaboratively to establish a common
framework for the Android app. For basic and general features, each member worked
independently on their assigned tasks in separate branches, following a naming convention
that clearly represented the task names. Upon task completion, merge requests were
created for peer review, idea explanations, and seamless integration of changes
into the main branch.

Overall, the group embraced a collaborative and understanding approach, placing
emphasis on effective communication, flexibility, and teamwork to ensure the
successful implementation of MyEduApp.

## Application Description

MyEduApp is a mobile application aimed at facilitating remote learning for students.
In today's digital era, technology is augmenting and transforming traditional learning methods.
Our goal is to provide a comprehensive platform with a range of features that enhance
the educational experience.

This project presents an opportunity to apply the concepts and skills learned
throughout the course on software construction. It encompasses the entire software
development life cycle, including design, specification, documentation, implementation,
and testing. By undertaking this project, we gain practical experience in developing
a graphical user interface (GUI) application using Java, along with essential
development tools like Android Studio and Git. Our application offers a unique
and innovative approach by incorporating our own creative ideas and features.

The main objective of this project is not only to develop the best app but also
to demonstrate our understanding of software development concepts and apply them
effectively in the app's implementation. The journey of developing this app
involves regular meetings, contributions, and Git commits, emphasising the
importance of teamwork and collaboration in software engineering.

### Login and Sign Up

When the user launches the app, they are greeted by the splash screen and the
welcome page. Upon clicking "Get Started" on the welcome page, the app navigates
to the login page where the user may log in with their email address and password.

A user may also sign up for a new account. Note that an ANU email address or a
Gmail address is required. The user may input their Australian mobile phone
number in either the international format (starting with +61 4) or the national
format (beginning with 04). To ensure security, the app requires passwords to
be at least 8 characters long. 

![Splash screen](./images/NewImages/MainActivity.jpg){:class="vertical-img"}
![Welcome](./images/NewImages/Welcome.jpg){:class="vertical-img"}
![Login](./images/NewImages/Login.jpg){:class="vertical-img"}
![Sign-up](./images/SignUp.jpg){:class="vertical-img"}
![Forgot password](./images/NewImages/ForgotPassword.jpg){:class="vertical-img"}

Upon login, we have the dashboard for our application, where they can access and
choose from various functionalities.

![Dashboard](./images/NewImages/Dashboard.jpg){:class="vertical-img"}
![Dashboard horizontal](./images/NewImages/DashboardHorizontal.jpg)

By clicking on the Search icon, users can access the search functionality,
which allows them to search for other users as well as courses.

![Search](./images/NewImages/Search.jpg){:class="vertical-img"}
![Search horizontal](./images/NewImages/SearchHorizontal.jpg){:class="vertical-img"}

The "Search for Courses" functionality is integrated with a vast database of
over 3000 data instances, providing information about ANU courses.

From the search results, users have the option to view the details of the
courses and enrol themselves in the desired courses.

![Search for Courses](./images/NewImages/SearchCourses.jpg){:class="vertical-img"}
![Course details](./images/NewImages/CourseDetails.jpg){:class="vertical-img"}

Meanwhile, the "Search for Users" feature is connected to the Firebase
`RegisteredUsers` collection and seamlessly integrated with other components
of the app, including the chat messaging system.

The user may search for users by any of the following attributes:
1. First name
2. Last name
3. Phone number
4. Email address

By clicking one of the search results, the user can view others' details and
click on the messaging icon beside their name to start a direct messaging
conversation with them.

![Search for Users](./images/NewImages/SearchUsers.jpg){:class="vertical-img"}
![User details](./images/NewImages/UserDetails.jpg){:class="vertical-img"}

By clicking on the **Your Profile** icon on the dashboard, a user can view
their own personal information with the courses in which they have enrolled.

![Your Profile](./images/NewImages/YourProfile.jpg){:class="vertical-img"}

Users have the ability with the details of their enrolled courses and withdraw
from them. To do so, they can navigate to the dashboard, select "Course Info,"
and choose the specific entry from the list of enrolled courses.

![Course info](./images/Course info.jpeg){:class="vertical-img"}
![Course withdrawal](./images/NewImages/CourseWithdrawal.jpg){:class="vertical-img"}

By clicking on the **Chat with Peers** icon, a user can access the functionality
of directly messaging with staff members and their peers.
The search for user function is also available for this feature.

![Messaging](./images/Messaging.jpeg){:class="vertical-img"}

Users have the option to block specific individuals, which prevents them
from sending or receiving messages from the blocked user.

![Peer2Peer1](./images/Peer2Peer1.jpeg){:class="vertical-img"}
![Peer2Peer2](./images/Peer2Peer2.jpeg){:class="vertical-img"}

In the user profile section, users can modify their privacy settings for direct
messaging. By enabling private mode, users can send and receive messages
exclusively from individuals who have at least one common enrolment with them.
![Restrict](./images/NewImages/Restrict.jpg) <br>

## Application UML

![Chat](./images/UMLDiagrams/Chat.jpeg) <br>
![Course](./images/UMLDiagrams/Course.jpeg) <br>
![LoginSystem](./images/UMLDiagrams/LoginSystem.jpeg) <br>
![Sender](./images/UMLDiagrams/Sender.jpeg) <br>
![RedBlackTree](./images/UMLDiagrams/RedBlackTree.jpeg) <br>
![RecyclerView](./images/UMLDiagrams/RecyclerView.jpeg) <br>

## Application Design and Decisions

**Design Patterns**

For the login system, the state design pattern is used. The benefit of using this design pattern is attributed to the fact that the behaviour of some actions is different when the user is logged in, as opposed to otherwise.

In the login package, LoginState is the interface implemented by two classes, LoggedInState and LoggedOutState. The main methods in this design involve the login() and logout() methods.

When there is no active login session, LoggedOutState is applicable. It is impossible to log out again. Therefore, logout() returns false and does not perform any further action. If the login is successful (i.e. login() is called), then login() saves the user's credentials into the SharedPreferences API, which enables the phone to remember to log in to the session. This provides convenience for users as login is not required every time when the app is launched.

When a user has logged in, LoggedInState is applicable. The method login() returns false and avoids double login. In the meantime, when logout() is invoked, the credentials saved in SharedPreferences API are cleared.

The LoginSystem class utilises the above classes and methods by acting as the medium between the frontend and the backend. Using the singleton design pattern, LoginSystem manages the modifications to the states and is used across different Activity classes.

**Search**

A linear search was implemented for the "Search for Users" functionality, whereas a Red-Black Tree data structure  is utilised for the "Search for Courses" functionality. The former is for flexibility (to choose the type of attribute as search criterion), while the latter is for efficiency to handle a large number of data entries.

**Red-Black Tree data structure for Prefix search**
Prefix search can be implemented efficiently if courses are sorted lexicographically. Thus we write out some needs for our backend datastructure:

* It internally stores items in a order (so we can quickly traverse in order)
* We can quickly find items 
* We can add/remove items

The most common datatypes for storing a collection of items rarely satisfy all three requirements. E.g. a hash table cannot store items in order, a sorted list is slow to add/remove items, a linked list is slow to find items, etc. 

A tree fits perfectly here, as it satisfies all three properties. Specifically, we chose a Red-Black Tree, as it is self balancing giving us performance guarantees and it satisfies all the requirements for implementing a prefix search. While Red-Black Trees have looser balancing requirements (leading to a slightly slower searching performance), they require fewer rotations on insertion / deletion, and thus are faster on insertions/deletions. For the sake of comparison suppose we have 1000 courses, a Red-Black Tree takes 1ms slower to search, while AVL trees are 1ms slower in insertion. We argue the user will notice a 1000*1ms longer startup time over a 1ms slower search time (over 1000 searches), which motivates the use of a Red Black Tree.  

Despite this, initialization time was still quite long (the tree is populated with over 3000 entries), which hindered the UI responsivenes. Thus we decide to load courses into the tree in batches, every few hundred milliseconds, on a background thread, ensuring the main thread, that is used for UI is always responsive. 

In the interest of code simplification we made the red black tree object as Tree-like as possible, and created a separate RedBlackTreeIterator class that implements an Iterator design pattern, allowing us to create a simple interface for the more complex tree traversal algorithm, while also giving us the flexibility to use different backend data structures / traversal algorithms in the future.
Finally we create another class TreeSearchEngine (which can work on any sorted tree), which takes a query string and searches for all strings starting with the query as its prefix. It does this by using the findLowerBound method of a tree, which returns the lowest element in the tree greater than or equal to the query.
Thus TreeSearchEngine uses these function calls to get an start object and an end object, and simply creates an iterator that keeps updating the start object to be its successor, until the start object is the end object, in which case it returns. 

We then wanted the red black tree iterator to be implemented as efficiently as possible. Naively getting the successor of each node would lead to log(N) complexity for each call to next() (where N is the number of nodes in the tree), leading to a total time complexity of O(N log N) for iterating over the whole tree. Instead, our successor function 'follows the edges of the tree', leading to a total complexity of O(N) (as there are N-1 edges in the tree) or O(1) amortised complexity for each call to next().

![RBTree](./images/RBTree.png) <br>

We also implement red black tree deletion, also in O(log n). This is utilised by the Admin who can remove courses for all students. The admin user has the credentials : Username - admin@gmail.com, Password - adminadmin 

![Deletion](./images/Deletion.jpeg) <br>

**Grammar(s)/Tokenizer and Parsers for Constrained search**

Production Rules:

    <search_term> ::= "first_name" | "last_name" | "course_enrolled"
    <search_value> ::= <string_literal>
    <string_literal> ::= "'" <alphanumeric_string> "'"
    <alphanumeric_string> ::= <letter> | <digit> | <alphanumeric_string> <letter> | <alphanumeric_string> <digit>
    <letter> ::= "a" | "b" | ... | "z" | "A" | "B" | ... | "Z"
    <digit> ::= "0" | "1" | ... | "9"

In this grammar, <search_query> is the main rule, which is composed of a <search_term> followed by a <search_value>. The <search_term> specifies the search criterion, which can be "first_name", "last_name", or "course_enrolled". The <search_value> is a string literal enclosed in single quotes, which can be any alphanumeric string.

To parse the user input using this grammar, a tokenizer is used to break up the input into tokens and a parser is then used to analyze the tokens' structure according to the grammar rules. 

This design for search brings several benefits to the application such as:

- By using a formal grammar, there is the flexibility to define a wide range of search queries and criteria. 
- The tokenizer and parser ensure that the user input follows a specific structure defined by the grammar. This helps to validate the input and prevent invalid queries from being executed. 
- The formal grammar provides a clear and consistent syntax for constructing search queries. Users can follow a predefined pattern to input their search criteria, enhancing usability and reducing ambiguity.
- The use of a tokenizer and parser allows for a clear separation of concerns between input parsing and actual query execution, which helps in maintaining code clarity and modularity.

By combining sorting and filtering, the search function enhances the user's ability to find and navigate through large sets of data efficiently. It enables them to organize the results according to their preferences and quickly identify the most relevant or desired items. This sorting and filtering capability greatly enhances the usability and effectiveness of the search function.

![SearchFilter1](./images/SearchFilter1.jpeg) <br>
![SearchFilter2](./images/SearchFilter2.jpeg) <br>

**Peer to Peer Messaging**

The p2p messaging system is designed using the observer design pattern and model-view-controller(MVC) architecture. Here “Sender” acts as the “model” since it contains all the logic for our p2p functionality such as sending messages, blocking and unblocking users. The “ConversationActivity.java” acts as the view as it contains the UI that the user interacts with and “FirebaseController” as the controller since it implements the firebase listeners that update the UI with the latest changes such as receiving a new message.

Whenever a user signs up in our app, their info is stored in a firebase document collection called “RegisteredUsers”, where each entry is automatically assigned a unique id that we use as the user id(senderId/receiverId). For simulating a direct messaging functionality, we maintain a document collection called “AllChats”, where a message is stored with three attributes namely senderId, receiverId, the message body and the time when it was sent. To keep things simpler, we have decided not to encrypt the stored messages. Firebase firestore facilitates real-time updates for data changes, which means that any updates to the chat between two users can be immediately propagated. Being a NoSQL document-oriented database, it is also easier to use and integrate.

For the UI, we use a recycler view because it is best suited for a chat messaging use case as it provides the feature of smooth scrolling, is highly customizable and uses less memory due to the limited number of view holders present at a single time. We have designed the UI to have a different appearance for chat messages to differentiate between senders and receiver’s messages on the messaging UI.
Our custom chat adapter takes in a list of “chat”, our custom class, which contains attributes like senderId, receiverId, message content and the time it was sent. These attributes help us to assign different view holders to the chat in the CustomChatAdapter depending on whether the current user has sent that message or has received it instead. The firebase controller class initialises this chat adapter on creation and is responsible for updating it whenever a message is sent or received, thereby acting as the controller in MVC design.

In the RegisteredUsers document collection stored in Firebase, a label called "restrictionEnabled" is added to each user. This label indicates whether the user has enabled the restriction feature.
When a user navigates to the conversationActivity, asynchronous checks are performed on separate threads to verify the following three conditions:
- Whether the sender has enabled the restriction feature.
- Whether the receiver has enabled the restriction feature.
- Whether the sender and receiver have any common enrollments. <br>

Based on the results of these checks, the sender will be either able or unable to send the message to the receiver.

Even though our current implementation only allows for one-to-one direct messaging between users, we have decided to use the observer design to keep our app flexible and easily extensible for further features such as group chats or a scenario in which a user might want to send the same message to multiple people at once.

**Others**

The app caters to different regional variations of English, namely Australian English, British English, and American English. This ensures that users can select the language style that they are most comfortable with or that aligns with their preferences.

The app's support for light and dark mode gives users the option to switch between two different visual themes.

## Testing Summary
The testing approach for the MyEduApp includes both unit tests and integration tests to ensure the proper functioning of individual packages and the app as a whole.
For instance in case of the login system package, the unit tests focus on each individual class within the package. Four test classes are created, corresponding to the four classes in the login package. Mockito is utilised in the JUnit4 tests to simulate the use of the Firebase connection and the Android app context, eliminating the need to interact with actual external components like a Firebase project. For example, a HashMap is created to mimic the behavior of the SharedPreferences API in Android, which is used to save users' credentials in the LoggedInStateTest class.
The purpose of these unit tests is two-fold. Firstly, they aim to ensure that every method within each class functions as expected, verifying the correctness of the implementation. Secondly, they check if the states in the state design pattern integrate well with the LoginSystem class, validating the overall behavior and interaction of the components.
We also perform Tree unit tests. As there are many possible Red Black Trees for a set of given values, we automatically test the constraints (black height is the same, no two red nodes in a row, root is black), and ensure that these constraints hold regardless of insertion/deletion order. We also print out the tree visually (shown below) to confirm everything is working, though we do not rely on this unit test as it is not automatic.
The LoginSystemTest class specifically includes both valid and invalid cases for the login() and logout() methods to achieve statement completeness. This means that different scenarios are tested, covering successful logins with correct credentials and unsuccessful logins with various types of invalid credentials (e.g., empty email address, empty password, valid email address with an incorrect password). By including these cases, the test coverage is comprehensive, ensuring that the login system is thoroughly tested.
In addition to unit tests, integration tests are conducted using Espresso to validate the functioning of the entire app. For the login system, these tests focus on verifying that logins are successful with correct credentials and unsuccessful with incorrect ones. Moreover, the integration tests also ensure that all elements that display in portrait view are also properly shown in horizontal view. This helps identify and prevent any mistakes or missing elements in the res/layout-land configuration files that could result in certain text or buttons being absent in the horizontal view.

![Testing1](./images/Testing1.jpeg) <br>
![Testing2](./images/Testing2.jpeg) <br>
![Espresso test](./images/Espresso test.jpg) <br>
## Implemented Features
| Feature                              | Difficulty | Description                                                                                     | Main contributor(s) |
|--------------------------------------|------------|-------------------------------------------------------------------------------------------------|---------------------|
| Basic feature 1 (Login)              | Easy       | Log in to the app (Sign up for new user)                                                        | Divyam, Alvin       |
| Basic feature 2 (Data file)          | Easy       | Data file with 2500 valid data instances, simulating a data stream                              | Frank               |
| Basic feature 3 (Visualise)          | Medium     | Load and visualise data                                                                         | Everyone            |
| Basic feature 4 (Search feature)     | Medium     | Search for information with tokeniser and parser                                                | Pratham             |
| General feature 1 [UI-Layout]        | Easy       | Portrait and landscape layout variants for the UI, including support for different screen sizes | Alvin               |
| General feature 2 [UI-Test]          | Hard       | Espresso integration tests for UI                                                               | Alvin               |
| General feature 3 [Data-Deletion]    | Hard       | Deletion method of a Red-Black Tree                                                             | Cormac              |
| General feature 4 [P2P-DM]           | Hard       | Ability to message each other directly in private                                               | Divyam              |
| General feature 5 [P2P-Block]        | Medium     | Ability to block others from messaging the user                                                 | Divyam              |
| General feature 5 [P2P-Restriction]  | Hard       | Ability to restrict who can message them based on some association                              | Divyam              |
| General feature 6 [FB-Auth]          | Easy       | Firebase for user authentication/authorisation                                                  | Divyam              |
| General feature 7 [FB-Persist]       | Medium     | Data persistence with Firebase                                                                  | Frank               |
| General feature 8 [Search-Invalid]   | Medium     | The search of the app handles partially valid and invalid search queries                        | Pratham             |
| General feature 9 [Search-Filter]    | Easy       | The search function sorts and filters a list of items that are returned from the search         | Pratham             |
| General feature 10 [Interact-Follow] | Medium     | Ability to ‘follow’ a course or any specific items                                              | Alvin               |

## Conclusion
The possibilities for the content and features of the MyEduApp were vast and open-ended. We had the freedom to explore various aspects of learning systems, including data structures, tokenizer/parser, data persistence, design patterns, software testing, and more. By reflecting on the overall design and software engineering process, we looked to manifest our knowledge and skills gained throughout the course and create an educational app that stands out in terms of functionality and user experience.
In the future, as more time is allocated for the development of the MyEduApp, there are several ways in which its functionalities can be enhanced and improved. One area of focus could be the refinement and expansion of the existing features. For example, the app can benefit from incorporating personalized learning experiences. By leveraging user data and preferences, the app can offer tailored recommendations for courses, resources, and study materials. Implementing machine learning algorithms and data analytics techniques can help analyze user behavior and patterns to provide personalised suggestions that cater to individual learning needs and goals.
Another aspect that can be enhanced in the future is the user interface and user experience. Conducting user research, usability testing, and gathering feedback from users can provide valuable insights into areas that can be improved. Based on this feedback, the app's interface can be refined to be more intuitive, visually appealing, and responsive across different devices and screen sizes.
Expanding the app's content library is also crucial for future improvements. This can involve collaborating with educational institutions, subject matter experts, and content creators to continuously add new courses, lectures, quizzes, and interactive learning materials. By diversifying the content, the app can cater to a broader range of subjects and topics, ensuring that users have access to a comprehensive educational resource.
In summary, with more time and resources, the MyEduApp can be enhanced in several ways. By refining existing features, incorporating personalised learning experiences, improving the user interface, expanding the content library, and optimizing performance, the app can evolve into a comprehensive and indispensable tool for remote learning.
In conclusion, the My Educational App is a project that combines the realms of education and technology, aiming to redefine remote learning for students. It serves as a platform for us to showcase our understanding of software construction principles while providing a valuable tool for learners seeking a comprehensive and engaging educational experience.

## Team Meetings

- [Team Meeting 1](./meeting1.md)
- [Team Meeting 2](./meeting2.md)
- [Team Meeting 3](./meeting3.md)
- [Team Meeting 4](./meeting4.md)
- [Team Meeting 5](./meeting5.md)
