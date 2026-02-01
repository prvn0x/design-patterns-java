# Proxy Design Pattern

## Overview

The Proxy pattern provides a substitute or placeholder for another object. A proxy controls access to the original object, allowing you to perform something either before or after the request reaches the original object.

## Problem Statement

You need to control access to an object because:
- Object creation is expensive (lazy initialization)
- Object is in different address space (remote proxy)
- Need access control (protection proxy)
- Want to add functionality without changing object (smart reference)
- Need caching (virtual proxy)

## Solution

The Proxy pattern:
1. Creates a proxy class with same interface as real object
2. Proxy holds reference to real object
3. Client interacts with proxy instead of real object
4. Proxy forwards requests after adding extra functionality

## UML Structure

```
Client → Subject (interface)
              ^
              |
         RealSubject
              ^
              |
            Proxy
```

## Types of Proxies

### 1. Virtual Proxy (Lazy Loading)
Delays creation of expensive object until needed

```java
interface Image {
    void display();
}

class RealImage implements Image {
    private String fileName;

    public RealImage(String fileName) {
        this.fileName = fileName;
        loadFromDisk();
    }

    private void loadFromDisk() {
        System.out.println("Loading " + fileName);
    }

    public void display() {
        System.out.println("Displaying " + fileName);
    }
}

class ProxyImage implements Image {
    private String fileName;
    private RealImage realImage;

    public ProxyImage(String fileName) {
        this.fileName = fileName;
    }

    public void display() {
        if (realImage == null) {
            realImage = new RealImage(fileName); // Lazy loading
        }
        realImage.display();
    }
}
```

### 2. Protection Proxy (Access Control)
Controls access based on permissions

```java
class ProtectionProxy implements Document {
    private RealDocument document;
    private User user;

    public ProtectionProxy(User user) {
        this.user = user;
        this.document = new RealDocument();
    }

    public void displayContent() {
        if (user.hasPermission("READ")) {
            document.displayContent();
        } else {
            System.out.println("Access Denied");
        }
    }
}
```

### 3. Remote Proxy
Represents object in different address space (RMI, REST API)

```java
class RemoteServiceProxy implements Service {
    private String url;

    public RemoteServiceProxy(String url) {
        this.url = url;
    }

    public String getData() {
        // Make HTTP request to remote server
        return makeHttpRequest(url);
    }
}
```

### 4. Caching Proxy
Caches results of expensive operations

```java
class CachingProxy implements DataService {
    private DataService realService;
    private Map<String, Data> cache = new HashMap<>();

    public Data getData(String id) {
        if (cache.containsKey(id)) {
            return cache.get(id); // Return cached data
        }
        Data data = realService.getData(id);
        cache.put(id, data);
        return data;
    }
}
```

## When to Use

- Lazy initialization (virtual proxy)
- Access control (protection proxy)
- Local representative for remote object (remote proxy)
- Logging requests (logging proxy)
- Caching results (caching proxy)
- Smart reference (reference counting, locking)

## Benefits

1. **Controlled Access** - Manage how and when object is accessed
2. **Lazy Loading** - Create expensive objects only when needed
3. **Security** - Check permissions before accessing
4. **Open/Closed Principle** - Add proxies without changing real object
5. **Performance** - Cache results, reduce network calls

## Real-World Use Cases

- **Spring AOP** - Aspect-Oriented Programming proxies
- **Hibernate** - Lazy loading of entities
- **Remote Method Invocation (RMI)** - Remote proxies
- **Web Services** - REST/SOAP client proxies
- **Security Frameworks** - Access control
- **Image Loading** - Load images only when visible
- **Database Connections** - Connection pooling

### Java Examples

```java
// Dynamic Proxy (Java Reflection)
InvocationHandler handler = new InvocationHandler() {
    public Object invoke(Object proxy, Method method, Object[] args) {
        System.out.println("Method called: " + method.getName());
        return method.invoke(realObject, args);
    }
};

MyInterface proxy = (MyInterface) Proxy.newProxyInstance(
    MyInterface.class.getClassLoader(),
    new Class[] { MyInterface.class },
    handler
);

// Spring @Transactional (proxy-based)
@Transactional
public void saveData() {
    // Spring creates proxy that begins/commits transaction
}
```

## How to Run

```bash
# Navigate to the directory
cd "Proxy Design Pattern/src"

# Compile
javac *.java

# Run
java Main
```

## Proxy vs Other Patterns

| Pattern | Purpose |
|---------|---------|
| **Proxy** | Controls access to object |
| **Adapter** | Changes interface |
| **Decorator** | Adds functionality |
| **Facade** | Simplifies interface |

## Advantages vs Disadvantages

### Advantages
- Lazy initialization saves resources
- Adds security layer
- Caching improves performance
- Can work when real object isn't ready
- Open/Closed Principle

### Disadvantages
- Adds complexity
- Response might get delayed
- Extra layer of indirection
- Need to keep proxy and real object in sync

## Implementation Variations

### 1. Static Proxy
Written by hand, compiled before runtime

### 2. Dynamic Proxy (Java)
Created at runtime using reflection

```java
Object proxy = Proxy.newProxyInstance(
    classLoader,
    interfaces,
    invocationHandler
);
```

### 3. CGLib Proxy
Creates subclass proxy for classes without interfaces

## Best Practices

1. Keep proxy interface same as real object
2. Consider thread safety for caching proxies
3. Implement proper exception handling
4. Document what extra functionality proxy adds
5. Consider using frameworks (Spring AOP) for complex proxies

## Key Takeaways

- Provides placeholder/surrogate for another object
- Controls access and adds extra functionality
- Same interface as real object
- Four main types: Virtual, Protection, Remote, Caching
- Used extensively in frameworks (Spring, Hibernate)
- Transparent to client - works with proxy like real object
- Essential for lazy loading, access control, and remote communication
