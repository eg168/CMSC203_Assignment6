import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TicketingOfficeJUnitTest {

    private TicketingOffice office;

    @BeforeEach
	//setUp()
        //Student Code
    void setUp() {
    	 office = new TicketingOffice("Red", 300.0, 150.0);
    }

    @Test
	//testConstructor()
        //Student Code
    void testConstructorAndInitialValues() {
        assertEquals("Red", office.getColor(), "Initial color is incorrect.");
        assertEquals(300.0, office.getLength(), 0.001, "Initial length is incorrect.");
        assertEquals(150.0, office.getWidth(), 0.001, "Initial width is incorrect.");
        assertEquals("Ticketing Office", office.getBuildingType(), "Initial building type is incorrect.");
    }
	
    @Test
	//testSetSize()
        //Student Code
    void testSetSize() {
    	office.setSize(100.0, 25.0);
    	assertEquals(100.0, office.getLength(), 0.001, "Length is incorrect");
    	assertEquals(25.0, office.getWidth(), 0.001, "Width is incorrect");
    }
	
	@Test
	//testSetColor()
        //Student Code
	 void testSetColor() {
    	office.setColor("Purple");
    	assertEquals("Purple", office.getColor(), "Color is incorrect");
    }

    @Test
	//testSetBuildingType()
        //Student Code
    void testSetBuildingType() {
    	office.setBuildingType("Stadium");
    	assertEquals("Stadium", office.getBuildingType(), "Building type is incorrect");
    }
     
    @Test
	//testToString()	
        //Student Code
    void testToString() {
    	assertEquals("Color: Red\nLength: 300.0\nWidth: 150.0", office.toString());
    }
	
}
