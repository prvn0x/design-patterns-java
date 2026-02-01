package com.designpatterns.composite.filesystem;

public class Main {

    public static void main(String[] args) {
        FileSystem file1 = new File("File1.txt");
        FileSystem file2 = new File("File2.txt");
        FileSystem file3 = new File("File3.txt");

        Directory dir1 = new Directory("Dir1");
        dir1.addFileSystem(file1);
        dir1.addFileSystem(file2);

        dir1.ls();

        Directory dir2 = new Directory("Dir2");
        dir2.addFileSystem(dir1);
        dir2.addFileSystem(file3);

        dir2.ls();
    }
}
