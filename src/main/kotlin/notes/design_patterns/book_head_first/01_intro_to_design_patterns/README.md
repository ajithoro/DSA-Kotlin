Design principles

1. Identify the aspects of your application that vary and separate them from what stays the same.
    - Take what varies and "encapsulate" it so it won't affect the rest of your code. the result? Fewer
   unintended consequences, from code changes and more flexibility in your system!
2. Program to an interface, not an implementation.
    - From now on the Duck behaviours will live in a separate class - a class that implements a particular
   behaviour interface. That way, the Duck classes won't need to know any of the implementation details
   for their own behaviours.
3. Favor composition over inheritance.

The Strategy Pattern defines a family of algorithms, encapsulates each one, and makes them interchangeable.
Strategy lets the algorithm vary independently, from clients that use it.

OO Basics

1. Abstraction
2. Encapsulation
3. Polymorphism
4. Inheritance

OO Principles

1. Encapsulate what varies.
2. Favor composition over inheritance.
3. Program to interfaces, not implementation.

OO Patterns

1. Strategy - defines a family of algorithms, encapsulate each one, and makes them interchangeable. Strategy 
    lets the algorithm vary independently, from clients that use it.
