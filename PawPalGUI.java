import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PawPalGUI {
    private JPanel panel1;
    private JTable table1;
    private JTextField textName;
    private JTextField textAge;
    private JTextField textBreed;
    private JComboBox comboStatus;
    private JComboBox comboSize;
    private JButton addButton;
    private JButton updateButton;
    private JButton deleteButton;
    private JButton houseADogButton;
    private JButton exportButton;
    private DefaultTableModel tableModel;

    private static MongoCollection<Document> dogs;

    // konstruktor
    public PawPalGUI(){
    String[] columns = {"ID","Name", "Age", "Breed", "Status", "Size"};
    tableModel = new DefaultTableModel(columns,0);
    table1.setModel(tableModel);
    refreshTable();
    // Action listener za add dugme, koji povlaci stvari koje su unese u textField i koje su odabrane u comboBoxu, i dodaje ih u bazu.
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = textName.getText();
                int age = Integer.parseInt(textAge.getText());
                String breed = textBreed.getText();
                String status = String.valueOf(comboStatus.getSelectedItem());
                String size = String.valueOf(comboSize.getSelectedItem());
                int highestId = 0;
                for(Document d : dogs.find()){
                    Integer currentId = d.getInteger("ID");
                    if(currentId != null && currentId > highestId){
                        highestId = currentId;
                    }
                }
                int id = highestId + 1;

                Document add = new Document()
                        .append("ID",id)
                        .append("Name",name)
                        .append("Age",age)
                        .append("Breed",breed)
                        .append("Status",status)
                        .append("Size",size);

                dogs.insertOne(add);
                refreshTable();
            }
        });
    }

    // Osvjezavanje tabele kada udemo u program, i koristiti cu ovo za osvjezavanje nakon koristenja buttona
    public void refreshTable(){
        tableModel.setRowCount(0);
        for(Document doc : dogs.find()){
            Object[] row = {doc.getInteger("ID"),doc.getString("Name"),doc.getInteger("Age"),doc.getString("Breed"),doc.getString("Status"),doc.getString("Size")};
            tableModel.addRow(row);
        }

    }

    // Povezivanje na bazu, prikaz guia.
    public static void main(String[] args){
        MongoClient mongoClient = MongoClients.create("mongodb://localhost:27017");
        MongoDatabase database = mongoClient.getDatabase("PAWPAL");
        dogs = database.getCollection("dogs");
        JFrame frame = new JFrame("PAWPAL");
        frame.setContentPane(new PawPalGUI().panel1);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(700,400);
        frame.setVisible(true);

    }
}
