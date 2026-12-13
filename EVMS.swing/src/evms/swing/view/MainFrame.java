package evms.swing.view;

import javax.swing.JFrame;
import javax.swing.JTabbedPane;

/** Main Swing application window for EVMS. */
public class MainFrame extends JFrame {
    private static final long serialVersionUID = 1L;

    public MainFrame() {
        setTitle("EVMS - Gestion des evenements");
        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Evenements", new EvenementPanel());
        setContentPane(tabs);
    }
}
