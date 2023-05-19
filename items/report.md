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
  - Basic feature 4 (The search functionality for information on our app), [Search-Invalid], [Search-Filter] -
    The search functionality makes use of a tokenizer and parser with a formal grammar of our own creation.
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

As per the assignment specifications and the clarifications thereof, two accounts
have been set up as follows.
- Username: `comp2100@anu.edu.au`. Password: `comp2100`.
- Username: `comp6442@anu.edu.au`. Password: `comp6442`.

A user may also sign up for a new account. Note that an ANU email address or a
Gmail address is required. The user may input their Australian mobile phone
number in either the international format (starting with +61 4) or the national
format (beginning with 04). To ensure security, the app requires passwords to
be at least 8 characters long. 

<p style="text-align: center;">
  <img src="./images/App/MainActivity.jpg" alt="Splash screen" width="18%">
  <img src="./images/App/Welcome.jpg" alt="Welcome" width="18%">
  <img src="./images/App/Login.jpg" alt="Login" width="18%">
  <img src="./images/App/SignUp.jpg" alt="Sign-up" width="18%">
  <img src="./images/App/ForgotPassword.jpg" alt="Forgot password" width="18%">
</p>

<p style="text-align: center;">
  <img src="./images/App/LoginHorizontal.jpg" alt="Login in horizontal view" width="45%">
  <img src="./images/App/SignUpHorizontal.jpg" alt="Sign-up in horizontal view" width="45%">
</p>

Upon login, we have the dashboard for our application, where they can access and
choose from various functionalities.

<p style="text-align: center;">
  <img src="./images/App/Dashboard.jpg" alt="Dashboard" width="18%">
  <img src="./images/App/DashboardHorizontal.jpg" alt="Dashboard horizontal" width="64%">
</p>

By clicking on the Search icon, users can access the search functionality,
which allows them to search for other users as well as courses.

<p style="text-align: center;">
  <img src="./images/App/Search.jpg" alt="Search" width="18%">
  <img src="./images/App/SearchHorizontal.jpg" alt="Search horizontal" width="64%">
</p>

The "Search for Courses" functionality is integrated with a vast database of
over 3000 data instances, providing information about ANU courses.

From the search results, users have the option to view the details of the
courses and enrol themselves in the desired courses.

<p style="text-align: center;">
  <img src="./images/App/SearchCourses.jpg" alt="Search for Courses" width="18%">
  <img src="./images/App/CourseDetails.jpg" alt="Course details" width="18%">
</p>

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

<p style="text-align: center;">
  <img src="./images/App/SearchUsers.jpg" alt="Search for Users" width="18%">
  <img src="./images/App/UserDetails.jpg" alt="User details" width="18%">
</p>

By clicking on the **Your Profile** icon on the dashboard, a user can view
their own personal information with the courses in which they have enrolled.

<p style="text-align: center;">
  <img src="./images/App/YourProfile.jpg" alt="Your Profile" width="18%">
</p>

Users have the ability with the details of their enrolled courses and withdraw
from them. To do so, they can navigate to the dashboard, select "Course Info,"
and choose the specific entry from the list of enrolled courses.

<p style="text-align: center;">
  <img src="./images/App/CourseInfo.jpg" alt="Course info" width="18%">
  <img src="./images/App/CourseWithdrawal.jpg" alt="Course withdrawal" width="18%">
</p>

By clicking on the **Chat with Peers** icon, a user can access the functionality
of directly messaging with staff members and their peers.
The search for user function is also available for this feature.

<p style="text-align: center;">
  <img src="./images/App/Messaging.jpg" alt="Messaging" width="18%">
</p>

Users have the option to block specific individuals, which prevents them
from sending or receiving messages from the blocked user.

<p style="text-align: center;">
  <img src="./images/App/Peer2Peer1.jpg" alt="Peer2Peer1" width="18%">
  <img src="./images/App/Peer2Peer2.jpg" alt="Peer2Peer2" width="64%">
</p>

On **Your Profile** page, users can modify their privacy settings for direct
messaging. By enabling private mode, users can send and receive messages
exclusively from individuals who have at least one common enrolment with them.

