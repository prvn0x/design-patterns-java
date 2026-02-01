# Builder Design Pattern

## Overview

The Builder pattern constructs complex objects step by step. It separates the construction of a complex object from its representation, allowing the same construction process to create different representations.

## Problem Statement

Creating objects with many parameters becomes problematic:
- Telescoping constructor anti-pattern (too many constructors)
- Hard to read code with many parameters
- Difficult to manage optional parameters
- Easy to make mistakes with parameter order
- Immutability is hard to achieve

## Solution

The Builder pattern solves this by:
1. Creating a separate Builder class
2. Setting properties one at a time with fluent interface
3. Building the final object with a `build()` method
4. Ensuring object immutability

## UML Structure

```
Product
   ^
   |
Builder (interface)
   |
ConcreteBuilder
   |-- setPartA()
   |-- setPartB()
   |-- build() → Product
```

## Implementation Example

```java
public class User {
    // Required parameters
    private final String firstName;
    private final String lastName;

    // Optional parameters
    private final int age;
    private final String phone;
    private final String address;

    private User(UserBuilder builder) {
        this.firstName = builder.firstName;
        this.lastName = builder.lastName;
        this.age = builder.age;
        this.phone = builder.phone;
        this.address = builder.address;
    }

    // Static nested Builder class
    public static class UserBuilder {
        // Required parameters
        private final String firstName;
        private final String lastName;

        // Optional parameters - initialized to default values
        private int age = 0;
        private String phone = "";
        private String address = "";

        public UserBuilder(String firstName, String lastName) {
            this.firstName = firstName;
            this.lastName = lastName;
        }

        public UserBuilder age(int age) {
            this.age = age;
            return this;
        }

        public UserBuilder phone(String phone) {
            this.phone = phone;
            return this;
        }

        public UserBuilder address(String address) {
            this.address = address;
            return this;
        }

        public User build() {
            return new User(this);
        }
    }
}

// Usage
User user = new User.UserBuilder("John", "Doe")
                .age(30)
                .phone("123-456-7890")
                .address("123 Main St")
                .build();
```

## When to Use

- Object has many parameters (more than 4-5)
- Many optional parameters exist
- You want immutable objects
- Object creation is complex with multiple steps
- Different representations of an object are needed

## Benefits

1. **Readable Code** - Fluent interface makes code easy to read
2. **Immutability** - Final fields ensure thread safety
3. **No Telescoping Constructors** - Avoids multiple constructor overloads
4. **Flexible** - Can create different representations
5. **Named Parameters** - Method names clarify what's being set

## Real-World Use Cases

- **StringBuilder/StringBuffer** - Building strings efficiently
- **HTTP Clients** - Building complex HTTP requests
- **UI Components** - Building complex dialogs or forms
- **SQL Queries** - Query builders in ORMs
- **Document Builders** - Creating complex documents (PDF, XML)
- **Configuration Objects** - App settings with many options

### Examples in Libraries

```java
// StringBuilder
StringBuilder sb = new StringBuilder()
    .append("Hello")
    .append(" ")
    .append("World");

// OkHttp Request Builder
Request request = new Request.Builder()
    .url("https://api.example.com")
    .header("Authorization", "Bearer token")
    .post(body)
    .build();

// Retrofit API Builder
Retrofit retrofit = new Retrofit.Builder()
    .baseUrl("https://api.example.com")
    .addConverterFactory(GsonConverterFactory.create())
    .build();
```

## Builder vs Constructor

| Aspect | Constructor | Builder |
|--------|------------|---------|
| Readability | Poor with many params | Excellent |
| Optional params | Multiple overloads needed | Easy to handle |
| Immutability | Difficult to achieve | Natural fit |
| Parameter order | Must remember order | Named methods |
| Validation | In constructor | In build() method |

## How to Run

```bash
# Navigate to the directory
cd "Builder Design Pattern/src"

# Compile
javac *.java

# Run
java Main
```

## Variations

### 1. Fluent Builder (Chaining)
Most common - returns `this` from each method

### 2. Step Builder
Forces specific order of setting properties

### 3. Director
Separate class that knows how to build specific configurations

## Key Takeaways

- Separates construction from representation
- Perfect for objects with many parameters
- Enables immutability and thread safety
- Fluent interface improves readability
- One of the most useful creational patterns
- Used extensively in modern Java libraries
