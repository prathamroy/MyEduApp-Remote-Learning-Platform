# Group 2

## Team Meeting 4 - Week 10 - 10/05/2023
**Lead/scribe:** Alvin Tang

## Meeting Minutes

### Progress Update
1. Frank: 2500 data instances extracted from Firebase and ready to be uploaded.
2. Divyam: P2P messaging block feature implemented.
3. Cormac: Red-black tree deletion done.
4. Pratham: Tokeniser and parser done.
5. Alvin: UI Espresso tests and unit tests for the login system completed.

### Tasks Completed during the Meeting
- Merged `Firebase`, `SearchEngine` and `search_tokenizer_parser` branches
  into `SearchIntegration`. From now on, we work on `SearchIntegration` until
  the entire app is ready to be merged into `main`.
- The surprise feature has now been announced.
- There are currently search engine with red-black tree and another search
  UI with linear search and parser. In order to integrate the two, we have
  `SearchUserActivity` and `SearchCourseActivity` diverging from
  `SearchActivity`.
- Organised some classes into packages for better structuring.
- Explanation of `MyDataModel` in the `parser` package.

### To-do List
- Frank: helper methods in the `data` package for the search engine by Cormac.
  The method shall retrieve the course codes and names from Firestore.
- Alvin: resolve the weird and irrelevant "Firebase API is null" runtime
  exceptions.
- Pratham: start the draft for the design report.
