package org.example.model;
import java.util.List;

public class Matches {
    private String label;
    private String status;
    private List<String> redTeams;
    private List<String> blueTeams;
    private Times times;
    private String breakAfter;
    private String replayOf;

    public void setLabel(String newLabel){this.label = newLabel;}
    public void setStatus(String newStatus){this.status = newStatus;}
    public void setRedTeams(List<String> newRedTeams){this.redTeams = newRedTeams;}
    public void setBlueTeams(List<String> newBlueTeams){this.blueTeams = newBlueTeams;}
    public void setTimes(Times newTimes){this.times = newTimes;}
    public void setBreakAfter(String newBreakAfter){this.breakAfter = newBreakAfter;}
    public void setReplayOf(String newReplayOf){this.replayOf = newReplayOf;}
    
    public String getLabel(){return label;}
    public String getStatus(){return status;}
    public List<String> getRedTeams(){return redTeams;}
    public List<String> getBlueTeams(){return blueTeams;}
    public Times getTimes(){return times;}
    public String getBreakAfter(){return breakAfter;}
    public String getReplayOf(){return replayOf;}
}
