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

This project implements a comprehensive theater booking system for Purdue's Loeb Playhouse. The system supports event management, seat reservation, dynamic pricing, user authentication, and persistence across application restarts.

---

## Who submitted which part

Phase 1: Charles C. submitted on Vocareum

---

## How to Start

Add later

---

## Class Documentation

### database/Database
**Functionality:**
- Central in-memory store for `Event`, `Timeslot`, `SeatingChart`, and `Reservation` entities (ArrayList-based)
- Booking (`bookSeats`), cancellation (`cancelReservation`), availability query (`getAvailableSeats`)
- Administrative update/inserts for `Event`, `Timeslot`, and `SeatingChart`
- Persistence integration via `FilePersistence` and `DatabaseSave` (`save`, `load`)

**Tested by:**
- `testDatabaseBookSeats`, `testDatabaseCancelReservation`, `testDatabaseGetAvailableSeats`
- Persistence: `testDatabasePersistence`, `testReservationPersistence`
- Pricing: `testDatabasePricingStandard`, `testDatabasePricingPremium`, `testDatabasePricingMixed`

**Relationships:**
- Implements `interfaces.IDatabase`
- Reads/writes `models.*` objects, delegates disk I/O to `database.FilePersistence` using `database.DatabaseSave` snapshots

### database/DatabaseSave
**Functionality:**
- Serializable snapshot container for all data collections: events, timeslots, charts, reservations

**Tested by:**
- Indirectly through persistence tests (`testDatabasePersistence`, `testReservationPersistence`)

**Relationships:**
- Implements `interfaces.IDatabaseSave`
- Written to/read from disk by `database.FilePersistence`

### database/FilePersistence
**Functionality:**
- Low-level disk I/O: serialize/deserialize `DatabaseSave` to a file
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
- Manual login & registration test flow (future automated tests planned)

**Relationships:**
- Used by login.UserService to create and lookup user accounts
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
- Returned by UserService.login when credentials are valid
- Used to indicate valid authenticated sessions

### services/UserService
**Functionality:**
- Handles user registration and login authentication
Temporary in-memory user store to avoid conflicts with DB module
Hashes passwords and verifies login credentials
Provides user lookup & validation methods

**Tested by:**
- Manual account creation and login verification
- Future phases will include JUnit authentication tests

**Relationships:**
- Uses User to store account info
- Uses PasswordUtils to hash & verify passwords
- Will later delegate data storage to Database module (Role 1)

### utils/PasswordUtils
**Functionality:**
- Secure password hashing using SHA-256 and Base64 encoding
- Verifies plain input vs. stored password hash

**Tested by:**
- Manual password match & mismatch check
- Future integration and unit tests planned

**Relationships:**
- Used exclusively by UserService for credential security

### interfaces/IDatabase
**Functionality:**
- Contract for database operations (save/load, availability, booking/cancel, upserts)

**Relationships:**
- Implemented by `database.Database` for loose coupling

### interfaces/IDatabaseSave
**Functionality:**
- Accessors for saved state collections (events, timeslots, charts, reservations)

**Relationships:**
- Implemented by `database.DatabaseSave`

### interfaces/IFilePersistence
**Functionality:**
- Contract for saving/loading `DatabaseSave` snapshots to disk

**Relationships:**
- Implemented by `database.FilePersistence`

---

## Key Features

### Loeb Playhouse Implementation
- **Main Floor:** 26 rows (A-Z, excluding I), authentic seat numbering with three sections
- **Balcony:** 13 rows (AA-NN, excluding II), elevated seating configuration
- **Seat Categories:** STANDARD ($10), PREMIUM ($15), BALCONY, ACCESSIBLE
- **Total Capacity:** 800+ seats across both levels

### Data Persistence
- Automatic serialization to disk via `FilePersistence`
- Atomic writes using temporary file strategy
- Survives application restarts without data loss

### Error Handling
- Graceful failures: returns `null` or `false` instead of throwing exceptions
- Prevents double-booking through availability checks
- Maintains consistent state across operations

