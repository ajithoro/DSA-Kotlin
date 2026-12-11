Design principles

1. Identify the aspects of your application that vary and separate them from what stays the same.
    - Take what varies and "encapsulate" it so it won't affect the rest of your code. the result? Fewer
   unintended consequences, from code changes and more flexibility in your system!
2. Program to an interface, not an implementation.
    - From now on the Duck behaviors will live in a separate class - a class that implements a 
   particular behavior interface. That way, the Duck classes won't need to know any of the 
   implementation details for their own behaviors.
3. Favor composition over inheritance.
4. Strive for loosely coupled designs between objects that interact.
   - loosely coupled designs allow us to build flexible OO systems that can handle change because they
   - minimize the interdependency between objects.

   The power of loose coupling
   - First, the only thing the subject knows about an observer is that it implements a certain 
   interface ( the observer interface )
   - We can add new observers at any time.
   - We never need to modify the subject to add new types of observers.
   - We can reuse subjects or observers independently of each other.
   - Changes to either the subject or an observer will not affect the other.

The Strategy Pattern defines a family of algorithms, encapsulates each one, and makes them 
interchangeable. Strategy lets the algorithm vary independently, from clients that use it.

OO Basics

1. Abstraction
2. Encapsulation
3. Polymorphism
4. Inheritance

OO Principles

1. Encapsulate what varies.
2. Favor composition over inheritance.
3. Program to interfaces, not implementation.
4. Strive for loosely coupled designs between objects that interact.

OO Patterns

1. Strategy - defines a family of algorithms, encapsulate each one, and makes them interchangeable.
   Strategy lets the algorithm vary independently, from clients that use it.
2. Observer pattern - The observer pattern defines a one-to-many dependency between objects 
   so that when one object changes state, all of its dependents are notified and updated automatically.
   - The observer pattern defines a one-to-many relationship between a set of objects.
   - When the state of one object changes, all of its dependents are notified.
   
   Bullet points
   - The observer pattern defines a one-to-many relationship between objects.
   - Subject updates observers using a common interface.
   - Observers of any concrete type can participate in the pattern as long as they implement the 
   Observer interface.
   - Observers are loosely coupled in tha the subject knows nothing about them, other than that they 
   implement the observer interface.
   - You can pull or push data from the subject when using the pattern (pull is considered more
   correct )
   - The observer pattern is related to Publish/Subscribe pattern, which is more complex situations
   with multiple subjects and/or multiple message types.
   - The observer pattern is commonly used pattern, and we will see it again when we learn about
   Model-View-Controller.
