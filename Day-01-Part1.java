package com.noureddine;

import javax.swing.tree.TreeNode;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.*;

public class Main {

    public static void main(String[] args)
            throws IOException {
        FileInputStream file=new FileInputStream("input.txt");
        byte[] input=file.readAllBytes();
        String data=new String(input);
        String path="roygbv";
        char current='r';
        long distance=0;
        for(char instruction : data.toCharArray()){
            if(current==instruction) distance+=6;
            else{
                int nextposition=path.indexOf(instruction);
                int currentposition=path.indexOf(current);
                distance+=(nextposition-currentposition +6)%6;
            }
            current=instruction;


        }
        System.out.println("Part 1 Answer is : "+ distance);

    }}

