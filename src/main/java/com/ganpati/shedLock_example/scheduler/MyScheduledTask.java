package com.ganpati.shedLock_example.scheduler;

import net.javacrumbs.shedlock.spring.annotation.SchedulerLock;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class MyScheduledTask {

    //fixedRate = Runs the task at a fixed interval from the start time of the previous execution.
    //@Scheduled(fixedRate = 5000)

    //fixedDelay = Runs the task at a fixed delay after the completion of the previous execution.
    //@Scheduled(fixedDelay = 5000)

    //initialDelay = Waits before the first execution.
    //@Scheduled(fixedDelay = 5000, initialDelay = 2000)

    //cron = Use a cron expression for complex schedules.
    //@Scheduled(cron = "0 0 * * * *") // At the top of every hour

    //Runs every 10 sec
    @Scheduled(fixedRate = 10000)
    @SchedulerLock(name = "uniqueTaskName", lockAtMostFor = "5m",lockAtLeastFor = "2s")// you can keep time as per your requirement
    //This below annotation is not necessary here. but used To toggle scheduling via properties
    @ConditionalOnProperty(name = "scheduling.enabled", havingValue = "true")
    public void performTask() {
        System.out.println("Task executed at: " + java.time.LocalTime.now());
    }
}
