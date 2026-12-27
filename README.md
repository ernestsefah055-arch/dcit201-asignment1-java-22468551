# dcit201-asignment1-java-22468551
Name: Agyapong Ernest Sefah

Student Id:22468551

For the encapsulation, there are no setters because a 
setter will let outside code bypass every business rule in the wallet:
1.Negative, zero, NaN, or infinite balances could be injected directly.

2.PIN verification, overdraft checks, and DAILY_LIMIT (5000.0) could be skipped.

3.balance, withdrawnToday, and transactionCount would easily drift out of sync, breaking audit logs and reconciliation.

All balance changes must instead go through deposit(), withdraw(), and transfer().

There is no getter for pin  to prevent any external person from accessing it from other classes. Pin verification must strictly stay in it's own method

Also, if the balance were public, an external code could arbitrarily drain or set invalid balance.

          INHERITANCE
        Class Hierachy
            Vehicle
           /   |   \
      Trotro Taxi  IntercityBus
                       |
                     VipBus


        Compiler Error
'getRegistrationNumber()' cannot override 'getRegistrationNumber()' in 'Vehicle'; overridden method is final
Why this happens: Vehicle.getRegistrationNumber() is declared final, which locks its implementation so no 
subclass can replace it. That guarantees registration numbers stay consistent across every vehicle type and 
prevents subclasses from accidentally spoofing or altering an identifier.