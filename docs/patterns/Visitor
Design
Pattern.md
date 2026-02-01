# Visitor Design Pattern

## Overview

The Visitor pattern represents an operation to be performed on elements of an object structure. It lets you define new operations without changing the classes of the elements on which it operates by separating algorithms from the objects they operate on. This pattern follows the Open/Closed Principle.

## Problem Statement

When you need to perform operations on a collection of objects with different types:
- Adding new operations requires modifying all element classes
- Operations are scattered across many classes
- Difficult to add new functionality without changing existing code
- Violates Open/Closed Principle
- Business logic mixed with object structure
- Each class must know about all possible operations

**Example:** An e-commerce system needs to calculate taxes, apply discounts, and generate reports for different product types. Adding each operation requires modifying all product classes.

## Solution

The Visitor pattern solves this by:
1. Moving operations from element classes to visitor classes
2. Elements accept visitors and call visitor methods
3. Visitors implement operations for each element type
4. New operations added by creating new visitors
5. Element classes remain unchanged when adding operations

## UML Structure

```
Client
  |
  creates --> Visitor (interface)
  |             |-- visitElementA(ElementA)
  |             |-- visitElementB(ElementB)
  |             |
  |             |-- ConcreteVisitor1
  |             |-- ConcreteVisitor2
  |
  uses --> Element (interface)
             |-- accept(Visitor)
             |
             |-- ElementA
             |     |-- accept(Visitor v) { v.visitElementA(this) }
             |
             |-- ElementB
                   |-- accept(Visitor v) { v.visitElementB(this) }
```

## Key Concept: Double Dispatch

The Visitor pattern uses **double dispatch**:
1. First dispatch: element.accept(visitor) - based on element type
2. Second dispatch: visitor.visitElement(element) - based on visitor type

This allows operations to be determined by both element and visitor types at runtime.

## Implementation Example

### E-commerce Product System

Located in: `src/EcommerceSystem/`

**Problem:** Need to perform multiple operations (tax calculation, discount application, report generation) on different product types (Books, Electronics, Clothing).

**Without Visitor (Inflexible):**
```java
class Book {
    public double calculateTax() { /* tax logic */ }
    public double applyDiscount() { /* discount logic */ }
    public String generateReport() { /* report logic */ }
    // Adding new operation requires modifying this class!
}

class Electronics {
    public double calculateTax() { /* different tax logic */ }
    public double applyDiscount() { /* different discount logic */ }
    public String generateReport() { /* different report logic */ }
    // Same problem - violates Open/Closed!
}
```

**With Visitor (Flexible):**
```java
// Elements just accept visitors
class Book implements Product {
    public void accept(ProductVisitor visitor) {
        visitor.visit(this);
    }
}

// Operations defined in visitors
class TaxCalculationVisitor implements ProductVisitor {
    public void visit(Book book) { /* tax for books */ }
    public void visit(Electronics electronics) { /* tax for electronics */ }
}

// Add new operation without changing products!
class NewOperationVisitor implements ProductVisitor {
    public void visit(Book book) { /* new operation */ }
    public void visit(Electronics electronics) { /* new operation */ }
}
```

**Components:**

**Visitor Interface:**
- `ProductVisitor` - Defines visit methods for each product type
  - `visit(Book book)`
  - `visit(Electronics electronics)`
  - `visit(Clothing clothing)`

**Concrete Visitors:**
- `TaxCalculationVisitor` - Calculates taxes for each product type
  - Books: 5% tax
  - Electronics: 18% tax
  - Clothing: 12% tax
- `DiscountVisitor` - Applies discounts
  - Books: 10% discount
  - Electronics: 15% discount
  - Clothing: 20% discount
- `ReportGenerationVisitor` - Generates product reports
  - Different report format for each product type

**Element Interface:**
- `Product` - Defines accept method
  - `accept(ProductVisitor visitor)` - Accepts visitor

**Concrete Elements:**
- `Book` - Product with ISBN
- `Electronics` - Product with warranty period
- `Clothing` - Product with size and brand

