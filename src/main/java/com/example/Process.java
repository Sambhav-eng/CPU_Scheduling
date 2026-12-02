/*Representation of a single process */
package com.example;
public class Process 
{
    int pid ;
    int arrivaltime;
    int bursttime;

    int completiontime;
    int turnaroundtime;
    int waitingtime;

    //Fucntion to set the values of the process
    public Process(int pid , int arrivaltime , int burstime)
    {
        this.pid = pid;
        this.arrivaltime = arrivaltime;
        this.bursttime = burstime;
    }

    //Example of a process -> Process( 1 , 0 , 5 ) , this can be 1st process with pid = 1 , arrival time = 0 and burst time = 5.

    
}