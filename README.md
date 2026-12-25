# dcit201-assignment1-java--studentID-22442322

QUESTION 2: VEHICLE INHERITANCE

Class Hierarchy:

                 Vehicle
                    |
        -------------------------
        |          |            |
      Trotro      Taxi     IntercityBus
                               |
                             VipBus
## Question 3: Polymorphism

### Compile-time Polymorphism
Compile-time polymorphism is demonstrated through method overloading in the Payroll class.

The calculateBonus() method has two versions:
- calculateBonus(Employee e) calculates a 10% bonus.
- calculateBonus(Employee e, double percent) calculates a bonus using a specified percentage.

### Run-time Polymorphism
Run-time polymorphism is demonstrated through method overriding.

HourlyEmployee, CommissionEmployee and Intern override methods inherited from Employee, such as calculatePay() and getRole().

### Employee Array
The Employee[] array stores different types of employee objects.

When the program prints each employee, Java uses the actual object's overridden getRole() and calculatePay() methods through dynamic method dispatch.

This allows each employee to display the correct role and salary even though they are stored in the same Employee[] array.
## Question 2: Final Method Demonstration

### Attempt to Override getRegistrationNumber()

The getRegistrationNumber() method in Vehicle is declared final.

When I attempted to override it in Taxi, the compiler produced an error:

getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle.
Overridden method is final.

This happens because a final method cannot be overridden by a subclass. It protects the original implementation in the parent class.