**Usage:**
```java
// Create products
List<Product> products = new ArrayList<>();
products.add(new Book("Design Patterns", 45.00, "ISBN-12345"));
products.add(new Electronics("Laptop", 1200.00, 24));
products.add(new Clothing("T-Shirt", 25.00, "M", "Nike"));

// Apply tax calculation visitor
ProductVisitor taxVisitor = new TaxCalculationVisitor();
double totalTax = 0;
for (Product product : products) {
    product.accept(taxVisitor); // Double dispatch!
}

// Apply discount visitor
ProductVisitor discountVisitor = new DiscountVisitor();
for (Product product : products) {
    product.accept(discountVisitor);
}

// Generate reports visitor
ProductVisitor reportVisitor = new ReportGenerationVisitor();
for (Product product : products) {
    product.accept(reportVisitor);
}

// Easy to add new operations without modifying products!
```

## When to Use

- When you need to perform operations on objects of different types
- When operations need to be added frequently
- When element classes rarely change but operations do
- When similar operations are scattered across many classes
- When you want to keep related operations together
- For traversing complex object structures
- When you need to maintain separation of concerns

## Benefits

1. **Open/Closed Principle** - Add new operations without modifying elements
2. **Single Responsibility** - Operations are separate from elements
3. **Centralized Operations** - Related operations grouped in visitors
4. **Easy to Add Operations** - Just create new visitor
5. **Type Safety** - Compile-time checking of operations
6. **Accumulate State** - Visitors can maintain state across visits

## Drawbacks

1. **Adding New Elements is Hard** - Requires updating all visitors
2. **Breaks Encapsulation** - Visitors may need access to element internals
3. **Circular Dependencies** - Elements depend on visitors and vice versa
4. **Complexity** - Can be overkill for simple operations
5. **Verbose** - Requires many classes and methods

## Real-World Use Cases

- **Compilers** - AST traversal for code generation, optimization, type checking
- **Document Processing** - XML/HTML DOM traversal and transformation
- **File Systems** - Operations on different file types
- **Tax Calculations** - Different tax rules for different products
- **Reporting Systems** - Different reports for different entities
- **Graphics Rendering** - Different rendering for different shapes
- **Code Analysis Tools** - AST visitors for linting, formatting
- **Game AI** - Different behaviors for different entity types
- **Financial Systems** - Different calculations for different instruments
- **Healthcare Systems** - Different processing for different medical records

## Code Example

```java
// Visitor interface
interface ProductVisitor {
    void visit(Book book);
    void visit(Electronics electronics);
    void visit(Clothing clothing);
}

// Element interface
interface Product {
    void accept(ProductVisitor visitor);
}

// Concrete elements
class Book implements Product {
    private String name;
    private double price;
    private String isbn;

    public Book(String name, double price, String isbn) {
        this.name = name;
        this.price = price;
        this.isbn = isbn;
    }

    public void accept(ProductVisitor visitor) {
        visitor.visit(this); // Double dispatch
    }

    public double getPrice() { return price; }
    public String getIsbn() { return isbn; }
}

class Electronics implements Product {
    private String name;
    private double price;
    private int warrantyMonths;

    public Electronics(String name, double price, int warranty) {
        this.name = name;
        this.price = price;
        this.warrantyMonths = warranty;
    }

    public void accept(ProductVisitor visitor) {
        visitor.visit(this);
    }

    public double getPrice() { return price; }
    public int getWarrantyMonths() { return warrantyMonths; }
}

// Concrete visitor
class TaxCalculationVisitor implements ProductVisitor {
    private double totalTax = 0;

    public void visit(Book book) {
        double tax = book.getPrice() * 0.05; // 5% tax
        totalTax += tax;
        System.out.println("Book tax: $" + tax);
    }

    public void visit(Electronics electronics) {
        double tax = electronics.getPrice() * 0.18; // 18% tax
        totalTax += tax;
        System.out.println("Electronics tax: $" + tax);
    }

    public void visit(Clothing clothing) {
        double tax = clothing.getPrice() * 0.12; // 12% tax
        totalTax += tax;
        System.out.println("Clothing tax: $" + tax);
    }

    public double getTotalTax() {
        return totalTax;
    }
}

// Client usage
public class Main {
    public static void main(String[] args) {
        List<Product> products = new ArrayList<>();
        products.add(new Book("Design Patterns", 45.00, "ISBN-123"));
        products.add(new Electronics("Laptop", 1200.00, 24));

        TaxCalculationVisitor taxVisitor = new TaxCalculationVisitor();
        for (Product product : products) {
            product.accept(taxVisitor);
        }

        System.out.println("Total tax: $" + taxVisitor.getTotalTax());
    }
}
```

