# SMART PARKING MANAGEMENT AND VEHICLE MONITORING SYSTEM
Project Title:
Smart Parking Management and Vehicle Monitoring System
Project Description:
Finding an available parking space is challenging, especially during school days when many students bring their own vehicles. Students with cars and motorcycles sometimes spend extra time looking for an available parking 
space before going to their classes. At the same time, parking personnel need to monitor the vehicles entering and leaving the parking area, check available slots, and collect the correct parking fees. When these tasks are handled manually, confusion, delays, and mistakes in recording vehicle information may occur.
To address this situation, our team proposes the Smart Parking Management and Vehicle Monitoring System. This system will help parking personnel manage the parking area more organized and efficient way. Authorized personnel will be able to log in, register vehicles, identify whether the vehicle is a car or motorcycle, and assign an available parking slot. The system will also record the time when a vehicle enters and leaves the parking area, calculate the parking fee based on the vehicle type, and generate a receipt for every transaction.
Through this proposed system, we aim to make parking management easier for personnel, reduce the time students spend looking for parking spaces, and provide a more organized way of handling vehicle records and parking payments.

Problem being addressed:
During busy school hours, students may spend time searching for a parking space because they do not know which slots are available. Manual records also make it difficult for parking personnel to connect each vehicle to its slot, entry time, and payment. For example, if a departure is not recorded, personnel may turn away a driver even though a suitable space is free.
Project Objective:
To develop a Java-based Smart Parking Management and Vehicle Monitoring system, which would make parking more efficient and easier to manage by automatically registering vehicles, checking the availability of parking slots, calculating time spent and generating bills for the parking services rendered.

Target users:
Parking Personnel - Log in, register vehicles, assign parking slots, monitor parking availability, record vehicle entry and exit, calculate parking fees, and generate receipts.
Vehicle owners/drivers - Provide their vehicle information, receive their assigned parking slot, and obtain a receipt containing their parking transaction details.


Main Features:
1. ‎Vehicle Registration and Classification: · ‎Registers incoming vehicles by capturing essential details such as license plate number and vehicle category. · ‎Differentiates vehicle types (Car vs. Motorcycle) to apply the correct pricing model. ‎ 
1. ‎Real-Time Parking Slot Allocation and Monitoring: · ‎Automatically identifies and assigns available parking slots to incoming vehicles. · ‎Encapsulates slot occupancy status (Available vs. Occupied) and updates availability instantly upon vehicle entry or exit. · ‎Displays an overview of total, occupied, and remaining parking slots. ‎ 
1. ‎Automated Entry & Exit Timestamp Tracking: · ‎Records the exact date and time of vehicle check-in. · ‎Captures check-out timestamps to determine the exact elapsed parking duration (hours/minutes). ‎ 
1. ‎Dynamic and Polymorphic Fee Calculation: · ‎Computes parking charges using vehicle-specific rate algorithms via polymorphic method calls (getRate()). · ‎Automatically handles tiered or flat hourly rates depending on the vehicle classification. ‎ 
1. ‎Vehicle Release and Slot Recycling: · ‎Safely clears assigned parking slots upon successful checkout, making them immediately available for new vehicles. ‎ 
1. ‎Digital Receipt and Transaction Summary Generation: · ‎Generates a formatted digital receipt detailing the vehicle plate number, vehicle type, assigned slot, time in/time out, total elapsed duration, applied rate, and final bill amount.
Technologies used:
· ‎Programming Language: Java (JDK 8 / 11 / 17 or higher) 
· ‎Core Java APIs & Packages: · ‎java.util.Scanner – Console input processing for administrative and user interactions. 
· ‎java.time (LocalDateTime, Duration) – Accurate recording of check-in/check-out timestamps and elapsed parking duration calculations. 
· ‎java.util (List, ArrayList, Arrays) – In-memory collection and management of parking slots, active parking sessions, and vehicle records. 
· ‎Development Environments (IDEs): Visual Studio Code / IntelliJ IDEA / Apache NetBeans / Eclipse 
· ‎Version Control & Repository Hosting: Git & GitHub
Team Members and Roles:

Name	Role
Marundan, Hannah Nicole M.	Front-End Developer
Mulingtapang, Faith Ashley E.	Back-End Developer
Vinas, Angel Joyce L.	Technical Writer

OOP concepts demonstrated:
Encapsulation: A ParkingSlot keeps its occupancy status private. The program changes that status through assign() and release() rather than editing it directly from a GUI screen.
Abstraction: A Vehicle class defines the information and behavior shared by parked vehicles, such as a plate number and a method for obtaining the applicable rate.
Inheritance: Car and Motorcycle extend Vehicle, reusing its plate-number handling.
Polymorphism: During checkout, the fee calculator calls vehicle.getRate(). The car or motorcycle implementation supplies the appropriate rate, allowing one checkout process to handle both types.

Instructions for running the program:
Requirement: Java Development Kit (JDK) 25 or higher.
Download the project repository and open a terminal in the project's root folder.
Download the repository: 
git clone https://github.com/mulingtapangashley-code/OOP-SMARTPARK.git cd OOP-SMARTPARK
Open the project in NetBeans IDE.
1.Launch Apache NetBeans IDE.
2.Select File → Open Project.
3.Locate and select the extracted OOP-SMARTPARK folder.
4.Wait for the project to load.

Compile the source files.
In NetBeans, right-click the project and select:

Clean and Build
Run the program
The SmartPark graphical user interface can be launched using the configured main class:
Java -cp build/classes smartpark.SmartParkFrame


Alternatively, in NetBeans:
1.Right-click the OOP-SMARTPARK project.
2.Select Run.
3.The SmartPark application will launch.
Note: Make sure JDK 25 is properly configured in NetBeans before building and running the program.
Sample screenshots:













Known limitation:
1.The program doesn't save registered vehicles permanently, they disappear once the program closes.
2.The system will not support online parking reservations or advance booking of parking spaces 
3.The system will not use cameras, sensors, or automatic license plate recognition to identify vehicles.
4.The system will not support online payments or electronic payment transactions. Parking fees will be recorded through the system's transaction and receipt functions.

Future improvements:
Develop a website or mobile application that allows users to reserve parking spaces in advance.
Add payment options such as GCash, Maya, and credit or debit cards for more convenient transactions.
Implement a more advanced database system to improve data storage, security, backup, and retrieval.
Project Contributors:

Name	GitHub
Marundan, Hannah Nicole M.	@mhannah-hue
Mulingtapang, Faith Ashley E.	@mulingtapangashlet-code
Vinas, Angel Joyce L.	@gelskiii