<p style="text-align: center;">
  <img src="./images/App/Restrict.jpg" alt="Restrict" width="18%">
</p>

## Application UML

The following UML diagrams presents the structures and hierarchies amongst
classes and methods.

The `Chat` object is implemented to be `Comparable` for the purpose of ordering
messages in the `ConversationActivity`. The comparing factor used is the
timestamp indicating the time when the message was sent.

![Chat](./images/UMLDiagrams/Chat.jpeg)

The management of registered users and courses is handled by the `data` package.
Both the `User` and `Course` classes are implemented as `Serializable`, allowing
them to be transported through `Intent` calls.

![Course](./images/UMLDiagrams/Course.jpeg)

The code for the login system is organised in the `login` package. With the
state design pattern `LoggedInState` and `LoggedOutState` implements the
`LoginState` interface. The singleton class `LoginSystem` utilises them.

![LoginSystem](./images/UMLDiagrams/LoginSystem.jpeg)

As an application of the observer design pattern, the `Sender` class used for
the peer-to-peer message feature implements the `Subject` interface.

![Sender](./images/UMLDiagrams/Sender.jpeg)

The classes related to the red-black tree application have a well-defined hierarchy.
The `Tree` and `Node` interfaces are implemented by the `RedBlackTree` and `TreeNode` classes
respectively. The `RedBlackTreeNode` class further implements the `TreeNode` interface.

In the case of the search engine, the `CourseSearchEngine` singleton extends the
`TreeSearchEngine` class, which implements the `SearchEngine` interface.

Additionally, the `iterator` package contains a class that utilises the
iterator design pattern.

![RedBlackTree](./images/UMLDiagrams/RedBlackTree.jpeg)

The `p2p` package contains methods for the peer-to-peer messaging system.
This is an application of the model-view-controller design pattern.

![RecyclerView](./images/UMLDiagrams/RecyclerView.jpeg)

## Application Design and Decisions

### Design Patterns

#### Login System

In the login system, the state design pattern is utilised. The benefit of using
this design pattern is attributed to the fact that the behaviour of some actions
is different when the user is logged in, as opposed to otherwise.

In the `login` package, `LoginState` is the interface implemented by two classes:
`LoggedInState` and `LoggedOutState`. The main methods in this design involve the
`login()` and `logout()` methods.

When there is no active login session, `LoggedOutState` is applicable. It is
impossible to log out again. Therefore, `logout()` returns `false` and does not
perform any further action. If the login is successful (i.e. `login()` is called),
then `login()` saves the user's credentials into the SharedPreferences API, which
enables the phone to remember to log in to the session. This provides convenience
for users as login is not required every time when the app is launched.

When a user has logged in, LoggedInState is applicable. The method `login()`
returns `false` and avoids double login. In the meantime, when `logout()` is invoked,
the credentials saved in the SharedPreferences API are cleared.

The `LoginSystem` class utilises the above classes and methods by acting as the
medium between the frontend and the backend. Using the singleton design pattern,
`LoginSystem` manages the modifications to the states and is used across different
`Activity` classes.

#### Search

A linear search was implemented for the "Search for Users" functionality,
allowing flexibility in choosing the search criterion. On the other hand,
a red-black tree data structure is utilised for the "Search for Courses"
functionality, providing efficiency in handling a large number of data entries.

Efficient prefix search can be achieved by sorting courses lexicographically.
Thus, we identified the following needs for our backend data structure:
- It should internally store items in order to facilitate quick traversal.
- Items should be quickly searchable.
- Items should be easily added or removed.

Most common data types for storing collections of items do not satisfy all
three requirements. For example, a hash table cannot store items in order, a
sorted list is slow when it comes to adding or removing items, and a linked list
is slow when searching for items.

A tree is the perfect fit in this scenario as it satisfies all three properties.
Specifically, we chose a red-black tree as it is self-balancing, providing
performance guarantees, and meeting the requirements for implementing a prefix
search. Although red-black trees have looser balancing requirements, resulting
in slightly slower search performance, they require fewer rotations during
insertion and deletion, making them faster in those operations. To put it into
perspective, if we have 1000 courses, a red-black tree might take 1ms longer to
search, while AVL trees might be 1ms slower in insertion. Considering the
startup time for a user, the impact of a 1000*1ms longer startup time outweighs
a 1ms slower search time (over 1000 searches), which justifies the use of a
red-black tree.

