/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.javabackend02;

/**
 *
 * @author Acer
 */
public class JavaException {
    public static void main(String[] args){
        int i=8;
        int j=0;
        try{
            System.out.println(i/j);
        }catch(Exception e)
        {
            System.out.println("Second value can not a zero" + e);
        }
        System.out.println("Hello");
    }
}
