# Bug Tracker Pro

## 📖 Overview
**Bug Tracker Pro** is a robust, Java-based application designed to manage the software development cycles. 
It provides a comprehensive and efficient system for handling tickets, milestones, users and reports.

Built with scalability and maintainability in mind, the system makes use of **Object-Oriented Programming (OOP)** principles,
also featuring a clean separation of concerns and implementing design patterns in order to handle complex application logic.

---

## 🏗️ Project Structure
The codebase is organized into packages, separating domain entities from processing logic and input/output handling.

```text
├──main
│    ├── App                    # Application entry point
│    ├── entities               # Domain models & application database
│    │   ├── Workflow           # Main database (Singleton pattern)
│    │   ├── comments           # Comment entities
│    │   ├── milestones         # Milestone models (Builder pattern)
│    │   ├── tickets            # Ticket entities (Factory & Builder patterns)
│    │   └── users              # User entities (Factory pattern)
│    ├── enums                  # Domain enumerations
│    └── processing             # Core application logic & processing
│        ├── CommandRunner      # Main execution loop & flow control
│        ├── Utils              # Helper utilities
│        ├── commands           # Command handlers (Command pattern)
│        ├── search             # Searching algorithms (Strategy pattern)
│        ├── reports            # Reporting system (Visitor pattern)
│        ├── notifications      # Notifications system (Observer pattern)
│        ├── io                 # JSON input/output handlers
│        └── exceptions         # Custom exceptions
├──fileio                       # POJOs for JSON data mapping
```

---

## 🎨 Design Patterns
The application relies heavily on design patterns to allow for flexible extension and application logic separation. 
Below is a breakdown of the patterns used:

1. **Singleton** 
   - *Implementation*: 
     - `main.entities.Workflow` (Concrete singleton)
   - *Description*: 
     - Ensures that a single, centralized instance of the application database exists throughout the execution cycle. 
     - It acts as the main data source for all stored entities.

2. **Command**
   - *Implementation*: 
     - `main.processing.commands.Command` (Abstract base class)
     - `main.processing.commands.CommandInvoker` (Invoker)
     - `commands/concrete` (Concrete commands)
   - *Description*: 
     - Encapsulates every user request as a distinct command object that contains all the information about the request.
     - The invoker triggers the command in order for it to be executed.
     - Each concrete command manages its own permission checks and execution.

3. **Visitor**
   - *Implementation*:
     - Ticket:
       - `main.processing.reports.visitors.ticketvisitors.TicketElement` (Element interface)
       - `main.processing.reports.visitors.ticketvisitors.TicketVisitor` (Visitor interface)
       - `main.processing.reports.visitors.ticketvisitors.concrete` (Concrete visitors)
     - Developer:
       - `main.processing.reports.visitors.developervisitors.DeveloperElement` (Element interface)
       - `main.processing.reports.visitors.developervisitors.DeveloperVisitor` (Visitor interface)
       - `main.processing.reports.visitors.developervisitors.PerformanceVisitor` (Concrete visitor)
   - *Description*: 
     - Used in the reporting system to perform complex calculations using tickets and developers in order to create the report. 
     - Separates the report computing algorithms from the reports on which they operate.

4. **Observer**
   - *Implementation*: 
     - `main.processing.notifications.Publisher` (Publisher interface)
     - `main.processing.notifications.Subscriber` (Subscriber interface)
     - `main.processing.notifications.NotificationsPublisher` (Concrete publisher)
   - *Description*:
     - Defines a subscription mechanism where developers automatically receive updates when specific events occur. 
     - The publisher is the one responsible to notify its subscribers when an event has occured.

5. **Strategy**
   - *Implementation*: 
     - `main.processing.search.SearchingStrategy` (Strategy interface)
     - `main.processing.search.SearchingContext` (Context)
     - `main.processing.search.concrete` (Concrete strategies)
   - *Description*: 
     - Allows the application to switch between different search algorithms:
       - searching for Developers
       - searching for Tickets
     - The searching algorithm is chosen dynamically at runtime based on the provided request.

6. **Builder**
   - *Implementation*:
     - Milestone:
       - `main.entities.milestones.builder.MilestoneDirector` (Director)
       - `main.entities.milestones.builder.MilestoneBuilderTemplate` (Builder interface)
       - `main.entities.milestones.builder.MilestoneBuilder` (Concrete builder)
     - Ticket:
       - `main.entities.tickets.builder.Director` (Director)
       - `main.entities.tickets.builder.TicketBuilder` (Builder interface)
       - `main.entities.tickets.builder.concrete` (Concrete builders)
   - *Description*: 
     - Manages the construction of complex objects like Tickets and Milestones step-by-step. 
     - Ensures that objects are created in a valid way.
     - Simplifies the instantiation process for objects with many optional parameters.

7. **Abstract Factory**
   - *Implementation*:
     - Ticket:
       - `main.entities.tickets.factory.TicketFactory` (Abstract factory interface)
       - `main.entities.tickets.factory.concrete` (Concrete factories)
     - User:
       - `main.entities.users.factory.UserFactory` (Abstract factory interface)
       - `main.entities.users.factory.concrete` (Concrete factories)
   - *Description*: 
     - Provides a simplified interface for creating concrete objects.
     - Allows the client to request a "User" or a "Ticket" without needing to know the specific class details.

---

## 🚀 Getting Started

### Prerequisites
- Java Development Kit (JDK) 11 or higher.
- Maven or Gradle (for dependency management).

### Installation & Execution
- Clone the repository (or unzip the archive).
- Navigate to the project root.
- Compile the project using your preferred IDE or the command line.
- Run the application via the main.App class.

The application processes 2 JSON input files containing user data and command sequences, then exports the results to a JSON output file.
```bash
  java main.App -in input.json -out output.json
```
