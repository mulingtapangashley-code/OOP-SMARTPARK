# SmartPark: Smart Parking Management and Vehicle Monitoring System

A Java desktop application designed to help parking personnel register vehicles, assign parking slots, monitor parking availability, process vehicle checkouts, and prepare parking receipts.

## Project Overview

Finding an available parking space can be difficult during busy school hours. SmartPark helps parking personnel organize vehicle entry and exit transactions through a graphical desktop application. It records vehicle owner and plate information, classifies vehicles as cars or motorcycles, assigns an available slot, tracks entry and exit times, and displays the payment details.

## Main Objectives

- Make vehicle registration and parking-slot assignment more organized.
- Show the number of available parking spaces for cars and motorcycles.
- Record vehicle entry and exit timestamps.
- Calculate the parking charge and display the amount received and change.
- Generate a receipt containing the vehicle and transaction details.

## Main Features

1. **Personnel Login** – provides a login screen for authorized parking personnel.
2. **Vehicle Registration** – records the vehicle owner's name, plate number, and vehicle type.
3. **Automatic Slot Assignment** – assigns the first available slot for the selected vehicle category.
4. **Parking Availability** – displays total and available slots for cars and motorcycles.
5. **Registered Vehicles** – provides access to the list of registered/parked vehicles.
6. **Vehicle Checkout** – finds a parked vehicle using its plate number and starts the checkout process.
7. **Payment Processing** – displays the parking fee, accepts cash received, and calculates change.
8. **Digital Receipt** – shows owner, plate number, vehicle type, assigned slot, time-in, time-out, duration, parking fee, cash received, and change.

## Application Screenshots

### 1. Personnel Login
<img width="1918" height="1078" alt="smartparkss" src="https://github.com/user-attachments/assets/534555a1-b0a4-4737-946f-ff66ec5dfe90" />


### 2. Parking Desk
The dashboard displays personnel on duty, total parking capacity, available spaces, and the main parking actions.

<img width="1918" height="1078" alt="parkingss" src="https://github.com/user-attachments/assets/772ee608-47a7-45b2-b631-93717c8b6c50" />


### 3. Register a Vehicle
Personnel enter the vehicle owner's name, plate number, and vehicle type.

<img width="1918" height="1078" alt="941957781_990502853763011_1231507981329068883_n" src="https://github.com/user-attachments/assets/f743e6a8-7f82-4716-8c6f-eea0b0a9cef5" />


### 4. Parking Availability
Shows the remaining spaces for the selected vehicle category.

<img width="1918" height="1050" alt="946718595_2239290257469130_4826529764220036563_n" src="https://github.com/user-attachments/assets/1b311e74-58ab-4dcf-9311-227a0dd09972" />


### 5. Vehicle Successfully Parked
Displays the assigned slot and the vehicle's basic parking information.

<img width="1918" height="1078" alt="943300357_1536984075159806_5734948083859278693_n" src="https://github.com/user-attachments/assets/f126156c-f32c-47d4-9a99-fa571f8506de" />


### 6. Vehicle Time-out
Personnel enter the plate number to find a vehicle for checkout.

<img width="1918" height="1078" alt="943887639_1143067651431722_2026819495454187477_n" src="https://github.com/user-attachments/assets/47e3f46c-5a8a-4b38-97dd-8e09e53eeb5c" />


### 7. Review Checkout
Shows vehicle details and the payment section before checkout is confirmed.

<img width="1918" height="1075" alt="944495995_2086896735196973_2160532960503755055_n" src="https://github.com/user-attachments/assets/895ccdd5-e382-46a0-ad6e-d6ce3db4a1a7" />


### 8. Checkout Complete
Displays the completed parking receipt and transaction details.

<img width="1918" height="1078" alt="944616148_1868951994145761_8936079891454369430_n" src="https://github.com/user-attachments/assets/b4bddf40-7296-472a-9136-986ff733c317" />


## UML Class Diagram

The diagram below represents the main classes and data structures visible in the current repository. `ParkingLot` contains the parking-slot logic and its `VehicleType`, `Visit`, and `Receipt` types. `SmartParkSession` coordinates application operations, while `SmartParkFrame` is the desktop interface and `Accounts` handles account-related information.

