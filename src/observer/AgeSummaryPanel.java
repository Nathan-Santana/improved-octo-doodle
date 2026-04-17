package observer;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class AgeSummaryPanel extends JPanel implements Subscriber {
    private final JLabel youngestLabel = new JLabel("Menor idade: -");
    private final JLabel oldestLabel = new JLabel("Maior idade: -");

    public AgeSummaryPanel() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createTitledBorder("Menor e maior idade"));
        add(youngestLabel);
        add(oldestLabel);
    }

    @Override
    public void update(Notification notification) {
        PeopleState state = notification.getState();

        String youngestText = state.getYoungestPerson()
            .map(person -> "Menor idade: " + person.getAge() + " anos (" + person.getName() + ")")
            .orElse("Menor idade: -");

        String oldestText = state.getOldestPerson()
            .map(person -> "Maior idade: " + person.getAge() + " anos (" + person.getName() + ")")
            .orElse("Maior idade: -");

        youngestLabel.setText(youngestText);
        oldestLabel.setText(oldestText);
    }
}