However, the initialisation time was still quite long, considering the tree is
populated with over 3000 entries, which affected the UI responsiveness. To
address this, we decided to load courses into the tree in batches, with a delay
of a few hundred milliseconds, on a background thread. This ensures that the
main thread, responsible for the UI, remains responsive.

In the interest of code simplification, we designed the red-black tree object
to resemble a tree-like structure as much as possible. We also created a
separate class, `RedBlackTreeIterator`, that implements the iterator design pattern.
This approach allows us to create a simple interface for the complex tree traversal
algorithm and provides flexibility to use different backend data structures or
traversal algorithms in the future.

Additionally, we developed another class called `TreeSearchEngine`, which can work
with any sorted tree. It takes a query string and searches for all strings starting
with the query as a prefix. It achieves this by utilising the `findLowerBound` method
of the tree, which returns the lowest element in the tree that is greater than or
equal to the query. The `TreeSearchEngine` uses these function calls to obtain a start
object and an end object, and then creates an iterator that continuously updates
the start object to its successor until the start object becomes the end object,
at which point it returns.

To ensure efficiency, we aimed to implement the red-black tree iterator as
optimally as possible. Naively obtaining the successor of each node would result
in a logarithmic complexity of O(log N) for each call to `next()` (where N is the
number of nodes in the tree), leading to a total time complexity of O(N log N)
for iterating over the entire tree. Instead, our successor function "follows
the edges of the tree," resulting in a total complexity of O(N) (as there are
N-1 edges in the tree) or amortised O(1) complexity for each call to `next()`.

![RBTree](./images/Tree/RBTree.png)

We also implemented red black tree deletion, also in O(log n). This is a feature
utilised by the system administrator who can remove courses from the database.

The admin user has the credentials:
- Username - `admin@gmail.com`
- Password - `adminadmin`

Logging in with this account, delete buttons are displayed in the "Search for
Courses" page.

<p style="text-align: center;">
  <img src="./images/App/TreeDeletion.jpg" alt="Red-black tree deletion" width="18%">
</p>

#### Grammar(s)/Tokeniser and Parsers for Constrained Search

A formal grammar is designed for searching functionality to ensure that the
search queries are in the valid format with the use of a tokeniser and a parser.

The production rules are as follows.

    <search_term> ::= "first_name" | "last_name" | "phone_number" | "email_address"
    <search_value> ::= <string_literal>
    <string_literal> ::= "'" <alphanumeric_string> "'"
    <alphanumeric_string> ::= <letter> | <digit> | <alphanumeric_string> <letter> | <alphanumeric_string> <digit>
    <letter> ::= "a" | "b" | ... | "z" | "A" | "B" | ... | "Z" | "@" | "."
    <digit> ::= "0" | "1" | ... | "9"

In this grammar, `<search_query>` is the main rule, which is composed of a
`<search_term>` followed by a `<search_value>`. The `<search_term>` specifies
the search criterion, which can be "`first_name`", "`last_name`", "`phone_number`"
or "`email_address`". The `<search_value>` is a string literal enclosed in
single quotes, which can be any alphanumeric string or special characters for
email addresses.

To parse user input using this grammar, a tokeniser is employed to break the
input into tokens, and then a parser is used to analyse the structure of these
tokens based on the grammar rules.

This design for search brings several benefits to the application:
- **Flexibility**: By utilising a formal grammar, a wide range of search queries and
  criteria can be defined, offering flexibility to accommodate various user needs.
- **Input Validation**: The tokeniser and parser ensure that user input adheres to 
  the specific structure defined by the grammar. This helps validate the input and
  prevents the execution of invalid queries.
- **Consistent Syntax**: The formal grammar provides a clear and consistent syntax
  for constructing search queries. Users can follow a predefined pattern to input
  their search criteria, enhancing usability and reducing ambiguity.
