## Test Strategy for Travel Anywhere

### 1. Objective and Scope
The scope of testing includes:
 - Verification of the business logic using unit tests wherever possible.
 - End-to-end UI tests covering only the key user paths, both happy and unhappy paths, within hotel booking (including the booking list), location search on the map, and filtering.
 - Integration of the UI with the BE and of the UI with the API is verified separately and explicitly.

Out of scope: performance and security testing of the API (an external system), and the correctness of the data returned by Sabre.

### 2. Strategy
The test cases are divided into BE, UI, and integration tests. Each folder contains test scenarios grouped by the technique used to write them. Aditionaly hw1 folder contains manual test cases taht check basic integrations and UX of a frontend.