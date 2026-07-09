package org.example.model;

import java.util.List;

public class NexusPayload {
    private String eventKey;
    private long dateAsOfTime;
    private String nowQueuing;
    private List<Matches> matches;
    private List<Announcements> announcements;
    private List<PartsRequests> partsRequests;

    public void setEventKey(String newEventKey){this.eventKey = newEventKey;}
    public void setDateAsOfTime(long newDateAsOfTime){this.dateAsOfTime = newDateAsOfTime;}
    public void setNowQueuing(String newNowQueuing){this.nowQueuing = newNowQueuing;}
    public void setMatches(List<Matches> newMatches){this.matches = newMatches;}
    public void setAnnouncements(List<Announcements> newAnnouncements){this.announcements = newAnnouncements;}
    public void setPartsRequests(List<PartsRequests> newPartsRequests){this.partsRequests = newPartsRequests;}

    public String getEventKey(){return eventKey;}
    public long getDateAsOfTime(){return dateAsOfTime;}
    public String getNowQueuing(){return nowQueuing;}
    public List<Matches> getMatches(){return matches;}
    public List<Announcements> getAnnouncements(){return announcements;}
    public List<PartsRequests> getPartsRequests(){return partsRequests;}
}

