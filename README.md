# Smart Parking Management and Vehicle Monitoring System

## Project Description

Finding an available parking space is challenging, especially during school days when many students bring their own vehicles. Students with cars and motorcycles sometimes spend extra time looking for an available parking space before going to their classes.

At the same time, parking personnel need to monitor vehicles entering and leaving the parking area, check available slots, and collect the correct parking fees. When these tasks are handled manually, confusion, delays, and mistakes in recording vehicle information may occur.

To address this situation, our team proposes the **Smart Parking Management and Vehicle Monitoring System**. This system will help parking personnel manage the parking area in a more organized and efficient way.

Authorized personnel will be able to log in, register vehicles, identify whether a vehicle is a car or motorcycle, and assign an available parking slot. The system will also record the time when a vehicle enters and leaves the parking area, calculate the parking fee based on the vehicle type, and generate a receipt for every transaction.

Through this proposed system, we aim to make parking management easier for personnel, reduce the time students spend looking for parking spaces, and provide a more organized way of handling vehicle records and parking payments.

## Problem Being Addressed

During busy school hours, students may spend time searching for a parking space because they do not know which slots are available. Manual records also make it difficult for parking personnel to connect each vehicle to its slot, entry time, and payment.

For example, if a departure is not recorded, personnel may turn away a driver even though a suitable parking space is already available.

## Project Objective

To develop a Java-based Smart Parking Management and Vehicle Monitoring System that makes parking more efficient and easier to manage by automatically registering vehicles, checking the availability of parking slots, calculating parking duration, and generating bills for the parking services rendered.

## Target Users

### Parking Personnel
- Log in to the system.
- Register incoming vehicles.
- Assign available parking slots.
- Monitor parking availability.
- Record vehicle entry and exit.
- Calculate parking fees.
- Generate transaction receipts.

### Vehicle Owners / Drivers
- Provide their vehicle information.
- Receive their assigned parking slot.
- Obtain a receipt containing their parking transaction details.

## Main Features

### 1. Vehicle Registration and Classification
- Registers incoming vehicles by capturing essential details such as license plate number and vehicle category.
- Differentiates vehicle types (Car and Motorcycle) to apply the correct pricing model.

### 2. Real-Time Parking Slot Allocation and Monitoring
- Automatically identifies and assigns available parking slots to incoming vehicles.
- Encapsulates slot occupancy status (Available or Occupied) and updates availability instantly upon vehicle entry or exit.
- Displays an overview of total, occupied, and remaining parking slots.

### 3. Automated Entry and Exit Timestamp Tracking
- Records the exact date and time of vehicle check-in.
- Captures check-out timestamps to determine the elapsed parking duration in hours and minutes.

### 4. Dynamic and Polymorphic Fee Calculation
- Computes parking charges using vehicle-specific rate algorithms through polymorphic method calls (`getRate()`).
- Automatically handles tiered or flat hourly rates depending on the vehicle classification.

### 5. Vehicle Release and Slot Recycling
- Safely clears assigned parking slots upon successful checkout.
- Makes released parking slots immediately available for new vehicles.

### 6. Digital Receipt and Transaction Summary Generation
- Generates a formatted digital receipt containing:
  - Vehicle plate number
  - Vehicle type
  - Assigned parking slot
  - Time in and time out
  - Total elapsed parking duration
  - Applied parking rate
  - Final bill amount

## Technologies Used

### Programming Language
- Java (JDK 8 / 11 / 17 or higher)

### Core Java APIs and Packages

| Package / API | Purpose |
|---|---|
| `java.util.Scanner` | Console input processing for administrative and user interactions |
| `java.time` (`LocalDateTime`, `Duration`) | Recording check-in/check-out timestamps and calculating elapsed parking duration |
| `java.util` (`List`, `ArrayList`, `Arrays`) | Managing parking slots, active parking sessions, and vehicle records |

### Development Environments
- Visual Studio Code
- IntelliJ IDEA
- Apache NetBeans
- Eclipse

### Version Control and Repository Hosting
- Git
- GitHub

## Object-Oriented Programming (OOP) Concepts Demonstrated

### 1. Encapsulation
A `ParkingSlot` keeps its occupancy status private. The program changes that status through `assign()` and `release()` methods rather than editing it directly from a GUI screen.

### 2. Abstraction
A `Vehicle` class defines the information and behavior shared by parked vehicles, such as a plate number and a method for obtaining the applicable parking rate.

### 3. Inheritance
`Car` and `Motorcycle` extend the `Vehicle` class, allowing them to reuse its plate-number handling and shared properties.

### 4. Polymorphism
During checkout, the fee calculator calls `vehicle.getRate()`. The car or motorcycle implementation supplies the appropriate rate, allowing one checkout process to handle different vehicle types.

## Installation and Setup

### Requirements
- Java Development Kit (JDK) 25 or higher
- Apache NetBeans IDE
- Git

### 1. Clone the Repository

Open a terminal and execute:

```bash
git clone https://github.com/mulingtapangashley-code/OOP-SMARTPARK.git