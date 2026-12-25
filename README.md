# dcit201-assignment1-java-22492043
Name: Carmichael Ntim                                         Student Id: 22492043
Github repository link: https://github.com/Car-code25/dcit201-assignment1-java-22492043

Question1
The MomoWallet class contains all the attributes and methods that are associated with any object created from that class. It also contains getters which makes it possible to retrieve data stored under the attributes of each object.
To run question 1, create momoWallet objects. To use any of the methods on an object(getMaskedPhone(), withdraw(), deposit(), changePin(), getPhoneNumber() , getOwnerName() , getTransactionCount()), use the format objectname.method(). To run the program, click on the green play button at the top next to the debugg logo.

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