- **Separation of Concerns**: The use of a tokeniser and parser allows for a clear
  separation of responsibilities between input parsing and actual query execution. 
  This promotes code clarity and modularity, making it easier to maintain and
  enhance the codebase.
- **Sorting and Filtering**: By combining sorting and filtering, the search
  function empowers users to efficiently navigate and explore large datasets. 
  It enables them to organise the results according to their preferences and
  quickly identify the most relevant or desired items. This sorting and filtering
  capability significantly enhances the usability and effectiveness of the search function.

Additionally, as an additional feature to maximise app usability, the keyboard layout
automatically adjusts when the search factor changes. This ensures that the keyboard layout
aligns with the type of attribute being searched, further improving the user experience

<p style="text-align: center;">
  <img src="./images/App/SearchFilter1.jpg" alt="Search for users by first name" width="18%">
  <img src="./images/App/SearchFilter2.jpg" alt="Search for users by last name" width="18%">
</p>

#### Peer to Peer Messaging

The peer-to-peer messaging system in our application is designed using the
observer design pattern and follows the model-view-controller (MVC) architecture.
Here's how each component fits into the design:

1. `Sender` (Model): Contains the logic for sending messages, blocking/unblocking
   users, and other functionality related to peer-to-peer communication.
2. `ConversationActivity` (View): Represents the frontend that the user interacts
   with when engaging in a conversation. It displays the chat messages and
   provides the necessary controls for sending messages and managing conversations.
3. `FirebaseController` (Controller): Implements Firebase listeners that update
   the UI with the latest changes, such as receiving new messages. It connects
   the view component (ConversationActivity) with the model class (Sender) by
   handling the communication between them.

When a user signs up in our app, their information is stored in a Firebase
document collection called `RegisteredUsers`. Each entry in this collection is
assigned a unique ID, which we use as the `senderId` and `receiverId` for
identifying users in our messaging system. For simulating direct messaging,
we maintain a document collection called `AllChats` where each message is stored
with attributes like `senderId`, `receiverId`, message content, and the time
it was sent.

Firebase Firestore is used as our database solution, offering real-time updates
for data changes. This allows for immediate propagation of chat updates between
users. We chose Firestore because it is a NoSQL document-oriented database,
providing ease of use and integration with our application.

For the user interface, we utilise a `RecyclerView` component. It is well-suited
for a chat messaging use case, offering smooth scrolling, customisation options,
and efficient memory management. We designed the UI to visually distinguish
between sender and receiver messages by applying different styles to them.

Our custom chat adapter takes a list of "chat" objects as input. These chat
objects contain attributes such as senderId, receiverId, message content, and
timestamp. The adapter assigns different view holders based on whether the current
user sent or received the message. The FirebaseController initialises this chat
adapter upon creation and updates it whenever a message is sent or received,
acting as the controller in the MVC design pattern.

To facilitate the P2P-Restrict feature, a `restrictionEnabled` label is added to
each user's document in the RegisteredUsers collection. This label indicates
whether the user has enabled the restriction feature. When a user navigates to
`ConversationActivity`, asynchronous checks are performed on separate threads
to verify three conditions:
1. Whether the sender has enabled the restriction feature.
2. Whether the receiver has enabled the restriction feature.
3. Whether the sender and receiver have any common enrolments.

Based on the results of these checks, the sender will either be able or unable
to send a message to the receiver.

Although our current implementation supports only one-to-one direct messaging,
we chose to use the observer design pattern to ensure flexibility and easy
extensibility for potential future features like group chats or sending the
same message to multiple recipients at once.

#### Other Features

The app caters to different regional variations of English, namely Australian
English, British English, and American English. This ensures that users can
select the language style that they are most comfortable with or that aligns
with their preferences.

<p style="text-align: center;">
  <img src="./images/App/YourProfile-AU.jpg" alt="Your Profile in Australian English" width="18%">
  <img src="./images/App/YourProfile-GB.jpg" alt="Your Profile in British English" width="18%">
  <img src="./images/App/YourProfile-US.jpg" alt="Your Profile in American English" width="18%">
</p>

