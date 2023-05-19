# Group 2

## Team Meeting 5 - Week 11 - 18/05/2023
**Lead/scribe:** Alvin Tang

## Meeting Minutes

### Major Issues in the Code Integration

Though we have all of our code combined in the `SearchIntegration` branch,
a few aspects of our work didn't seem to integrate well with these issues:
- `User` and `Course` in the data package were not used in any other packages.
  Instead, we, for example, directly used Strings in the search engine and
  red-black tree.
- The two parts of the search functionality are separated. Tokeniser and
  parser are used for managing the inputs into the query input yet they were
  not involved in the search engine.
- Meanwhile, the `MyDataModel` class in the parser package duplicates with the
  `User` class in the `data` package. The two classes seems to serve the same
  purpose.
- The top priority prior to this meeting is to get Firebase working well with
  all parts of the app project.

#### Response for Better Integration

A review of all packages and classes in the projects helped with better
integration while having all these methods visualised for the user interface
frontend facilitates finalisation of the final product.

#### Refactoring of Code

- Some names in Java classes and XML files are refactored to follow
  the conventions:
  - `android:id` in `res/layout` XML: lower-case with underscores.
  - Java package names: lower-case with no underscores/hyphens.
  - Java class variable names: camelCase.
- Avoid hardcoding attributes
  - Using `res/strings.xml`, `res/dimens.xml` and `res/colors.xml`.
- For the parser, `phone_number`, `email_address` replaces `course_enrolled` so
  that it is consistent with other parts of the program.
- Javadocs comments as well as the `Node` and `Tree` interfaces to better
  organise the hierarchy for the red-black tree package.

### Features

- UI frontend for search functionality finalised.
- Delete button in "Search for Courses" (red-black tree deletion) is now
  designed to be shown for the administrator, currently _admin@gmail.com_.
  It's like providing the administrator but not ordinary users a way to remove
  accounts during system maintenance.

## Features implemented so far

These are the features completed prior to this meeting.
For the final list of features, refer to the design report.

| Feature         | Difficulty | Description                                      | Main contributor(s) |
|-----------------|------------|--------------------------------------------------|---------------------|
| Basic feature 1 | Easy       | Log in                                           | Divyam, Alvin       |
| Basic feature 2 | Easy       | 2500 valid data instances                        | Frank               |
| Basic feature 3 | Medium     | Load and visualise data                          | Everyone            |
| Basic feature 4 | Medium     | Search for information with tokeniser and parser | Pratham             |
| [UI-Layout]     | Easy       | portrait and landscape layout variants           | Alvin               |
| [UI-Test]       | Hard       | Espresso integration tests                       | Alvin               |
| [Data-Deletion] | Hard       | Red-black tree                                   | Cormac              |
| [P2P-DM]        | Hard       | message each other directly in private           | Divyam              |
| [P2P-Block]     | Medium     | Block others from messaging the user             | Divyam              |
| [FB-Auth]       | Easy       | Firebase for user authentication                 | Divyam              |
| [FB-Persist]    | Medium     | Data persistence with Firebase                   | Frank               |

## Meeting Tasks

We completed the following tasks in the 5-hour meeting.
1. Resolve the crashing issue in `SearchCourseActivity`
2. Optimise the efficiency to load data from the JSON database 
3. Final check of the app and the code to ensure minimise the risk of crashing
4. Completion of the design report
5. Recording of the video
6. Bundle the app as an APK

## To-do List

1. Individual reflection on Wattle
2. Refinement of the design report
3. Edit and upload the video to the repository before 19 May (Fri)
4. Present the project during the lecture on 22 May (Mon)
