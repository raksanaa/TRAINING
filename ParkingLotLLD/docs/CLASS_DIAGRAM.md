# Class diagram

```mermaid
classDiagram
    class Vehicle {
      <<abstract>>
      -String numberPlate
      -VehicleType vehicleType
    }
    Vehicle <|-- Bike
    Vehicle <|-- Car
    Vehicle <|-- Truck
    class ParkingLot {
      -String name
      -String address
      -List~ParkingFloor~ floors
    }
    class ParkingFloor {
      -int floorNumber
      -List~ParkingSpot~ spots
    }
    class ParkingSpot {
      -String spotId
      -SpotType spotType
      -Vehicle parkedVehicle
      +isAvailable()
      +canFit(vehicle)
      +park(vehicle)
      +removeVehicle()
    }
    class Ticket {
      -String ticketId
      -Vehicle vehicle
      -ParkingSpot parkingSpot
      -LocalDateTime entryTime
    }
    class ParkingLotService {
      -ParkingLot parkingLot
      -Map activeTickets
      +parkVehicle(vehicle)
      +unparkVehicle(ticketId)
      +displayAvailability()
    }
    ParkingLot "1" *-- "many" ParkingFloor
    ParkingFloor "1" *-- "many" ParkingSpot
    ParkingSpot "0..1" --> Vehicle
    Ticket --> Vehicle
    Ticket --> ParkingSpot
    ParkingLotService --> ParkingLot
```

## Main flow
1. Entry: vehicle arrives → service searches floors/spots → compatible free spot is allocated → ticket is created.
2. Exit: ticket ID is supplied → service finds ticket → fee is calculated → spot is released → ticket is removed from active tickets.
