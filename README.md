# CS180 Team Project - Theater Booking System
**Group:** L21-Team-2  
**Course:** CS180-Gold

## Team Members
- Charles Chin
- Ishanvi Balajil
- Sneha Manjunath
- Srishti Shenoy
- Zishan Tahir Hyder

---

## Who submitted which part

- Phase 1: Charles C. submitted on Vocareum
- Phase 2: Charles C. submitted on Vocareum

---

## Project Overview

We decided to go with Option 2 in the Project Handout. Thus, this project implements a comprehensive theater booking system for Purdue's Loeb Playhouse. The system supports event management, seat reservation, pricing, user authentication, and persistence across application restarts among other features.

---

## Compilation and Testing

## Running Tests

### **In Visual Studio Code**

1. **Install Extension:**
   - Install the "Test Runner for Java" extension (by Microsoft) from the VS Code marketplace
   - Or use the "Extension Pack for Java" which includes test support

2. **Running Tests:**
   - Open the test file you want to run (e.g., `test/DatabaseTests.java`)
   - You should see a "Run Test" or play icon above the class declaration or individual `@Test` methods
   - Click the icon to run the test(s)

3. **Run All Tests:**
   - Open the **Testing** panel (left sidebar, test icon)
   - Right-click the project root or `test/` folder
   - Select "Run Tests"
   - Results will appear in the Test Explorer panel

4. **View Results:**
   - Passed tests show with a green checkmark ✔
   - Failed tests show with a red X ✘
   - Click on a failed test to see the error details

### **In IntelliJ IDEA**

1. **Running a Single Test Class:**
   - Right-click on a test file (e.g., `DatabaseTests.java`)
   - Select **Run 'DatabaseTests'** (or press `Ctrl+Shift+F10` on Windows/Linux, `Cmd+Shift+R` on macOS)

2. **Running a Single Test Method:**
   - Right-click on a specific `@Test` method
   - Select **Run 'testDatabaseBookSeats()'** (method name will vary)
   - Or click the green play icon next to the method name

3. **Run All Tests in Project:**
   - Right-click on the `test/` folder
   - Select **Run Tests in 'test'** (or press `Ctrl+Shift+F10`)

4. **Run All Tests:**
   - Navigate to **Run** → **Run...** in the menu
   - Select "All Tests" from the configuration menu
   - Or use the keyboard shortcut shown

5. **View Results:**
   - Results appear in the **Run** panel at the bottom of the screen
   - Green bars indicate passing tests
   - Red bars indicate failing tests
   - Click on a failed test to jump to the assertion that failed
   - See the stack trace in the bottom panel

6. **Test Explorer:**
   - Open the **Run** tool window to see a hierarchical view of all tests
   - Expand/collapse test classes to see individual test methods
   - Right-click any test node to run just that test

### **Command Line (Alternative)**

If you prefer to run tests from the terminal:

```bash
# Compile source code
find src -name "*.java" | xargs javac -d target/classes -cp src

# Compile tests
javac -d target/test-classes -cp "target/classes:lib/*" test/*.java

# Run all tests
java -jar lib/junit-platform-console-standalone-1.10.1.jar \
  --classpath target/test-classes:target/classes \
  --scan-classpath
```

### **Current Test Status**

- **Total Tests:** 131

See test failure details in your IDE or console output for specific issues to address.

---

## Manual IO Testing Guide

### **Startup**

**Terminal 1 - Start Server:**
```bash
javac -d bin src/**/*.java
java -cp bin server.Server
```

**Expected Output:**
```
[SERVER] Database loaded.
[SERVER] Started on port 5555
```

**Terminal 2 - Start Client:**
```bash
java -cp bin client.Client
```

**Expected Output:**
```
[CLIENT] Connecting to server at localhost:5555...
[CLIENT] Connected.
Type commands to send to server. Type EXIT to quit.

>
```

---

### **Working Commands**

All commands below have been tested and confirmed to work:

#### **1. GET_SHOWS** - List shows in database
```
> GET_SHOWS
[SERVER] SHOWS 0
```

#### **2. REGISTER** - Create user account  
```
> REGISTER testuser password123
[SERVER] SUCCESSFULLY REGISTERED USER
```

#### **3. LOGIN** - Authenticate user
```
> LOGIN testuser password123
[SERVER] LOGIN_SUCCESS TOKEN=<token-uuid>
```

