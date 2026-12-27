# dcit201-assignment1-java-22492043
Name: Carmichael Ntim                                         Student Id: 22492043
Github repository link: https://github.com/Car-code25/dcit201-assignment1-java-22492043

Question1
cd Question1
javac *.java
java WalletTest

Output of Question1
Available balance:18000.0
Invalid pin or Invalid amount entered
Available balance:70000.0
Invalid pin or Invalid amount entered
Your pin has been reset to: 1125
Phone number: 0567898768
Phone number: 0204987397

There is no setBalance() and getPin() due to the following reasons:
setBalance would allow anyone to change the balance of customers without authorization. This would give people the chance to fraud customers by giving them fake balances.

getPin() would allow people to retrieve the pin of customers without authorization, giving them access to the money of customers, and allowing them to make unauthorized transactions with the customer's account.

If balance where to be public, this would allow people to access the balance information of customers directly. This will then lead people to get information on customer's balance in an unauthorized manner.



Question 2
cd Question2
javac *.java
java VehicleTest

Output of Question2
Reg: GR-4567-45 | Capacity:20 | Route: Kasoa
Reg: GR-4578-12 | Capacity:4 | Aircondition status: true
Reg: GR-2345-11 | Capacity:30 | Company name: STC
Reg: GR-3434-90 | Capacity:20 | Company name: GHANA BUSES LTD
Fare:58.0
Fare:56.0
Fare:41.0
Fare:69.0

Vehichle
    |
------------------
|          |      |
Trotro     Taxi   IntercityBus
                    |
                    VipBus

'getRegistrationNumber()' cannot override 'getRegistrationNumber()' in 'Vehicle'; overridden method is final
    
The final keyword prevents a method from being overridden by subclasses.

Since getRegistrationNumber() is declared final in Vehicle, subclasses such as Taxi cannot provide their own implementation.

This ensures that all vehicle types use the original method defined in the parent class.

Remember to remove the attempted overriding method after demonstrating the error so that your actual project compiles.

Question 3
cd Question3
javac *.java
java PayrollTest

Output of Question 3
Staff Id: EMP001 Name: John Role: HourlyPay: 2500.0
Staff Id: EMP002 Name: Peter Role: CommissionPay: 3000.0
Staff Id: EMP003 Name: David Role: InternPay: 1200.0
Total Payroll: GHS 6700.0
Bonus (10%): GHS 250.0
Bonus (15%): GHS 375.0
Hourly employee worked 180.0 hours.
Commission employee sold 5000.0
Employee is on a fixed amount.

Compile-time polymorphism occurs through method overloading.

Run-time polymorphism occurs through method overriding.

Although the array is declared as Employee[], it can store objects belonging to subclasses of Employee.

When toString() calls getRole() and calculatePay(), Java uses dynamic method dispatch to execute the appropriate overridden methods belonging to each object's actual class.

This allows every employee to display the correct role and calculate their respective pay.
Notification is an abstract class because it represents a general notification rather than a specific notification channel.

It provides common fields and methods shared by all notification types. However, methods such as getChannel(), isValidRecipient() and getCost() require different implementations depending on the notification type.

Making Notification abstract prevents it from being instantiated directly and ensures that its subclasses provide implementations of the required abstract methods

I used AI to aid in debugging and determining the correct syntax.

