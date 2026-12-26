# Elevator System - Low Level Design (Java)

I built this project while exploring commonly asked Low Level Design interview questions. Elevator System LLD is one of those questions that comes up quite often, and I wanted to understand the scheduling algorithms behind it rather than just implement the basic entities and classes.

My primary focus in this implementation was on two things:

1. Elevator request scheduling.
2. Selecting the nearest elevator for an incoming request.

The rest of the system is implemented at a higher level to connect these components and demonstrate how they interact.

## 1. Elevator Scheduling Algorithm

This is the part I spent most of my time thinking about and implementing.

Instead of maintaining a single queue of requests, I used three data structures:

- **UP Min Heap:** Stores floors that need to be visited while moving UP. The smallest floor is served first.
- **DOWN Max Heap:** Stores floors that need to be visited while moving DOWN. The largest floor is served first.
- **Deferred Queue:** A normal FIFO queue that stores source and destination floors for requests that cannot be served in the current sweep.

### How it works

Whenever a passenger selects a destination, the system determines the requested direction using the source and destination floors.

Based on the elevator's current direction and position:

- If the request is in the same direction and the pickup floor is ahead, both source and destination floors are added to the corresponding heap.
- If the elevator has already passed the pickup floor, the request is added to the deferred queue.
- If the request is in the opposite direction, both floors are added to the corresponding directional heap.

The elevator continues serving requests in its current direction.

Once the current sweep is completed, the deferred requests are transferred back into their respective directional heap, and the elevator changes direction.

This allows the elevator to complete its current sweep without unnecessarily changing direction every time a new request arrives.

### Repositioning

There can be situations where an elevator is selected for a request but is physically on the other side of the passenger's source floor.

For example:
- Elevator is at floor 8.
- Passenger is at floor 4.
- Passenger wants to go to floor 7.

The elevator first moves DOWN to floor 4 without picking up the passenger. It then changes direction, picks up the passenger and travels UP to floor 7.

This empty movement is referred to as repositioning.

## 2. Nearest Elevator Selection Strategy

The second important part is deciding which elevator should handle an incoming request.

I implemented a `NearestStrategy` that considers:

- Current floor of each elevator.
- Current movement direction.
- Requested direction.
- Whether the elevator has already passed the passenger's source floor.
- Distance between the elevator and the source floor.

The selection follows these priorities:

1. Prefer the nearest elevator already moving in the requested direction, provided it has not passed the source floor.
2. If no suitable moving elevator is available, select the nearest IDLE elevator.
3. If no IDLE elevator is available, select the nearest available elevator.

The idea is to avoid assigning requests randomly and make elevator allocation dependent on its current state.

## 3. Strategy Design Pattern

I also wanted the elevator selection logic to be extendable.

Instead of implementing the selection algorithm directly inside `ElevatorScheduler`, I created an interface:

`ElevatorSelectionStrategy`

The `NearestStrategy` implements this interface.

This means that if I want to introduce another selection algorithm in the future, I can create a new strategy without modifying the existing scheduler or dispatcher logic.

For example, possible future strategies include:

- Nearest Elevator Strategy
- Least Busy Elevator Strategy
- Direction-Based Strategy

The scheduler only needs to work with the strategy interface.

## 4. High-Level Architecture

The project also contains the following components:

- `Building` - Represents the building and its floors.
- `Floor` - Represents individual floors and their external buttons.
- `ExternalButton` - Accepts passenger destination selections.
- `ExternalButtonDispatcher` - Forwards requests to the scheduler.
- `ElevatorScheduler` - Uses the configured selection strategy to select an elevator.
- `ElevatorController` - Handles request scheduling and elevator movement.
- `ElevatorCar` - Represents the elevator's state and physical movement.

Each elevator controller runs on its own thread, allowing multiple elevators to operate independently.

## 5. Tech Stack

- Java
- Object-Oriented Programming
- Priority Queue (Min Heap and Max Heap)
- Queue (FIFO)
- Multithreading and Synchronization
- Strategy Design Pattern

## Feedback and Suggestions

This is a learning project, and I am still exploring ways to improve the scheduling algorithm.

I'd love to hear your thoughts, suggestions, alternative approaches or edge cases that I might have missed.

Feel free to explore the code and share your feedback!

---
