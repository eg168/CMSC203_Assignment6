import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ArenaJUnitTest {

    private Arena arena;

    @BeforeEach
    void setUp() {
        arena = new Arena("Blue", 100.0, 50.0);
    }

    @Test
    void testConstructorAndInitialValues() {
        assertEquals("Blue", arena.getColor(), "Initial color is incorrect.");
        assertEquals(100.0, arena.getLength(), 0.001, "Initial length is incorrect.");
        assertEquals(50.0, arena.getWidth(), 0.001, "Initial width is incorrect.");
        assertEquals("Arena", arena.getBuildingType(), "Initial building type is incorrect.");
    }

    @Test
	//testSetSize()
        //Student Code
    void testSetSize() {
    	arena.setSize(350.0, 125.0);
    	assertEquals(350.0, arena.getLength(), 0.001, "Length is incorrect");
    	assertEquals(125.0, arena.getWidth(), 0.001, "Width is incorrect");
    }

    @Test
	//testSetColor()
        //Student Code
    void testSetColor() {
    	arena.setColor("Purple");
    	assertEquals("Purple", arena.getColor(), "Color is incorrect");
    }

    @Test
	//testSetBuildingType()
        //Student Code
    void testSetBuildingType() {
    	arena.setBuildingType("Stadium");
    	assertEquals("Stadium", arena.getBuildingType(), "Building type is incorrect");
    }
      
    @Test
	//testToString()
        //Student Code
    void testToString() {
    	assertEquals("Color: Blue\nLength: 100.0\nWidth: 50.0", arena.toString());
    }
    
    
}
