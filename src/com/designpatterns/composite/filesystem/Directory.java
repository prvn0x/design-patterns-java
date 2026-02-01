package com.designpatterns.composite.filesystem;

import java.util.ArrayList;
import java.util.List;

public class Directory implements FileSystem{

    private String name;
    private List<FileSystem> fileSystems;

    public Directory(String fileName){
        this.name = fileName;
        this.fileSystems = new ArrayList<>();
    }

    public void addFileSystem(FileSystem fileSystem){
        this.fileSystems.add(fileSystem);
    }

    @Override
    public void ls() {
        System.out.println("This is a directory Name: " + name);
        for(FileSystem fs : fileSystems){
            fs.ls();
        }
    }
}
