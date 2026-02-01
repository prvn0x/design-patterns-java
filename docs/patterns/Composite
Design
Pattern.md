# Composite Design Pattern

## Overview

The Composite pattern composes objects into tree structures to represent part-whole hierarchies. It lets clients treat individual objects and compositions of objects uniformly, allowing you to build complex structures from simple components.

## Problem Statement

When working with tree structures or hierarchies:
- Treating individual objects and collections differently creates complexity
- Client code needs to distinguish between leaf and composite objects
- Adding new component types requires changing client code
- Difficult to implement recursive operations on hierarchies

**Example:** A file system has both files and directories. Directories can contain files and other directories. Without Composite pattern, you'd need different code to handle files vs directories.

## Solution

The Composite pattern solves this by:
1. Defining a common interface for all objects in the hierarchy
2. Leaf objects and composite objects implement the same interface
3. Composite objects contain collections of child components
4. Clients interact with all objects through the common interface
5. Recursive operations naturally traverse the tree structure

## UML Structure

```
Component (interface)
  |-- operation()
  |
  |-- Leaf
  |     |-- operation()
  |
  |-- Composite
        |-- operation()
        |-- add(Component)
        |-- remove(Component)
        |-- getChildren()
        |
        contains --> Component (children)
```

## Implementation Example

### File System Hierarchy

Located in: `src/FileSystem/`

**Problem:** Need to handle both files and directories uniformly, where directories can contain files and other directories recursively.

**Components:**

**Component Interface:**
- `FileSystem` - Common interface with `ls()` method

**Leaf:**
- `File` - Represents individual files (leaf nodes)

**Composite:**
- `Directory` - Can contain files and other directories
  - `addFileSystem()` - Adds child components
  - `ls()` - Lists all contents recursively

**Tree Structure Example:**
```
Directory: Dir2
    |
    |-- Directory: Dir1
    |     |-- File: File1.txt
    |     |-- File: File2.txt
    |
    |-- File: File3.txt
```

**Usage:**
```java
// Create files (leaf objects)
FileSystem file1 = new File("File1.txt");
FileSystem file2 = new File("File2.txt");
FileSystem file3 = new File("File3.txt");

// Create directory (composite)
Directory dir1 = new Directory("Dir1");
dir1.addFileSystem(file1);
dir1.addFileSystem(file2);

// List contents
dir1.ls(); // Shows File1.txt and File2.txt

// Create nested directory
Directory dir2 = new Directory("Dir2");
dir2.addFileSystem(dir1);  // Add another directory
dir2.addFileSystem(file3); // Add a file

// List all contents recursively
dir2.ls(); // Shows entire hierarchy
```

## When to Use

- When you need to represent part-whole hierarchies
- When you want clients to ignore the difference between compositions and individual objects
- When you have tree structures (file systems, organizational charts, UI components)
- When you need recursive composition
- When operations should work uniformly on both simple and complex objects
- For implementing nested structures

## Benefits

1. **Uniform Treatment** - Treat individual objects and compositions identically
2. **Simplified Client Code** - Clients don't need to distinguish between leaf and composite
3. **Easy Extension** - Can add new component types easily
4. **Recursive Composition** - Natural support for tree structures
5. **Open/Closed Principle** - Can introduce new components without changing existing code
6. **Single Responsibility** - Each component manages its own children

## Drawbacks

1. **Overly General** - Can make design too general
2. **Type Safety** - Hard to restrict what components can be added
3. **Complexity** - May be overkill for simple hierarchies
4. **Performance** - Recursive operations can be expensive on deep trees

## Real-World Use Cases