This demonstrates the benefits of using `strings.xml` as the avoidance of
hardcoding strings directly in Activity classes or layout XML files significantly
increase the convenience to extend the project, such as adding translations to
text displayed on the frontend.

The app's support for light and dark mode gives users the option to switch
between two different visual themes. The use of `colors.xml` and `themes.xml`
makes it a lot easier to unify the colour schemes across the entire app.

<p style="text-align: center;">
<img src="./images/App/MainActivity.jpg" alt="MainActivity in light mode" width="18%">
<img src="./images/App/Login.jpg" alt="LoginActivity in dark mode" width="18%">
<img src="./images/App/MainActivityDark.jpg" alt="MainActivity in light mode" width="18%">
<img src="./images/App/LoginDark.jpg" alt="LoginActivity in dark mode" width="18%">
</p>

## Testing Summary

The testing approach for the MyEduApp includes both unit tests and integration
tests to ensure the proper functioning of individual packages and the app as a
whole. Here's how the testing is performed for the login system package and
overall app functionality:

- Login system unit tests:
  - The unit tests focus on testing each individual class within the `login` package.
  - Four test classes are created, corresponding to the four classes in the `login` package.
  - Mockito framework is utilized in the JUnit4 tests to simulate the use of
       the Firebase connection and the Android app context. This eliminates the
       need to interact with actual external components like the Firebase project.
  - For example, a `HashMap` is created to mimic the behaviour of the
       SharedPreferences API in Android, which is used to save users' credentials
       in the `LoggedInStateTest` class.
  - The purpose of these unit tests is twofold:
      - To ensure that every method within each class functions as expected,
        verifying the correctness of the implementation.
      - To check if the states in the state design pattern integrate well with
        the `LoginSystem` class, validating the overall behaviour and interaction
        of the components.

- Red-black tree unit tests:
  - Unit tests are also performed for the tree data structure (red-black tree).
  - Automatic tests are conducted to ensure that the constraints of a red-black
    tree are satisfied, such as the black height being the same, no two red
    nodes in a row, and the root being black.
  - Visual representation of the tree is printed out to visually confirm the
    correctness of the tree structure, although this is not relied upon as an
    automatic unit test.

- Espresso integration tests:
  - Integration tests are conducted using Espresso, a testing framework for
    Android, to validate the functioning of the entire app, including the
    login system.
  - These tests focus on verifying that logins are successful with correct
    credentials and unsuccessful with incorrect ones.
  - The integration tests also ensure that all elements that display in
    portrait view are also properly shown in horizontal view.
  - This helps identify and prevent any mistakes or missing elements in the
    `res/layout-land` configuration files that could result in certain text or
    buttons being absent in the horizontal view.

By combining unit tests for individual classes, tree tests for the red-black
tree data structure, and integration tests using Espresso for overall app
functionality, the MyEduApp aims to achieve comprehensive test coverage.
This helps ensure the proper functioning of each component and the app as a
whole, identifying and addressing any issues or bugs early in the development process.

The following is an overview of the unit tests created for the project,
showcasing the testing process in Android Studio.

<p style="text-align: center;">
  <img src="./images/AndroidStudio/UnitTests.jpg" alt="Unit tests in the project" width="40%">
  <img src="./images/AndroidStudio/UnitTests2.jpg" alt="Demonstration of test methods execution" width="50%">
</p>

Although the majority of tests passed in the following examples, we did
encounter some challenges during the testing phase.

For instance, while certain Espresso tests passed on some occasions, they failed
at other times. These issues arose due to variations in the credentials stored
on the phone. To address these inconsistencies, we implemented the `@Before`
setup method to ensure consistent phone settings at the start of each test.

<p style="text-align: center;">
  <img src="./images/AndroidStudio/EspressoTests.jpg" alt="Espresso tests">
</p>

