package org.example.model;

public class PartsRequests {
    private String id;
    private String parts;
    private String requestedByTeam;
    private int postedNumber;

    public void setId(String newId){this.id = newId;}
    public void setParts(String newParts){this.parts = newParts;}
    public void setRequestedByTeam(String newRequestedByTeam){this.requestedByTeam = newRequestedByTeam;}
    public void setPostedNumber(int newPostedNumber){this.postedNumber = newPostedNumber;}

    public String getId(){return id;}
    public String getParts(){return parts;}
    public String getRequestedByTeam(){return requestedByTeam;}
    public int getPostedNumber(){return postedNumber;}
}
