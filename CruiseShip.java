class CruiseShip
{
    private String shipName;
    private int grossTonnage;
    private int maxPassengers;
    
    CruiseShip(String s)
    {
        String[] theParts = s.split(",");
        this.shipName = theParts[0].trim();
        this.grossTonnage = Integer.parseInt(theParts[1].trim());
        this.maxPassengers = Integer.parseInt(theParts[2].trim());
    }
    
    public String getShipName()
    {
        return this.shipName;
    }
    
    public int getGrossTonnage()
    {
        return this.grossTonnage;
    }
    
    public int getMaxPassengers()
    {
        return this.maxPassengers;
    }
    
    public String toJSON()
    {
        String answer = "{";
        answer = answer + "\"shipName\":\"" + this.shipName + "\"," +
        "\"gross_tonnage\":" + this.grossTonnage + "," +
        "\"max_passengers\":" + this.maxPassengers;
        answer = answer + "}";
        return answer;
    }
}