#### **4. ADMIN_CREATE_SHOW** - Admin: Create a new show
```
> ADMIN_CREATE_SHOW Hamlet 2025-12-01 19:00 1
[SERVER] SHOW CREATED SUCCESSFULLY
```

#### **5. EXIT** - Close connection
```
> EXIT
[CLIENT] Closing connection...
[CLIENT] Client shut down.
```

#### **6. Invalid Commands** - Proper error handling
```
> INVALID_COMMAND
[SERVER] ERROR: Unknown command
```

---

## Class Documentation

### database/Database
**Functionality:**
- Central in-memory store for `Event`, `Timeslot`, `SeatingChart`, and `Reservation` entities (ArrayList-based)
- Booking (`bookSeats`), cancellation (`cancelReservation`), availability query (`getAvailableSeats`)
- Administrative update/inserts for `Event`, `Timeslot`, and `SeatingChart`
- Persistence integration via `FilePersistence` (`save`, `load`)

**Tested by:**
- `testDatabaseBookSeats`, `testDatabaseCancelReservation`, `testDatabaseGetAvailableSeats`
- Persistence: `testDatabasePersistence`, `testReservationPersistence`
- Pricing: `testDatabasePricingStandard`, `testDatabasePricingPremium`, `testDatabasePricingMixed`

**Relationships:**
- Implements `IDatabase` interface
- Manages collections of `models/*` objects (Event, Timeslot, SeatingChart, Reservation, etc.)
- Delegates file I/O to `FilePersistence`
- Consults `PricingRule` objects for dynamic pricing logic

### database/FilePersistence

**Functionality:**
- Low-level disk I/O: serialize/deserialize data to a file
- Atomic write using a temporary file and rename

**Tested by:**
- Indirectly via database persistence tests

**Relationships:**
- Implements `interfaces/IFilePersistence`
- Used internally by `database/Database`

### models/Seat
**Functionality:**
- Represents a single seat with id/label/category/row/col/status

**Tested by:**
- `testSeatBasics` (attributes and status changes)

**Relationships:**
- Contained within `models/SeatingChart` and read by `database/Database` for availability/pricing

### models/SeatingChart
**Functionality:**
- 2D grid of `Seat` objects, with helpers to set/find seats and list available seats
- Factory methods for Loeb Playhouse layout: `createLoebPlayhouse`, `createLoebPlayhouseBalcony`

**Tested by:**
- `testSeatingChartAvailability` (availability counting)
- `testLoebPlayhouseBalconyCreation` (balcony correctness)
- `testMainFloorAndBalconyIndependent` (no cross-contamination of layouts)

**Relationships:**
- Referenced by `models/Timeslot` via `seatingChartId`
- Used extensively by `database/Database` for booking logic

### models/Reservation
**Functionality:**
- Booking record: user, timeslot, seats, party size, price total, status, timestamps
- Defensive copies for `seatIds` to prevent external mutation

**Tested by:**
- `testReservationDefensiveCopies`
- Indirectly through booking/cancellation/persistence tests

**Relationships:**
- Created/managed by `database/Database`
- Linked to `models/Timeslot` by `timeslotId`

### models/Event
**Functionality:**
- Show metadata: id, name, description, date range

**Tested by:**
- `testEventTimeslotLink` (via `Timeslot.eventId`)

**Relationships:**
- Referenced by `models/Timeslot.eventId`
- Upserted via `database/Database`

### models/Timeslot
**Functionality:**
- Scheduled showing: date, start time, duration, and associated `SeatingChart`

**Tested by:**
- `testEventTimeslotLink` and core booking tests

**Relationships:**
- Links `Event` and `SeatingChart` to create a concrete occurrence

### models/PaymentRecord
**Functionality:**
- Minimal model to record payments against a reservation (amount, method, status, timestamp)

**Tested by:**
- `testPaymentRecordBasics`, `testPaymentRecordSetters`, `testPaymentRecordStatusChange`

**Relationships:**
- Intended to be used by a higher-level pricing/payment module (future phases)

### models/PricingRule
**Functionality:**
- Defines a base price per seat category; enables future dynamic pricing

**Tested by:**
- `testPricingRuleBasics`, `testPricingRuleSetters`, `testPricingRuleCategories`

