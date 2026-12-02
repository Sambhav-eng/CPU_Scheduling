
package com.example;

import java.util.*;

public class FCFSScheduler {

    public static void execute(List<Process> processes) {

        // Sort according to arrival time
        processes.sort(
            Comparator.comparingInt(p -> p.arrivalTime)
        );

        int currentTime = 0;

        for (Process p : processes) {

            // CPU remains idle if no process has arrived
            if (currentTime < p.arrivalTime) {
                currentTime = p.arrivalTime;
            }

            p.completionTime = currentTime + p.burstTime;

            p.turnaroundTime =
                p.completionTime - p.arrivalTime;

            p.waitingTime =
                p.turnaroundTime - p.burstTime;

            currentTime = p.completionTime;
        }
    }
}