- **File Systems** - Files and directories (Windows Explorer, Unix filesystem)
- **GUI Components** - Containers and widgets (Swing, JavaFX, React components)
- **Organization Charts** - Employees, managers, departments
- **Graphics Systems** - Shapes, groups of shapes (drawing applications)
- **Menu Systems** - Menus, submenus, menu items
- **Document Structures** - Sections, paragraphs, sentences, words
- **Expression Trees** - Math expressions with operators and operands
- **Game Object Hierarchies** - Game entities, groups, scenes
- **XML/HTML DOM** - Elements, nodes, attributes
- **Product Categories** - Categories, subcategories, products

## Design Considerations

### Leaf Node
```java
class File implements FileSystem {
    private String name;

    public File(String name) {
        this.name = name;
    }

    public void ls() {
        System.out.println("File: " + name);
    }
}
```

### Composite Node
```java
class Directory implements FileSystem {
    private String name;
    private List<FileSystem> fileSystemList = new ArrayList<>();

    public Directory(String name) {
        this.name = name;
    }

    public void addFileSystem(FileSystem fileSystem) {
        fileSystemList.add(fileSystem);
    }

    public void ls() {
        System.out.println("Directory: " + name);
        for (FileSystem fs : fileSystemList) {
            fs.ls(); // Recursive call
        }
    }
}
```

## Code Example

```java
// Component interface
interface FileSystem {
    void ls();
}

// Leaf class
class File implements FileSystem {
    private String name;

    public File(String name) {
        this.name = name;
    }

    public void ls() {
        System.out.println("File: " + name);
    }
}

// Composite class
class Directory implements FileSystem {
    private String name;
    private List<FileSystem> children = new ArrayList<>();

    public Directory(String name) {
        this.name = name;
    }

    public void addFileSystem(FileSystem fs) {
        children.add(fs);
    }

    public void removeFileSystem(FileSystem fs) {
        children.remove(fs);
    }

    public void ls() {
        System.out.println("Directory: " + name);
        for (FileSystem fs : children) {
            fs.ls();
        }
    }
}

// Client usage
public class Main {
    public static void main(String[] args) {
        FileSystem file1 = new File("file1.txt");
        FileSystem file2 = new File("file2.txt");

        Directory dir = new Directory("MyFolder");
        dir.addFileSystem(file1);
        dir.addFileSystem(file2);

        dir.ls(); // Treats everything uniformly
    }
}
```

## How to Run

```bash
# Navigate to the directory
cd "Composite Design Pattern/src/FileSystem"

# Compile all Java files
javac *.java

# Run the demo
java FileSystem.Main
```

## Pattern Variations

### Transparent Composite
- Child management methods in Component interface
- All components have same interface
- May throw exceptions for leaf nodes

### Safe Composite
- Child management methods only in Composite class
- Type-safe but requires casting
- Used in this implementation

## Advanced Features

### Iterator Support
```java
class Directory implements FileSystem, Iterable<FileSystem> {
    public Iterator<FileSystem> iterator() {
        return fileSystemList.iterator();
    }
}
```

### Visitor Support
```java
interface FileSystem {
    void accept(Visitor visitor);
}

// Enables complex operations on tree structures
```

## Related Patterns

- **Iterator Pattern** - To traverse composite structures
- **Visitor Pattern** - To perform operations on composite structures
- **Decorator Pattern** - Often used together with Composite
- **Chain of Responsibility** - Can use composite structure for chain
- **Flyweight Pattern** - Can share leaf nodes

## Comparison with Decorator

| Aspect | Composite | Decorator |
|--------|-----------|-----------|
| Purpose | Part-whole hierarchies | Add responsibilities |
| Structure | Tree/hierarchy | Linear chain |
| Focus | Multiple children | Single wrapped object |
| Intent | Uniform treatment | Enhancement |

## Key Takeaways

- Represents part-whole hierarchies as tree structures
- Treats individual objects and compositions uniformly
- Clients work through common interface
- Enables recursive composition
- Essential for building complex structures from simple components
- Think "trees where leaves and branches are treated the same"
- Perfect for "container contains component" relationships
- Remember: Composite is about structure, not behavior
- Natural fit for any hierarchical data structure
