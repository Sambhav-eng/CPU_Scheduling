//FCFS Scheduling Algorithm.
package com.example;

public class FCFSScheduler
{
    public static void execute(List<Process> processes)
    {
        // Implementation for FCFS scheduling algorithm
        
        //Sort the processes based on arrival time
        processes.sort(Copmparator.comparingInt(p -> p.arrivaltime));

        int currentTime = 0;

        for ( Process p : processes)
        {
            //Ideally, we should check if the current time is less than the arrival time of the process. If it is, we should move the current time to the arrival time of the process.

            //idle cpu time

            if( currentTime < p.arrivaltime)
                currentTime = p.arrivaltime;
            
            p.completiontime = currentTime + p.bursttime ;
            p.turnaroundtime = p.completiontime - p.arrivaltime;
            p.waitingtime = p.turnaroundtime - p.bursttime;

            currentTime = p.completiontime; 
            
        }
    }
}
