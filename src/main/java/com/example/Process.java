
package com.example;

/* Representation of a single process */

public class Process {

    public int pid;

    public int arrivalTime;
    public int burstTime;

    public int completionTime;
    public int turnaroundTime;
    public int waitingTime;

    // Constructor to initialize process values
    public Process(int pid, int arrivalTime, int burstTime) {

        this.pid = pid;
        this.arrivalTime = arrivalTime;
        this.burstTime = burstTime;
    }
}
