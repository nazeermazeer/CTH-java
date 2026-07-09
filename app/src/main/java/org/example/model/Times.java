package org.example.model;

public class Times {
    private long scheduledStartTime;
    private long estimatedOnQueueTime;
    private long estimatedOnDeckTime;
    private long estimatedOnFieldTime;
    private long estimatedStartTime;
    private long actualQueueTime;
    private long actualOnDeckTime;
    private long actualOnFieldTime;

    public void setScheduledStartTime(long newScheduledStartTime){this.scheduledStartTime = newScheduledStartTime;}
    public void setEstimatedOnQueueTime(long newEstimatedOnQueueTime){this.estimatedOnQueueTime = newEstimatedOnQueueTime;}
    public void setEstimatedOnDeckTime(long newEstimatedOnDeckTime){this.estimatedOnDeckTime = newEstimatedOnDeckTime;}
    public void setEstimatedOnFieldTime(long newEstimatedOnFieldTime){this.estimatedOnFieldTime = newEstimatedOnFieldTime;}
    public void setEstimatedStartTime(long newEstimatedStartTime){this.estimatedStartTime = newEstimatedStartTime;}
    public void setActualQueueTime(long newActualQueueTime){this.actualQueueTime = newActualQueueTime;}
    public void setActualOnDeckTime(long newActualOnDeckTime){this.actualOnDeckTime = newActualOnDeckTime;}
    public void setActualOnFieldTime(long newActualOnFieldTime){this.actualOnFieldTime = newActualOnFieldTime;}

    public long getScheduledStartTime(){return scheduledStartTime;}
    public long getEstimatedQueueTime(){return estimatedOnQueueTime;}
    public long getEstimatedOnDeckTime(){return estimatedOnDeckTime;}
    public long getEstimatedOnFieldTime(){return estimatedOnFieldTime;}
    public long getEstimatedStartTime(){return estimatedStartTime;}
    public long getActualQueueTime(){return actualQueueTime;}
    public long getActualOnDeckTime(){return actualOnDeckTime;}
    public long getActualOnFieldTime(){return actualOnFieldTime;}
}
