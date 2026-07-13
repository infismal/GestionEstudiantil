import javax.swing.SwingUtilities;

import BusinessLogic.Menu;
import DataAccess.StudentDAO;
import UserInterface.MainFrame;

public class App {

	public static void main(String[] args) {
		// Menu menu = new Menu();
		// menu.start();
		SwingUtilities.invokeLater(() -> {
			MainFrame frame = new MainFrame();
			frame.setVisible(true);
		});
	}
}
