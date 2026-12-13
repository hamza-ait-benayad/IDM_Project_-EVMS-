package evms.swing;

import javax.swing.SwingUtilities;

import evms.swing.view.MainFrame;

/** Application entry point for the EVMS Swing interface. */
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}
