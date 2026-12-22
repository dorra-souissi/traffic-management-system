# Distributed Traffic Management System

## About the Project

This project is a Distributed Traffic Management System developed using Java. It simulates the management of vehicle traffic across three different routes: A, B, and C.

The system uses a Client-Server architecture. Each client sends the number of vehicles on a specific route to the server. The server collects the information and controls the traffic lights to organize vehicle movement.

## Main Features

- Manage three traffic routes: A, B, and C.
- Receive vehicle information from clients.
- Validate route names and vehicle counts.
- Communicate between clients and the server using Java Sockets.
- Handle client connections using Threads.
- Control traffic lights with three states: RED, GREEN, and YELLOW.
- Allow a limited number of vehicles to pass during each green-light period.
- Manage traffic-light transitions to organize vehicle movement.

## System Architecture

The project contains the following main components:

- **TrafficClient:** Sends route information and the number of vehicles to the server.
- **TrafficServer:** Receives information from the three routes and starts the traffic simulation.
- **TrafficSensor:** Stores vehicle information and prepares messages exchanged between clients and the server.
- **TrafficController:** Manages vehicle movement and controls traffic-light timing.
- **TrafficLight:** Controls and displays the traffic-light states for the three routes.

## Technologies

- Java
- Java Sockets
- Client-Server Architecture
- Multithreading
- Synchronization
- ConcurrentHashMap

## How to Run the Project

1. Compile the Java source files.
2. Start the `TrafficServer` class.
3. Run `TrafficClient` three times.
4. For each client, choose a route (A, B, or C) and enter the number of vehicles.
5. The server receives the information and starts the traffic simulation.

## Project Type

Academic Distributed Systems Project.

## Authors

- **Dorra Souissi**
- **Aya Hammami**

Software Engineering and Information Systems Students.
