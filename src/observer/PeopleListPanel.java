package observer;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import java.awt.BorderLayout;

public class PeopleListPanel extends JPanel implements Subscriber {
    private final PeopleTableModel tableModel = new PeopleTableModel();
    private final JLabel countLabel = new JLabel("0 registros");

    public PeopleListPanel() {
        setLayout(new BorderLayout(8, 8));
        setBorder(BorderFactory.createTitledBorder("Pessoas cadastradas"));

        JTable table = new JTable(tableModel);
        add(countLabel, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
    }

    @Override
    public void update(Notification notification) {
        tableModel.setPeople(notification.getState().getPeople());
        int total = notification.getState().getPeople().size();
        countLabel.setText(total + (total == 1 ? " registro" : " registros"));
    }
}
