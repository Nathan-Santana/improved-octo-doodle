package observer;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;

public class PeopleTableModel extends AbstractTableModel {
    private final String[] columns = {"Nome", "E-mail", "Idade"};
    private List<Person> people = new ArrayList<>();

    public void setPeople(List<Person> people) {
        this.people = new ArrayList<>(people);
        fireTableDataChanged();
    }

    @Override
    public int getRowCount() {
        return people.size();
    }

    @Override
    public int getColumnCount() {
        return columns.length;
    }

    @Override
    public String getColumnName(int column) {
        return columns[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Person person = people.get(rowIndex);

        return switch (columnIndex) {
            case 0 -> person.getName();
            case 1 -> person.getEmail();
            case 2 -> person.getAge();
            default -> "";
        };
    }
}
