# HospitalManagementSystem

Java OOP Assignment 2 — Yasin Khan. Console hospital system with fictional sample records.

## Build and run

Requires JDK 11 or newer. From this directory:

```sh
mkdir -p out
javac -d out src/*.java tests/*.java
java -cp out Main
java -cp out HospitalTests
```

In IntelliJ IDEA, open this folder, choose a JDK, mark `src` as Sources Root and `tests` as Test Sources Root, and run Main. No libraries are required.

## Menu and sample IDs

1 lists patients; 2 doctors; 3 departments; 4 appointments; 5 finds a person by ID; 6 adds a patient charge; 7 pays a bill; 8 updates a doctor's specialization; 0 exits. The menu repeats after invalid input. End of input exits safely. Decimal input uses a dot.

On a fresh run, patients are Amina (ID 1), Ali (ID 2, initial balance 5000), Dana (ID 3); doctors are Timur (ID 4), Sara (ID 5), Murat (ID 6). Both constructor types are used. For the billing example choose option 6, ID 2, amount 2000; then option 7, ID 2, amount 3000. Another payment of 5000 is rejected. To demonstrate shared references, update doctor 5 with option 8 and display appointments with option 4.

## OOP design

- Person owns the shared static ID generator, private name and age, and protected id. Invalid constructor values keep Unknown/0 defaults; invalid setters preserve state. There is no ID setter.
- Patient and Doctor directly extend Person; Object is their indirect superclass. Both call super, override displayInfo and toString, access protected id, and read private superclass data through getters.
- A Person array is traversed at startup to demonstrate dynamic dispatch. Billable abstracts addCharge/payBill and Patient implements it.
- Patient has no balance setter. Finite positive charges/payments are validated inside Patient; overpayment and overflow preserve the balance. Monetary constructor defaults are zero, and diagnosis/specialization default to Not assigned.
- Appointment associates existing Patient and Doctor objects. Department aggregates existing doctors and defensively copies its array while preserving doctor identities. Appointment internally creates its private final AppointmentDetails (composition); date/time/room are immutable and nonblank. Invalid detail values use Not assigned.
- Person.summary is a package-private helper called from Appointment in the same default package. Public methods provide access to private state.

## UML and test evidence

![UML class diagram](docs/uml.png)

The UML includes all domain classes, Billable, declared members, visibility, relationship notation and multiplicities. `docs/uml.dot` is editable Graphviz source. The hollow triangle means inheritance/realization, hollow diamond aggregation, filled diamond composition, and solid links association. Person.summary is inherited by Patient.

`tests/HospitalTests.java` runs 17 domain checks; actual output is in `docs/test-results.txt`. It covers ID uniqueness, safe defaults, unchanged invalid setters, charges/payments, overpayment, zero/negative/nonfinite amounts, overflow, live doctor references, composed details, aggregation, display output and interface behavior. `docs/menu-tests.md` records expected and actual outcomes for seven console scenarios. `docs/menu-1.txt` through `docs/menu-7.txt` contain inputs and captured execution output.

Appointment requires existing non-null people and rejects missing references with IllegalArgumentException. Console input uses Scanner checks, without exception-based parsing. This is an in-memory teaching application; changes are not persisted between runs.

## Defense notes

Be ready to explain private/protected/package-private/public, constructor chaining, static IDs, overriding and dynamic dispatch, interface implementation, and the different lifetimes of associated, aggregated and composed objects. The live individual defense must be completed by the student.