## Implemented Features
| Feature                                  | Difficulty | Description                                                                                     | Main contributor(s) |
|------------------------------------------|------------|-------------------------------------------------------------------------------------------------|---------------------|
| Basic feature 1 (Login)                  | Easy       | Log in to the app and sign up for a new account                                                 | Divyam, Alvin       |
| Basic feature 2 (Data file)              | Easy       | Data file with 2500 valid data instances, simulating a data stream                              | Frank               |
| Basic feature 3 (Data visualisation)     | Medium     | Load and visualise data                                                                         | Everyone            |
| Basic feature 4 (Search feature)         | Medium     | Search for information with tokeniser and parser                                                | Pratham             |
| General feature 1 **[UI-Layout]**        | Easy       | Portrait and landscape layout variants for the UI, including support for different screen sizes | Alvin               |
| General feature 2 **[UI-Test]**          | Hard       | Espresso integration tests for UI                                                               | Alvin               |
| General feature 3 **[Data-Deletion]**    | Hard       | Deletion method in a red-black tree                                                             | Cormac              |
| General feature 4 **[P2P-DM]**           | Hard       | Ability to message each other directly in private                                               | Divyam              |
| General feature 5 **[P2P-Block]**        | Medium     | Ability to block others from messaging the user                                                 | Divyam              |
| General feature 5 **[P2P-Restriction]**  | Hard       | Ability to restrict who can message them based on some association                              | Divyam              |
| General feature 6 **[FB-Auth]**          | Easy       | Firebase for user authentication and authorisation                                              | Divyam              |
| General feature 7 **[FB-Persist]**       | Medium     | Data persistence with Firebase                                                                  | Frank               |
| General feature 8 **[Search-Invalid]**   | Medium     | The search of the app handles partially valid and invalid search queries                        | Pratham             |
| General feature 9 **[Search-Filter]**    | Easy       | The search function sorts and filters a list of items that are returned from the search         | Pratham             |
| General feature 10 **[Interact-Follow]** | Medium     | Ability to ‘follow’ a course or any specific items (i.e. course enrolment)                      | Alvin               |

## Conclusion

The possibilities for the content and features of MyEduApp were extensive and
open-ended. We had the freedom to explore various aspects of learning systems,
including data structures, tokeniser/parser, data persistence, design patterns,
software testing, and more. By reflecting on the overall design and software
engineering process, we aimed to demonstrate our knowledge and skills gained
throughout the course and create an educational app that stands out in terms of
functionality and user experience.

In the future, with more time allocated to the development of MyEduApp, there
are several ways in which its functionalities can be enhanced and improved. One
area of focus could be refining and expanding the existing features. For example,
the app could benefit from incorporating personalised learning experiences. By
leveraging user data and preferences, the app can offer tailored recommendations
for courses, resources, and study materials. Implementing machine learning
algorithms and data analytics techniques can help analyze user behavior and
patterns to provide personalised suggestions that cater to individual learning
needs and goals.

Another aspect that could be enhanced in the future is the user interface and
user experience. Conducting user research, usability testing, and gathering
feedback from users can provide valuable insights into areas that can be improved.
Based on this feedback, the app's interface can be refined to be more intuitive,
visually appealing, and responsive across different devices and screen sizes.

Expanding the app's content library is also crucial for future improvements.
This could involve collaborating with educational institutions, subject-matter
experts, and content creators to continuously add new courses, lectures, quizzes,
and interactive learning materials. By diversifying the content, the app can
cater to a broader range of subjects and topics, ensuring that users have access
to comprehensive educational resources.

With more time and resources, MyEduApp can be enhanced in several ways. By
refining existing features, incorporating personalised learning experiences,
improving the user interface, expanding the content library, and optimising
performance, the app can evolve into a comprehensive and indispensable tool for
remote learning.

In conclusion, My Educational App is a project that combines the realms of
education and technology, aiming to redefine remote learning for students. It
serves as a platform for us to showcase our understanding of software construction
principles while providing a valuable tool for learners seeking a comprehensive
and engaging educational experience.

## Team Meetings

During the project, we conducted five official meetings in addition to
collaborating in person to work on the project collectively.

The meeting minutes are available as follows.

- [Team Meeting 1](./meeting1.md)
- [Team Meeting 2](./meeting2.md)
- [Team Meeting 3](./meeting3.md)
- [Team Meeting 4](./meeting4.md)
- [Team Meeting 5](./meeting5.md)
