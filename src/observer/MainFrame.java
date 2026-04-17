package observer;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.GridLayout;

public class MainFrame extends JFrame {
    public MainFrame() {
        super("Observer - Cadastro de Pessoas");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(960, 420);
        setLocationRelativeTo(null);

        PeopleStore peopleStore = new PeopleStore();

        PersonFormPanel formPanel = new PersonFormPanel(peopleStore);
        PeopleListPanel listPanel = new PeopleListPanel();
        AgeSummaryPanel summaryPanel = new AgeSummaryPanel();

        peopleStore.subscribe(listPanel);
        peopleStore.subscribe(summaryPanel);

        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 12, 12));
        centerPanel.add(listPanel);
        centerPanel.add(summaryPanel);

        setLayout(new BorderLayout(12, 12));
        add(formPanel, BorderLayout.WEST);
        add(centerPanel, BorderLayout.CENTER);

        peopleStore.publishInitialState();
    }
}
