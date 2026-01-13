# Rescue Animal Management System

## 🎯 Project Overview

Built an object-oriented Java application to manage rescue animal intake, training, and deployment for Grazioso Salvare, a search-and-rescue animal training organization. The system tracks dogs and monkeys through multiple training phases and supports reservation workflows for animal deployment.

## 📊 Key Features

**Animal Management:**
- Intake processing for dogs and monkeys
- Training status tracking (Intake → Phase I-V → In Service)
- Reservation system for available animals
- Comprehensive animal profile management

**Data Tracking:**
- Animal demographics (name, breed/species, gender, age, weight)
- Acquisition details (date, location, country)
- Training status and graduation dates
- Service country assignments
- Monkey-specific attributes (tail length, height, body length, species)

**User Interface:**
- Menu-driven console application
- Input validation and error handling
- Real-time data display and filtering
- User-friendly navigation system

## 🛠️ Technologies & Concepts

**Programming Language:**
- Java (object-oriented programming)

**Core Concepts Demonstrated:**
- Object-oriented design (inheritance, encapsulation, polymorphism)
- Class hierarchies and inheritance (`RescueAnimal` → `Dog`, `Monkey`)
- ArrayList data structures for dynamic collections
- Scanner for user input handling
- Menu-driven application architecture
- Input validation with try-catch error handling
- Method design (mutators/accessors, business logic)

**Design Patterns:**
- Inheritance hierarchy for code reusability
- Encapsulation of animal-specific attributes
- Separation of concerns (Driver, Model classes)

## 🏗️ System Architecture

### Class Structure
```
RescueAnimal (Parent Class)
├── Dog (Child Class)
└── Monkey (Child Class)

Driver (Main Application Controller)
```

### RescueAnimal (Base Class)
**Common Attributes:**
- Name, gender, age, weight
- Acquisition date and location
- Training status
- Reserved status
- Service country

**Methods:**
- Getters and setters for all attributes
- Common functionality for all rescue animals

### Dog (Subclass)
**Specific Attributes:**
- Breed

**Methods:**
- Dog-specific getters and setters
- Inherits all RescueAnimal functionality

### Monkey (Subclass)
**Specific Attributes:**
- Species (Capuchin, Guenon, Macaque, Marmoset, Squirrel monkey, Tamarin)
- Tail length
- Height
- Body length

**Methods:**
- Monkey-specific getters and setters
- Species validation
- Inherits all RescueAnimal functionality

### Driver (Application Controller)
**Responsibilities:**
- Main application loop
- Menu display and navigation
- User input handling and validation
- Dog and monkey intake processing
- Animal reservation management
- Data display and filtering

## 📋 Functional Requirements

### 1. Intake New Dog
- Collect dog information (name, breed, gender, age, weight)
- Record acquisition details (date, location)
- Prevent duplicate entries (name validation)
- Add to dog tracking system
- Set initial status to "intake"

### 2. Intake New Monkey
- Collect monkey information (name, gender, age, weight)
- Record physical measurements (tail length, height, body length)
- Validate species against approved list
- Prevent duplicate entries (name validation)
- Add to monkey tracking system
- Set initial status to "intake"

### 3. Reserve Animal
- Filter available animals (not already reserved)
- Search by animal type and service country
- Update reservation status
- Provide feedback on availability

### 4. Display All Dogs
- List all dogs in system
- Show key attributes and training status
- Filter out reserved animals

### 5. Display All Monkeys
- List all monkeys in system
- Show key attributes including species
- Filter out reserved animals

### 6. Display Available Animals
- Show all unreserved dogs and monkeys
- Filter by training status ("in service" animals only)
- Provide comprehensive availability view

## 💡 Business Value & Use Cases

**Operational Efficiency:**
- Centralized animal tracking system
- Streamlined intake processes
- Real-time availability checking
- Reduced manual record-keeping

**Training Management:**
- Status tracking through training phases
- Graduation date recording
- Performance monitoring capabilities

**Deployment Support:**
- Quick identification of available animals
- Country-specific assignment tracking
- Reservation system prevents double-booking

