import javax.swing.SwingUtilities;

import UserInterface.MainFrame;

public class App {

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			MainFrame frame = new MainFrame();
			frame.setVisible(true);
		});
	}
}