```mermaid
classDiagram
    class SmartParkFrame {
        +main(String[] args)
        -SmartParkSession session
        +launch application
    }

    class SmartParkSession {
        -ParkingLot parkingLot
        -Accounts accounts
        +register vehicle
        +find vehicle
        +checkout vehicle
        +get parking status
    }

    class Accounts {
        -account information
        +account operations
    }

    class ParkingLot {
        -Visit[] slots
        +parkedVehicles() List~Visit~
        +available() int
        +available(type) int
        +find(plate) Visit
        +park(owner, plate, type) Visit
        +checkout(visit, received) Receipt
    }

    class VehicleType {
        <<enumeration>>
        CAR
        MOTORCYCLE
        -label
        -fee
        -capacity
        -slotPrefix
        +fee() BigDecimal
        +capacity() int
    }

    class Visit {
        <<record>>
        +owner
        +plate
        +type
        +slot
        +timeIn
        +slotLabel() String
    }

    class Receipt {
        <<record>>
        +visit
        +timeOut
        +received
        +change
    }

    SmartParkFrame --> SmartParkSession : uses
    SmartParkSession --> ParkingLot : manages
    SmartParkSession --> Accounts : uses
    ParkingLot *-- VehicleType : defines
    ParkingLot *-- Visit : stores
    ParkingLot ..> Receipt : creates
    Visit --> VehicleType : has
    Receipt --> Visit : contains
```

> **Note:** The current implementation models vehicle categories using the `VehicleType` enum. It does not use separate `Car` and `Motorcycle` subclasses in the visible `ParkingLot.java` implementation. The diagram therefore reflects the repository's current structure rather than the earlier proposed inheritance design.

## Object-Oriented Programming and Java Concepts

- **Encapsulation** – `ParkingLot` keeps its parking-slot array private and changes slot occupancy through methods such as `park()` and `checkout()`.
- **Abstraction** – parking operations are provided through methods such as `park()`, `find()`, `available()`, and `checkout()`, so the interface does not need to manipulate the slot array directly.
- **Enums** – `VehicleType` represents the supported vehicle categories and stores each category's label, fee, capacity, and slot prefix.
- **Records** – `Visit` and `Receipt` group related parking and transaction data.
- **Collections and Arrays** – the application uses Java data structures to keep track of active parked vehicles and parking slots.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java | Main programming language |
| Java Swing | Desktop graphical user interface |
| `java.time` / `java.time.Instant` | Recording parking timestamps and calculating duration |
| `java.math.BigDecimal` | Handling parking fees and payment values |
| Java arrays and collections | Managing parking slots and active vehicle records |
| Apache NetBeans | Project development and building |
| Git and GitHub | Version control and source-code hosting |

## Parking Capacity and Fees

The current `ParkingLot.java` configuration defines:

| Vehicle type | Slot capacity | Parking fee |
|---|---:|---:|
| Car | 40 | ₱30.00 |
| Motorcycle | 62 | ₱20.00 |
| **Total** | **102** | — |

The current checkout implementation uses the fee assigned to the vehicle category. The receipt also displays the elapsed parking duration.

## Requirements

- Java Development Kit (JDK) 25 or higher, as configured for this project
- Apache NetBeans IDE
- Git

## Installation and Running the Program

### 1. Clone the repository

Open a terminal and run:

```bash
git clone https://github.com/mulingtapangashley-code/OOP-SMARTPARK.git
cd OOP-SMARTPARK
```

### 2. Open the project in NetBeans

1. Launch Apache NetBeans.
2. Select **File → Open Project**.
3. Select the `OOP-SMARTPARK` project folder.
4. Wait for NetBeans to load the project.

### 3. Build the project

Right-click the project and select **Clean and Build**.

### 4. Run the application

Right-click the project and select **Run**.

If running from a terminal after the project has been built, use:

```bash
java -cp build/classes smartpark.SmartParkFrame
```

Make sure the configured JDK is selected in NetBeans before building and running the project.

## Known Limitations

1. Parking records are stored in memory and are not permanently saved after the application closes.
2. The application does not provide online parking reservations or advance booking.
3. It does not use cameras, sensors, or automatic license-plate recognition.
4. It does not support online payments such as GCash, Maya, or bank cards.

## Future Improvements

- Add database storage so vehicle and transaction records remain available after closing the application.
- Develop a website or mobile application for advance parking reservations.
- Add digital payment options such as GCash, Maya, and credit or debit cards.
- Explore sensor-based parking detection and automatic license-plate recognition.

## Team Members and Roles

| Name | Role |
|---|---|
| Marundan, Hannah Nicole M. | Front-End Developer |
| Mulingtapang, Faith Ashley E. | Back-End Developer |
| Vinas, Angel Joyce L. | Technical Writer |

## Project Contributors

| Name | GitHub |
|---|---|
| Marundan, Hannah Nicole M. | [@mhannah-hue](https://github.com/mhannah-hue) |
| Mulingtapang, Faith Ashley E. | [@mulingtapangashlet-code](https://github.com/mulingtapangashley-code) |
| Vinas, Angel Joyce L. | [@gelskiii](https://github.com/gelskiii) |

## Repository

[OOP-SMARTPARK on GitHub](https://github.com/mulingtapangashley-code/OOP-SMARTPARK)