**Relationships:**
- Consulted by pricing logic in later roles/phases; current base pricing is embedded in `database/Database.bookSeats`

### models/User
**Functionality:**
- Represents a user in the system (email, hashed password, name, role)
- Stores only secure hashed password — no plain text storage
- Serializable to support future persistence integration

**Tested by:**
- Manual login & registration test flow (future automated tests planned)

**Relationships:**
- Used by login `services/UserService` to create and lookup user accounts
- Will later integrate with database storage layer (DB team)

### models/AuthToken
**Functionality:**
- Lightweight authentication token created after successful login
- Tracks the authenticated user and login timestamp
- Enables session handling without exposing sensitive info

**Tested by:**
- Manual login workflow (token creation & use)
- Future UI session testing

**Relationships:**
- Returned by `services/UserService.login` when credentials are valid
- Used to indicate valid authenticated sessions

### services/UserService
**Functionality:**
- Handles user registration and login authentication
- Temporary in-memory user store to avoid conflicts with DB module
- Hashes passwords and verifies login credentials
- Provides user lookup & validation methods

**Tested by:**
- Manual account creation and login verification
- Future phases will include JUnit authentication tests

**Relationships:**
- Uses `models/User` to store account info
- Uses `utils/PasswordUtils` to hash & verify passwords
- Will later delegate data storage to `database/Database` module

### utils/PasswordUtils
**Functionality:**
- Secure password hashing using SHA-256 and Base64 encoding
- Verifies plain input vs. stored password hash

**Tested by:**
- Manual password match & mismatch check
- Future integration and unit tests planned

**Relationships:**
- Used exclusively by `services/UserService` for credential security

### interfaces/IDatabase
**Functionality:**
- Contract for database operations (save/load, availability, booking/cancel, upserts)

**Relationships:**
- Implemented by `database/Database` for loose coupling

### interfaces/IFilePersistence
**Functionality:**
- Contract for saving/loading data snapshots to disk

**Relationships:**
- Implemented by `database/FilePersistence`

### models/Show
**Functionality:**
- Represents a single occurrence of an Event on a specific date and time
- Contains event reference, show date, show time, unique show ID, and seating chart
- Factory methods for creating shows with associated seating arrangements

**Tested by:**
- `testShowInitialization` (constructor and field initialization)
- `testShowGeneratesUniqueIds` (unique ID generation)
- `testEventFieldsAccess` (event field access)
- `testSetAndGetSeatingChart` (seating chart association)
- `testToStringContainsKeyInfo` (string representation)

**Relationships:**
- References `models/Event` to link show to parent event
- Associates with `models/SeatingChart` for seat layout
- Used by server-side management to create and manage shows

### models/Payment
**Functionality:**
- Handles payment processing for reservations
- Processes payment information and validates payment details
- Tracks payment status (success/failure)

**Tested by:**
- `testProcessPaymentSuccess` (successful payment processing)
- `testProcessPaymentFailure` (failed payment handling)
- `testProcessPaymentWithNullInfo` (null payment info handling)
- `testProcessPaymentWithMissingMethod` (missing payment method handling)
- `testProcessPaymentWithInvalidAmount` (invalid amount handling)

**Relationships:**
- Uses `models/PaymentInfo` for payment details
- Returns `models/PaymentResult` for payment outcome
- Integrates with database for recording payment records

### models/PaymentInfo
**Functionality:**
- Represents payment details including amount and payment method
- Stores payment method (e.g., "Credit Card", "PayPal")
- Manages payment amount as BigDecimal

**Tested by:**
- `testDefaultValues` (initial state)
- `testSetAndGetAmount` (amount management)
- `testSetAndGetPaymentMethod` (payment method management)

**Relationships:**
- Implements `interfaces/IPaymentInfo`
- Used by `models/Payment` for processing payments
- Contains financial information for transactions

### models/PaymentResult
**Functionality:**
- Represents the outcome of a payment transaction
- Tracks success/failure status, transaction ID, and optional message
- Provides detailed payment result information

**Tested by:**
- `testPaymentResultSuccess` (successful result)
- `testPaymentResultFailure` (failed result)
- `testPaymentResultNullMessage` (null message handling)
- `testPaymentResultEmptyMessage` (empty message handling)

**Relationships:**
- Implements `interfaces/IPaymentResult`
- Returned by `models/Payment.processPayment()`
- Used to communicate payment status to clients

