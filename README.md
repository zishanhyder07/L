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

## Project Overview

We decided to go with Option 2 in the Project Handout. Thus, this project implements a comprehensive theater booking system for Purdue's Loeb Playhouse. The system supports event management, seat reservation, pricing, user authentication, and persistence across application restarts among other features.

---

## Who submitted which part

Phase 1: Charles C. submitted on Vocareum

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
- Manages collections of `models.*` objects (Event, Timeslot, SeatingChart, Reservation, etc.)
- Delegates file I/O to `FilePersistence`
- Consults `PricingRule` objects for dynamic pricing logic

### database/FilePersistence
**Functionality:**
- Low-level disk I/O: serialize/deserialize data to a file
- Atomic write using a temporary file and rename

**Tested by:**
- Indirectly via database persistence tests

**Relationships:**
- Implements `interfaces.IFilePersistence`
- Used internally by `database.Database`

### models/Seat
**Functionality:**
- Represents a single seat with id/label/category/row/col/status

**Tested by:**
- `testSeatBasics` (attributes and status changes)

**Relationships:**
- Contained within `models.SeatingChart` and read by `database.Database` for availability/pricing

### models/SeatingChart
**Functionality:**
- 2D grid of `Seat` objects, with helpers to set/find seats and list available seats
- Factory methods for Loeb Playhouse layout: `createLoebPlayhouse`, `createLoebPlayhouseBalcony`

**Tested by:**
- `testSeatingChartAvailability` (availability counting)
- `testLoebPlayhouseBalconyCreation` (balcony correctness)
- `testMainFloorAndBalconyIndependent` (no cross-contamination of layouts)

**Relationships:**
- Referenced by `models.Timeslot` via `seatingChartId`
- Used extensively by `database.Database` for booking logic

### models/Reservation
**Functionality:**
- Booking record: user, timeslot, seats, party size, price total, status, timestamps
- Defensive copies for `seatIds` to prevent external mutation

**Tested by:**
- `testReservationDefensiveCopies`
- Indirectly through booking/cancellation/persistence tests

**Relationships:**
- Created/managed by `database.Database`
- Linked to `models.Timeslot` by `timeslotId`

### models/Event
**Functionality:**
- Show metadata: id, name, description, date range

**Tested by:**
- `testEventTimeslotLink` (via `Timeslot.eventId`)

**Relationships:**
- Referenced by `models.Timeslot.eventId`
- Upserted via `database.Database`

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
- Consulted by pricing logic in later roles/phases; current base pricing is embedded in `Database.bookSeats`

### models/User
**Functionality:**
- Represents a user in the system (email, hashed password, name, role)
- Stores only secure hashed password — no plain text storage
- Serializable to support future persistence integration

**Tested by:**
- `UserTest` validating: user object creation, getter behavior, secure password handling (no plaintext exposed)

**Relationships:**
- Used by login.UserService to create and lookup user accounts
- Will later integrate with database storage layer (DB team)

### models/AuthToken
**Functionality:**
- Lightweight authentication token created after successful login
- Tracks the authenticated user and login timestamp
- Enables session handling without exposing sensitive info

**Tested by:**
- `AuthTokenTest` validating: token creation, user association, timestamp initialization
  
**Relationships:**
- Returned by UserService.login when credentials are valid
- Used to indicate valid authenticated sessions

### services/UserService
**Functionality:**
- Handles user registration and login authentication
- Temporary in-memory user store to avoid conflicts with DB module
- Hashes passwords and verifies login credentials
- Provides user lookup & validation methods

**Tested by:**
- `UserServiceTest` verifying: successful registration, login success & failure cases, duplicate email rejection, password hashing usage

**Relationships:**
- Uses User to store account info
- Uses PasswordUtils to hash & verify passwords
- Will later delegate data storage to Database module (Role 1)

### utils/PasswordUtils
**Functionality:**
- Secure password hashing using SHA-256 and Base64 encoding
- Verifies plain input vs. stored password hash

**Tested by:**
- `PasswordUtilsTest` validating: hash format, same input → same hash, incorrect password detection
  
**Relationships:**
- Used exclusively by UserService for credential security

### interfaces/IDatabase
**Functionality:**
- Contract for database operations (save/load, availability, booking/cancel, upserts)

**Relationships:**
- Implemented by `database.Database` for loose coupling

### interfaces/IFilePersistence
**Functionality:**
- Contract for saving/loading data snapshots to disk

**Relationships:**
- Implemented by `database.FilePersistence`

