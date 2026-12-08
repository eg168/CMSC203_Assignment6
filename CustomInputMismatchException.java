import java.util.InputMismatchException;

// Custom exception class for input mismatches
// Student Code
public class CustomInputMismatchException extends InputMismatchException {
	
	public CustomInputMismatchException(String message) {
		super(message);
	}
}