### models/Pricing
**Functionality:**
- Manages pricing calculations and pricing scheme updates
- Computes total price based on seat categories
- Supports dynamic pricing scheme changes

**Tested by:**
- `testUpdateAndGetPricingScheme` (scheme management)
- `testCalculateTotalPriceWithDefaultPrices` (price calculation)
- `testCalculateTotalPriceWithNoSeats` (empty seat handling)

**Relationships:**
- Implements `interfaces/IPricing`
- Uses `models/PricingScheme` for category-based pricing
- Consulted by `database/Database` for seat pricing

### models/PricingScheme
**Functionality:**
- Defines pricing structure for different seat categories
- Maps category names to their prices
- Supports flexible category-based pricing

**Tested by:**
- `testSetAndGetCategoryPrice` (category price management)
- `testGetPriceForUnsetCategory` (unset category handling)

**Relationships:**
- Implements `interfaces/IPricingScheme`
- Used by `models/Pricing` for price lookups
- Allows variable pricing by seat category

### models/SeatIdentifier
**Functionality:**
- Represents a unique seat identifier with category information
- Stores seat ID (e.g., "A12") and seat category (e.g., "PREMIUM")
- Provides access to both seat identity and classification

**Tested by:**
- `testConstructorAndGetters` (initialization and getters)
- `testDifferentValues` (different seat values)
- `testNullSeatIdAllowed` (null ID handling)
- `testNullCategoryAllowed` (null category handling)
- `testEmptyStringsAllowed` (empty string handling)

**Relationships:**
- Implements `interfaces/ISeatIdentifier`
- Used to identify and classify seats for booking
- Alternative representation to `models/Seat` for certain operations

### models/ServerSide
**Functionality:**
- Manages server-side administrative operations
- Creates shows with seating arrangements
- Sets variable pricing rules and locks out sections
- Tracks created shows with auto-incrementing IDs

**Tested by:**
- `testCreateShowStoresShowAndAssignsId` (show creation)
- `testMultipleShowIdsIncrement` (ID auto-increment)
- `testSetSeatingArrangementAssignsChart` (seating assignment)
- `testLockOutSectionMarksSeatsBooked` (section lockout)
- `testSetVariablePricingRulesDoesNotCrash` (pricing rule assignment)
- `testLockOutSectionDoesNothingIfNoShow` (error handling)

**Relationships:**
- Implements `interfaces/IServerSide`
- Manages `models/Show` collection
- Associates seating charts with shows
- Implements pricing rule management

### models/User
**Functionality:**
- Represents a user account in the system
- Stores immutable user ID, username, and hashed password
- Never stores plaintext passwords for security
- Serializable for persistence

**Tested by:**
- `testUserCreation` (user instantiation)
- `testUserEquality` (equality comparison)
- `testUserNotEqual` (inequality verification)

**Relationships:**
- Implements `interfaces/IUser` (implicitly through Serializable)
- Used by `services/UserService` for authentication
- Created during user registration

### models/AuthToken
**Functionality:**
- Represents a temporary authentication session token
- Tracks authenticated user and token expiration (3-hour validity)
- Provides secure session management without exposing credentials

**Tested by:**
- `testTokenCreation` (token instantiation)
- `testTokenNotExpiredInitially` (expiration state on creation)
- `testTokenExpirationMock` (expiration checking)

**Relationships:**
- Returned by `services/UserService.login()` on successful authentication
- Used to identify authenticated sessions
- Validates user sessions across requests

### models/PaymentException
**Functionality:**
- Custom exception for payment-related errors
- Extends Exception for payment operation failures
- Used to signal payment processing issues

**Relationships:**
- Thrown by `models/Payment` when payment processing fails
- Caught by higher-level modules for error handling

### models/ReservationException
**Functionality:**
- Custom exception for reservation-related errors
- Extends Exception for invalid reservation operations
- Used to signal booking/cancellation failures

**Relationships:**
- Thrown by `database/Database` during booking/cancellation operations
- Caught by service layer for error handling and user notification

### models/AuthorizedException
**Functionality:**
- Custom exception for authorization failures
- Extends Exception for access control violations
- Used to signal authentication/authorization issues

**Relationships:**
- Thrown by `services/UserService` for invalid credentials or unauthorized access
- Caught by higher-level modules for security enforcement

