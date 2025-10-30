suppose we are running 2 instances of our application. now, How one instance will know that the scheduled task is run by some other instance?
so for that we need to store few things in database like the start time of that job/task and which is the instance who started this job.
So let's say instance-1 start the scheduled task and will apply a lock, until unless the instance-1 not release the lock, the instance-2 can not run this task again,
so this way you can prevent the duplicate run.
Then once instance-1 release the lock, instance-2 get a chance and it can start working on it or the scheduled task can be start picking by the instance-2.
If you have n number of instance a single instance need to apply a lock and until unless it finishes its execution other instance can not run it again.
This is simple logic behind Shedlock and its completely abstract for us, we need to configure few things and our job is done.
How the locking will apply and How lock will release  this is taken care by Shedlock

---
- First step to Add @EnableScheduling in the Main class.
- Now create on class to schedule task. There create a method and annotate it with @Scheduled with attributes like fixedRate or cron etc.
- Now job scheduling is done now we have to use ShedLock to prevent duplicate run in multiple instance so follow next steps
- create ShedLock entity or you can directly create table in db and connect with application.
- create ShedLockConfig class and annotate it with @EnableSchedulerLock(defaultLockAtMostFor = "10m") along with @Configuration.
- Then create bean for LockProvider
- Now go to the MyScheduledLock class (where your job is scheduled)
- Here you also need to tell to your shedlock keep the lock for minimum this duration and maximum this duration. 
  after that if there is any crash just simply release the lock.
- so here we need to define @SchedulerLock annotation

---

- [YouTube video for reference](https://youtu.be/L6hYN21AV2U?si=ftaf6RLvNo3c7qXy) 