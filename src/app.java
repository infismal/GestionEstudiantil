import javax.swing.SwingUtilities;

import BusinessLogic.Menu;
import UserInterface.MainFrame;

public class app {

	public static void main(String[] args) {
		// Menu menu = new Menu();
		// menu.start();
		SwingUtilities.invokeLater(() -> {
			MainFrame frame = new MainFrame();
			frame.setVisible(true);
		});

	}
}