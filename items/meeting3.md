# Group 2

## Team Meeting 3 - Week 9 - 04/05/2023
**Absent:** None
<br>
**Lead/scribe:** Cormac Kikkert

## Meeting Minutes

### Progress Update
- Tasks done by Frank:
  - Created the `Course`, `User` and `Class` classes in the Firebase
    branch. The methods named `getCourse`, `getUser` and `getClass` can be used as
    helpers.
- Stuff completed by Alvin:
  - Completed state and singleton design pattern for the login system with unit
    tests.
    - Turns out that in addition to the state design pattern, the login system
      also have to be singleton to ensure consistent usage across Activity
      classes.
    - Draft of UML diagram for Android Activity classes and the login system.
    - Horizontal view support for `MainActivity`, `LoginActivity`,
      `SignUpActivity` and `DashboardActivity`.
- Tasks by Cormac:
  - Red-black tree and search engine completed.
- Contribution by Pratham:
  - Formal grammar, tokeniser and parser designed.
- Progress by Divyam:
  - Peer-to-peer messaging system.
    - The data on Firebase are not encrypted but they do the job.

### Discussions in the Meeting
- Updating each other's progress (see above).
- Merging the `P2P_DM` and `Login_State_Pattern` branches into `main` and
  resolving the code conflicts.
- We currently have two separate Firebase projects, one for login authentication
  and another for Firestore collections. To have both components applied in
  the app at the same time, we have to combine them.
  - A single API key is required to establish connection with Firebase.

### To-do List
- Implement the formal grammar and tokeniser in the search functionality.
- Fix a few bugs in P2P and manage the horizontal view layout for
  `ConversationActivity` and `DirectMessagingActivity`.
- Expand the UI frontend with Activity classes for other features.