## 🎯 Training Phases

Animals progress through the following statuses:
1. **Intake** - Initial acquisition, pre-training
2. **Phase I** - Basic training initiation
3. **Phase II** - Intermediate skill development
4. **Phase III** - Advanced training
5. **Phase IV** - Specialized rescue techniques
6. **Phase V** - Final certification preparation
7. **In Service** - Graduated, deployed for rescue operations
8. **Farm** - Retired from training, living at Grazioso Salvare farm

## 📊 Approved Monkey Species

The system supports tracking for the following monkey species:
- Capuchin
- Guenon
- Macaque
- Marmoset
- Squirrel monkey
- Tamarin

Species validation ensures only approved types are entered into the system.

## 🔧 Technical Implementation Details

**Input Validation:**
- Duplicate name checking before intake
- Species validation for monkeys
- Required field enforcement
- Error handling with appropriate user feedback

**Data Structures:**
- `ArrayList<Dog>` for dog collection management
- `ArrayList<Monkey>` for monkey collection management
- Dynamic sizing for scalability

**Menu System:**
- Switch-case structure for option selection
- Input trimming and case-insensitive matching
- Graceful exit handling
- Invalid input feedback

**Code Organization:**
- Modular method design for maintainability
- Clear separation between UI and business logic
- Comprehensive inline documentation
- Descriptive variable naming conventions

## 📁 Project Structure
```
rescue-animal-management-system/
├── RescueAnimal.java    # Base class with common attributes
├── Dog.java             # Dog-specific implementation
├── Monkey.java          # Monkey-specific implementation
├── Driver.java          # Main application controller
└── README.md            # Project documentation
```

## 🚀 Running the Application

**Prerequisites:**
- Java Development Kit (JDK) 8 or higher

**Compilation:**
```bash
javac *.java
```

**Execution:**
```bash
java Driver
```

**Sample Interaction:**
```
Rescue Animal System Menu
[1] Intake a new dog
[2] Intake a new monkey
[3] Reserve an animal
[4] Print a list of all dogs
[5] Print a list of all monkeys
[6] Print a list of all animals that are not reserved
[q] Quit application

Enter a menu selection
```

## 🎓 Object-Oriented Principles Demonstrated

**Inheritance:**
- `Dog` and `Monkey` classes inherit from `RescueAnimal`
- Code reusability through shared attributes and methods
- Specialized behavior in subclasses

**Encapsulation:**
- Private attributes with public getter/setter methods
- Data hiding and controlled access
- Validation logic encapsulated in methods

**Polymorphism:**
- Parent class references can hold child class objects
- Method overriding in subclasses
- Flexible animal type handling

**Abstraction:**
- Complex operations simplified through method interfaces
- Implementation details hidden from users
- Clean separation of concerns

## 💭 Design Decisions

**Why ArrayLists?**
- Dynamic sizing for unknown number of animals
- Easy iteration for searches and displays
- Standard Java Collections API usage

**Why Separate Dog and Monkey Classes?**
- Different physical attributes require different data models
- Future extensibility for additional animal types
- Clear separation of species-specific logic

**Why Menu-Driven Interface?**
- User-friendly for non-technical staff
- Clear workflow guidance
- Easy to extend with additional options

## 🔍 Future Enhancements

**Potential Improvements:**
- Database integration for persistent storage
- Graphical user interface (GUI) with JavaFX or Swing
- Advanced search and filtering capabilities
- Export functionality (CSV, PDF reports)
- Training progress tracking with dates and milestones
- Veterinary health record integration
- Multi-user access with authentication
- RESTful API for web/mobile integration

## 👨‍💻 Author

**Kyle Payne**  
Software Developer | Object-Oriented Programming | Java  
[LinkedIn](https://linkedin.com/in/kyle-payne-68408812a/) | [GitHub](https://github.com/kylepayne0110)

---

*This project demonstrates object-oriented programming principles, inheritance hierarchies, data structure usage, and user interface design for real-world business applications.*
