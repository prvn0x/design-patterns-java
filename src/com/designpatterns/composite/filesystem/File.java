package com.designpatterns.composite.filesystem;

public class File implements FileSystem{

    private String name;

    public File(String fileName){
        this.name = fileName;
    }

    @Override
    public void ls() {
        System.out.println("This is a file: " + name);
    }
}
