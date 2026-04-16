# 🐾 Animal Inheritance System (Java OOP Project)

---

📌 Project Overview 
This project is a Java Object-Oriented Programming (OOP) system that models a wildlife learning center. It demonstrates key OOP principles such as inheritance, encapsulation, method overriding, polymorphism, and runtime type checking using `instanceof`.

The system represents animals using a class hierarchy where each class inherits from a more general parent class and adds its own unique behavior.

---

🧱 Class Hierarchy

Animal → Mammal → Dog → PoliceDog (Bonus Level)  
Animal → Bird  
Mammal → Cat

---

🎯 OOP Concepts Demonstrated

---

🤖 Inheritance
The project uses the `extends` keyword to create a hierarchy of classes. Child classes inherit properties and behaviors from parent classes, allowing code reuse and logical organization.

---

🤖 Use of `super`
The `super` keyword is used to call parent class constructors and initialize inherited attributes.

It is used in:
- Mammal → Animal constructor
- Dog → Mammal constructor
- Cat → Mammal constructor
- Bird → Animal constructor
- PoliceDog → Dog constructor

---

🛠️ Method Overriding
Method overriding allows child classes to provide their own specific implementation of inherited methods.

Overridden methods include:
- `makeSound()` → Dog, Cat, PoliceDog
- `move()` → Mammal, Bird
- `displayInfo()` → Dog

This ensures each animal behaves according to its real-world characteristics.

---

🔹 IS-A Relationships
The program models real-world relationships using inheritance:

- 🐶 Dog IS-A Mammal
- 🐶 Dog IS-A Animal
- 🐱 Cat IS-A Mammal
- 🐘 Mammal IS-A Animal
- 🐦 Bird IS-A Animal
- 👮 PoliceDog IS-A Dog, Mammal, and Animal

---

🔹 instanceof Checks
The `instanceof` operator is used to test object type relationships at runtime.

It demonstrates that:
- Dog is an Animal → true
- Dog is a Mammal → true
- PoliceDog is a Dog → true
- Cat is not a Dog → false
- Bird is not a Mammal → false

These results confirm correct inheritance behavior in the system.

---

🚀 **Project Features**
- 🔒 Encapsulation using private fields and getters/setters
- 🧬 Multi-level inheritance hierarchy
- 🔁 Method overriding for specialized behavior
- 🧠 Polymorphism using parent references
- 🔍 Runtime type checking using `instanceof`
- ⭐ Bonus class: PoliceDog with advanced behavior

---

🐾 **Example Behavior**
- Animals produce different sounds based on their type
- Movement varies (walking, flying, running)
- Each animal has unique actions like fetching, scratching, or laying eggs

---

📚 **Learning Outcomes**
- Understanding inheritance using `extends`
- Using `super` for constructor chaining
- Implementing method overriding correctly
- Understanding IS-A relationships
- Applying polymorphism in real scenarios
- Using `instanceof` for type checking

---

📷 Screenshot Evidence

![Screenshot1](images/Screenshot1.png)
![Screenshot2](images/Screenshot2.png)
![Screenshot3](images/Screenshot3.png)

👨‍💻 **Author**

Griffins Kyei