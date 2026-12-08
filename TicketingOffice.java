public class TicketingOffice implements Building {
	//instance variables
    private String color;
    private double length;
    private double width;
    private String buildingType;

    //constructor
    public TicketingOffice(String color, double length, double width) {
        this.color = color;
        this.length = length;
        this.width = width;
        this.buildingType = "Ticketing Office";
    }

    @Override
	//setSize()
        //Student Code
    public void setSize(double length, double width) {
    	this.length = length;
    	this.width = width;
    }

    @Override
	//getLength()
        //Student Code
    public double getLength() {
    	return length;
    }

    @Override
	//getWidth()
        //Student Code
    public double getWidth() {
    	return width;
    }
    
    @Override
	//setColor()
        //Student Code
    public void setColor(String color) {
    	this.color = color;
    }

    @Override
	//getColor()
        //Student Code
    public String getColor() {
    	return color;
    }

    @Override
	//setBuildingType()
        //Student Code
    public void setBuildingType(String type) {
    	buildingType = type;
    }

    @Override
	//getBuildingType()
        //Student Code
    public String getBuildingType() {
    	return buildingType;
    }
    
    @Override
	//toString()
        //Student Code
    public String toString() {
    	return String.format("Color: " + color + "\nLength: " + length + "\nWidth: " + width);
    }

}