### services/UserService
**Functionality:**
- Handles user registration and login authentication
- Maintains in-memory user store (temporary for Phase 1)
- Hashes passwords using SHA-256 and verifies login credentials
- Manages authentication tokens and session validation

**Tested by:**
- `testUserRegistration` (user account creation)
- `testDuplicateRegistrationThrows` (duplicate user prevention)
- `testSuccessfulLogin` (authentication success)
- `testLoginInvalidCredentials` (authentication failure)
- `testValidateExpiredToken` (token expiration validation)

**Relationships:**
- Implements `interfaces/IUserService`
- Uses `models/User` to store account information
- Uses `models/AuthToken` for session management
- Uses `utils/PasswordUtils` for secure password handling
- Will integrate with `database/Database` in Phase 2 for persistence

### utils/PasswordUtils
**Functionality:**
- Provides secure password hashing using SHA-256 algorithm
- Encodes hashes with Base64 for storage
- Verifies plaintext passwords against stored hashes

**Tested by:**
- `testHashNotPlainText` (hash non-equivalence to plaintext)
- `testVerifyCorrectPassword` (correct password verification)
- `testVerifyWrongPassword` (wrong password rejection)

**Relationships:**
- Used exclusively by `services/UserService` for credential security
- Ensures passwords are never stored in plaintext

### client/Client.java

**Functionality:**
- Establishes a TCP socket connection to the server (connect(host, port)).
- Sends text-based protocol commands using send(String message).
- Listens for and reads server responses (receive() or via run() loop).
- Runs asynchronously on a separate thread to continuously handle incoming messages.
- Manages network resources and closes the connection safely.

**Tested by:**
- `testClientInitialization` (client creation and state)
- `testClientConnect` (TCP connection establishment)
- `testClientSendAndReceive` (message sending and receiving)

**Relationships:**
- Client implements `interfaces/IClient` to ensure consistent communication behavior.
- Client uses `client/ClientProtocol` to generate properly formatted commands.
- Client communicates exclusively with the server; it stores no data locally.
- Later GUI client will communicate through this Client and not directly with the database.

### client/ClientProtocol

**Functionality:**
- Builds standardized text commands that the client sends to the server.
- Encodes actions such as:
- `LOGIN user pass`
- `REGISTER user pass`
- `GET_SHOWS`
- `GET_SEATS showId`
- `RESERVE showId seatId`
- `ADMIN_CREATE_SHOW name date time chartId`
- Ensures consistency between client requests and server-side parsing.

**Tested by:**
- `testProtocolLogin` (LOGIN command formatting)
- `testProtocolRegister` (REGISTER command formatting)
- `testProtocolGetShows` (GET_SHOWS command formatting)
- `testProtocolGetSeats` (GET_SEATS command formatting)
- `testProtocolReserve` (RESERVE command formatting)
- `testProtocolAdminCreateShow` (ADMIN_CREATE_SHOW command formatting) 

### server/Server

**Functionality:**
- Allows multiple clients to connect to a server on many threads and individually begin to execute commands regarding booking system.
- Confirms/denies connection made to client side. 

**Tested by:**
- `testServerInitialization` (server startup and port binding)
- `testServerAcceptsConnections` (client connection handling)
- `testServerMultipleClients` (concurrent client support)
- `testServerShutdown` (graceful server shutdown) 

**Relationships:**
- Establishes connection with Client.java. 
- Works in tandem with ClientHandler to execute commands once connection has been made. 

### server/ClientHandler

**Functionality:**
- Executes standardized text commands that the client sends to the server by parsing the imputed strings and proceeding to interpret valid commands. 
- Encodes actions such as:
- `LOGIN user pass`
- `REGISTER user pass`
- `GET_SHOWS`
- `GET_SEATS showId`
- `RESERVE showId seatId`
- `ADMIN_CREATE_SHOW name date time chartId`
- Ensures consistency between client requests and server-side parsing.

**Tested by:**
- `testClientHandlerInitialization` (handler creation and client socket)
- `testClientHandlerLogin` (LOGIN command execution)
- `testClientHandlerRegister` (REGISTER command execution)
- `testClientHandlerGetShows` (GET_SHOWS command execution)
- `testClientHandlerInvalidCommand` (error handling for unknown commands) 

