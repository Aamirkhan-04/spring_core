package com.springcore.lookupxml;

public class Engine {

    private static int count = 1;

    private int id;

    public Engine() {
        id = count++;
        System.out.println("New Engine Object Created.");
    }

    @Override
    public String toString() {
        return "Engine ID : " + id;
    }

}