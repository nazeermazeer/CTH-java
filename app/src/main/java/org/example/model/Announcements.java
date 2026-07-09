package org.example.model;

public class Announcements {
    private String id;
    private String announcement;
    private long postedTime;

    public void setId(String newId){this.id = newId;}
    public void setAnnouncement(String newAnnouncement){this.announcement = newAnnouncement;}
    public void setPostedTime(long newPostedTime){this.postedTime = newPostedTime;}

    public String getId(){return id;}
    public String getAnnouncement(){return announcement;}
    public long getPostedTime(){return postedTime;}
}