**Relationships:**
- Used by Client to construct valid text-based commands sent to the server.
- Provides a single source of truth for command formatting, ensuring the client and server follow the same structure.
- Encapsulates protocol rules, so changes to command formats require updates in only one place.

### interfaces/IEvent
**Functionality:**
- Contract for event/show metadata operations
- Defines getters/setters for event properties

**Relationships:**
- Implemented by `models/Event`
- Used by `models/Timeslot` to reference parent event

### interfaces/ITimeslot
**Functionality:**
- Contract for scheduled show operations
- Defines getters/setters for timeslot properties

**Relationships:**
- Implemented by `models/Timeslot`
- Used by `database/Database` for availability and booking queries

### interfaces/ISeatingChart
**Functionality:**
- Contract for seating grid operations
- Defines seat access and availability query methods

**Relationships:**
- Implemented by `models/SeatingChart`
- Used by `models/Timeslot` and `database/Database` for seat management

### interfaces/IReservation
**Functionality:**
- Contract for reservation/booking operations
- Defines getters/setters for reservation properties

**Relationships:**
- Implemented by `models/Reservation`
- Returned by `database/Database.bookSeats()`

### interfaces/ISeat
**Functionality:**
- Contract for individual seat operations
- Defines getters/setters for seat properties

**Relationships:**
- Implemented by `models/Seat`
- Contained within `models/SeatingChart`

### interfaces/IPricing
**Functionality:**
- Contract for pricing calculations and scheme management

**Relationships:**
- Implemented by `models/Pricing`
- Consulted by `database/Database` for seat pricing

### interfaces/IPricingRule
**Functionality:**
- Contract for pricing rules by seat category

**Relationships:**
- Implemented by `models/PricingRule`
- Used by pricing system for category-based price lookups

### interfaces/IPricingScheme
**Functionality:**
- Contract for category-to-price mapping operations

**Relationships:**
- Implemented by `models/PricingScheme`
- Used by `models/Pricing` for price lookups

### interfaces/ISeatIdentifier
**Functionality:**
- Contract for seat identification with category information

**Relationships:**
- Implemented by `models/SeatIdentifier`
- Alternative interface to ISeat for certain use cases

### interfaces/IPayment
**Functionality:**
- Contract for payment processing operations

**Relationships:**
- Implemented by `models/Payment`
- Handles payment transactions for reservations

### interfaces/IPaymentInfo
**Functionality:**
- Contract for payment detail operations

**Relationships:**
- Implemented by `models/PaymentInfo`
- Used by `models/Payment` for transaction processing

### interfaces/IPaymentRecord
**Functionality:**
- Contract for payment transaction records

**Relationships:**
- Implemented by `models/PaymentRecord`
- Used by `database/Database` to record payment history

### interfaces/IPaymentResult
**Functionality:**
- Contract for payment outcome information

**Relationships:**
- Implemented by `models/PaymentResult`
- Returned by `models/Payment.processPayment()`

### interfaces/IServerSide
**Functionality:**
- Contract for server-side administrative operations

**Relationships:**
- Implemented by `models/ServerSide`
- Provides show management and pricing rule configuration

### interfaces/IUserService
**Functionality:**
- Contract for user registration and authentication operations

**Relationships:**
- Implemented by `services/UserService`
- Provides login, registration, and token validation

### interfaces/IClient
*Author: Sneha Manjunath (manjun12)*

**Functionality:**
- Defines the minimal contract for any client implementation.
- Abstracts low-level networking details behind four simple operations: `connect`, `send`, `receive`, and `close`.
- Allows different client implementations (e.g., GUI client later) to reuse the same interface.

**Relationships:**
- Implemented by `client/Client`
- Defines the standard communication contract for any client in the system

### interfaces/IClientHandler
*Author: Srishti Shenoy (shenoy21)*

**Functionality:**
- Interface for class which interprets and executes the commands of each individual client
- Accepts commands generated on the client side by ClientProtocol.java

**Relationships:**
- Implemented by `server/ClientHandler`

### interfaces/IServer
*Author: Srishti Shenoy (shenoy21)*

**Functionality:**
- Defines the minimal contract for any server implementation
- Server-Client network I/O (TCP standard) is abstracted through this interface for the server end
- Allows for a server to be built which supports multiple clients and is thread-safe

**Relationships:**
- Implemented by `server/Server`
- Defines the standard communication contract for any server in the system

