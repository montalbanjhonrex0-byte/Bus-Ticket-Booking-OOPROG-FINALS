# Bus Ticket Booking System

A Java console program (text only) for a provincial bus company.
Trip: **Cebu South Bus Terminal to Oslob**.

## Members
| Student | Role |
|---|---|
| Jhon Rex P. Montalban (Student A) | Seat, RegularSeat, VipSeat, Trip, README, class diagram |
| Ella Mae G. Bulaybulay (Student B) | Bookable, BookingApp |

Course: IT-OOPROG21  |  Section: ________

## Features
- View the trip and see which seats are Open or Booked
- Book one or more seats in one transaction
- Seats that are already booked or do not exist are rejected
- Seat numbers work in any letter case and with extra spaces (a1, " V1 ")
- Print a ticket summary with the seat numbers and the total fare
- The menu repeats until the user chooses Exit
- Wrong menu input does not crash the program

Fares: Regular seat = PHP 250.00, VIP seat = PHP 400.00

## OOP concepts used
| Concept | Where |
|---|---|
| Classes and constructors | Seat, RegularSeat, VipSeat, Trip |
| Encapsulation | Private fields in Seat and Trip, used through methods |
| Inheritance and abstraction | abstract Seat, with RegularSeat and VipSeat; abstract getPrice() |
| Polymorphism | Seat[] array in Trip; loop calls displayInfo() on each seat |
| Interface | Seat implements Bookable; used as `Bookable b = seat;` |

## Files
| File | Owner |
|---|---|
| Bookable.java | Bulaybulay |
| Seat.java | Montalban |
| RegularSeat.java | Montalban |
| VipSeat.java | Montalban |
| Trip.java | Montalban |
| BookingApp.java | Bulaybulay |
| README.md (with class diagram) | Montalban |

## How to run
Put all .java files in one folder, then:

```
javac *.java
java BookingApp
```

## Class diagram
```mermaid
classDiagram
    class Bookable {
        <<interface>>
        +book() boolean
        +cancel() boolean
    }
    class Seat {
        <<abstract>>
        -seatNumber String
        -booked boolean
        +getSeatNumber() String
        +isBooked() boolean
        +getPrice()* double
        +getSeatType()* String
        +book() boolean
        +cancel() boolean
        +displayInfo() void
    }
    class RegularSeat
    class VipSeat
    class Trip {
        -route String
        -date String
        -time String
        -seats Seat[]
        +displayTrip() void
        +findSeat(String) Seat
        +createSampleTrip()$ Trip
    }
    class BookingApp
    Bookable <|.. Seat
    Seat <|-- RegularSeat
    Seat <|-- VipSeat
    Trip "1" o-- "many" Seat
    BookingApp ..> Trip
```

## Contributions and help
- Montalban: Seat.java, RegularSeat.java, VipSeat.java, Trip.java, README.md
- Bulaybulay: Bookable.java, BookingApp.java
- AI help: Montalban's part was written with help from an AI assistant (Claude), following the shared contract in the project document. Montalban reviewed the code and can explain it.
- No outside libraries. Only the Java standard library.
