public class Clerk extends Person {
    private String job;

    public Clerk(String name, int age, int yearsWorked, String job) {
       //Student Code
    	super(name, age, yearsWorked);
    	this.job = job;
    }

    public String getJob() {
       //Student Code
    	return job;
    }

    
    @Override
    public String toString() {
        return String.format("Name: " + getName() + "\nAge: " + getAge() + "\nYears Worked: " + getYearsWorked() + "\nJob: " + getJob());      
    }   
     
}