## How to Run

```bash
# Navigate to the directory
cd "Visitor Design Pattern/src/EcommerceSystem"

# Compile all Java files
javac *.java

# Run the demo
java EcommerceSystem.EcommerceDemo
```

## Design Considerations

### Element Stability
- Visitor works best when element hierarchy is stable
- Adding new element types requires changing all visitors
- If elements change frequently, consider Strategy pattern instead

### Encapsulation Trade-off
```java
// Elements may need to expose internal state
class Book {
    // Public getters for visitor access
    public String getIsbn() { return isbn; }
    public double getPrice() { return price; }
}
```

### Visitor State Management
```java
// Visitors can accumulate state across visits
class TaxCalculationVisitor implements ProductVisitor {
    private double totalTax = 0;

    public void visit(Book book) {
        totalTax += book.getPrice() * 0.05;
    }

    public double getTotalTax() {
        return totalTax;
    }
}
```

## Advanced Usage

### Composite + Visitor
```java
// Traverse composite structures
class Department implements OrganizationUnit {
    private List<OrganizationUnit> children;

    public void accept(Visitor visitor) {
        visitor.visit(this);
        for (OrganizationUnit child : children) {
            child.accept(visitor);
        }
    }
}
```

### Visitor with Return Values
```java
// Generic visitor with return type
interface Visitor<T> {
    T visit(Book book);
    T visit(Electronics electronics);
}

class PriceCalculator implements Visitor<Double> {
    public Double visit(Book book) {
        return book.getPrice() * 1.05; // With tax
    }
}
```

### Reflective Visitor (Java)
```java
// Using reflection for simpler implementation
class ReflectiveVisitor {
    public void visit(Object element) {
        Method method = getClass().getMethod("visit",
                                            element.getClass());
        method.invoke(this, element);
    }

    public void visit(Book book) { /* ... */ }
    public void visit(Electronics electronics) { /* ... */ }
}
```

## Visitor vs Strategy Pattern

| Aspect | Visitor | Strategy |
|--------|---------|----------|
| Purpose | Operations on object structures | Algorithm selection |
| Double Dispatch | Yes | No |
| Element Awareness | Knows about all element types | Independent of context |
| Adding Operations | Easy | N/A |
| Adding Elements | Hard | Easy |

## Related Patterns

- **Composite Pattern** - Often used together for tree traversal
- **Iterator Pattern** - Can traverse elements before visiting
- **Strategy Pattern** - Similar structure, different intent
- **Command Pattern** - Can encapsulate operations as visitors
- **Interpreter Pattern** - Uses visitor for tree evaluation

## Visitor in Compiler Design

```java
// AST visitor for code generation
interface ASTVisitor {
    void visit(BinaryExpression expr);
    void visit(UnaryExpression expr);
    void visit(Literal literal);
}

class CodeGenerator implements ASTVisitor {
    private StringBuilder code = new StringBuilder();

    public void visit(BinaryExpression expr) {
        expr.left.accept(this);
        expr.right.accept(this);
        code.append(expr.operator);
    }
}
```

## Testing Visitors

```java
@Test
public void testTaxCalculation() {
    Book book = new Book("Test", 100.00, "ISBN-123");
    TaxCalculationVisitor visitor = new TaxCalculationVisitor();

    book.accept(visitor);

    assertEquals(5.00, visitor.getTotalTax(), 0.01);
}
```

## Key Takeaways

- Separates algorithms from objects they operate on
- Use double dispatch to achieve type-specific behavior
- Perfect for operations on stable object structures
- Easy to add new operations without modifying elements
- Hard to add new element types (requires updating all visitors)
- Think "externalize operations from objects"
- Essential for compiler design and AST traversal
- Trade encapsulation for flexibility
- Best when elements rarely change but operations do
- Remember: Visitor visits elements, elements accept visitors
- Consider alternatives if element hierarchy changes frequently
- Powerful pattern but can be complex - use judiciously
