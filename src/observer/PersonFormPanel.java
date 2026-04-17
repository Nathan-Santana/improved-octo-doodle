package observer;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFormattedTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class PersonFormPanel extends JPanel {
    private final JTextField nameField = new JTextField(20);
    private final JTextField emailField = new JTextField(20);
    private final JFormattedTextField birthDateField = new JFormattedTextField();

    public PersonFormPanel(PeopleStore peopleStore) {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createTitledBorder("Cadastro"));

        add(new JLabel("Nome"));
        add(nameField);

        add(new JLabel("E-mail"));
        add(emailField);

        add(new JLabel("Data de nascimento (AAAA-MM-DD)"));
        add(birthDateField);

        JButton submitButton = new JButton("Cadastrar pessoa");
        submitButton.addActionListener(event -> submit(peopleStore));
        add(submitButton);
    }

    private void submit(PeopleStore peopleStore) {
        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String birthDateText = birthDateField.getText().trim();

        if (name.isBlank() || email.isBlank() || birthDateText.isBlank()) {
            JOptionPane.showMessageDialog(this, "Preencha todos os campos.");
            return;
        }

        try {
            LocalDate birthDate = LocalDate.parse(birthDateText);
            peopleStore.addPerson(new Person(name, email, birthDate));
            clearFields();
        } catch (DateTimeParseException exception) {
            JOptionPane.showMessageDialog(this, "Informe a data no formato AAAA-MM-DD.");
        }
    }

    private void clearFields() {
        nameField.setText("");
        emailField.setText("");
        birthDateField.setText("");
    }
}
