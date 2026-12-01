import javax.swing.*;

public class PawPalGUI {
    private JPanel panel1;
    private JTable table1;
    private JTextField textField1;
    private JTextField textField2;
    private JTextField textField3;
    private JComboBox comboBox1;
    private JComboBox comboBox2;
    private JButton addButton;
    private JButton updateButton;
    private JButton deleteButton;
    private JButton houseADogButton;
    private JButton exportButton;

    public static void main(String[] args) {
        JFrame frame = new JFrame("PAWPAL");
        frame.setContentPane(new PawPalGUI().panel1);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(700,400);
        frame.setVisible(true);
    }
}
