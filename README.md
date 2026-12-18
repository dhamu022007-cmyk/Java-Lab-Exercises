# Java Lab Exercises

Java programs from my Semester 3 CSE lab. Each program has its own folder containing the `.java` file and a recorded sample run.

## Contents
| Folder | Topics | Programs |
|--------|--------|----------|
| Ex01_Control_Statements | Decision making, sequential and looping programs | Decision, Sequential, Looping |
| Ex02_Arrays_and_Strings | Arrays, strings, matrix multiplication, duplicates | ArrayPrograms, StringPrograms, MulMat, FirstCase, Duplicate, Student |
| Ex03_Classes_and_Objects | Classes, objects and constructors | CircleMain, StudentMain, ComplexMain, DataMain, EmployeeMainEx3, BankMain |
| Ex04_Inheritance_and_Polymorphism | Inheritance, overriding, packages | EmployeeMainEx4, FoodDeliveryApp, Finance, RentalSystem, VehicleMain, CabMain, PatientMain |
| Ex05_Interfaces_and_Abstract_Classes | Interfaces and abstract classes | ShapeMain, ShapeAbstractMain, BankSystemApp, LibraryApp |
| Ex07_JDBC_Student_Registration | Swing GUI form with JDBC (Oracle) | SRF |
| Ex09_Multithreading | Threads, synchronization, producer-consumer | DigitalClockApp, PrimeFact, PrimeSquare, ProducerConsumer, TrafficSignalApp |
| Ex10_Collections | ArrayList, LinkedList, Stack | ArrayMain, ListMain, StackMain |
| Ex11_Generics | Generic methods | ArraySum |

Decision, Sequential, Looping, ArrayPrograms and StringPrograms are menu-driven: each file holds several small programs behind a menu.

## How to run
**Ex01 to Ex05** (no packages). Open a terminal inside a program's folder, then:
```
javac ProgramName.java
java ProgramName
```

**Ex07, Ex09, Ex10, Ex11** (these files start with a `package` line: `registration`, `thread`, `collections`, `generics`). From inside the program's folder:
```
javac -d out ProgramName.java
java -cp out packagename.ProgramName
```
For example, in `Ex10_Collections/ArrayMain`:
```
javac -d out ArrayMain.java
java -cp out collections.ArrayMain
```

## Notes
- `Finance` (Ex04) needs the `Industry` package files, see `Finance_NOTE.txt` in its folder.
- `SRF` (Ex07) needs an Oracle database with a `student1` table and the Oracle JDBC driver (`ojdbc` jar) on the classpath. It connects to `localhost:1539/orcl`. Edit the `DB_URL`, `USER` and `PASS` constants at the top of the file for your own setup.
- `DigitalClockApp` and `TrafficSignalApp` run forever. Press Ctrl+C to stop them.
- There are no Ex06 or Ex08 folders.
