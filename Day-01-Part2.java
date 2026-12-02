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
        int[] ocmap=new int[6];
        String path="roygbv";
        String data = new String(input).trim();
        for(char instr: data.toCharArray()){
            ocmap[path.indexOf(instr)]++;
        }
        System.out.println(ocmap);

        char current='r';
        long distance=0;
        while(true){
            int ocvalue=ocmap[path.indexOf(current)];
            int max=0;
            char next=' ';
            if(ocvalue>0) {
                distance+=ocvalue*6L;
                ocmap[path.indexOf(current)]=0;
            }
            else{
                for(int i=0;i<ocmap.length;i++){
                    if(ocmap[i]!=0) {
                        int nextpostion = i;
                        int currentpostion = path.indexOf(current);
                        int nextdistance = (nextpostion-currentpostion +6)%6;
                        if (nextdistance > max) {
                            next = path.charAt(i);
                            max = nextdistance;
                        }
                    }else continue;
                }
                if(next==' ') break;
                else{
                    int count = ocmap[path.indexOf(next)];

                    distance += max + (count - 1) * 6L;
                    ocmap[path.indexOf(next)]=0;
                    current=next;
                    next=' ';
                    max=0;
                }


            }

        }
        System.out.println("Part 2 answer is : "+distance);
    }}

