package testing;
import javax.swing.JOptionPane;

public class testing {
	 public static void main (String[] args) {
		 String name = JOptionPane.showInputDialog("Enter your name: ");
		 JOptionPane.showMessageDialog(null, "Hello " + name + " welcome to CS2050.", "CS2050", JOptionPane.INFORMATION_MESSAGE);
	 }
	}

