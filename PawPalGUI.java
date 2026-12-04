import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import org.bson.Document;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class PawPalGUI {
    private JPanel panel1;
    private JTable table1;
    private JTextField textIme;
    private JTextField textGod;
    private JTextField textRasa;
    private JComboBox comboStatus;
    private JComboBox comboVelicina;
    private JButton dodajButton;
    private JButton azurirajButton;
    private JButton izbrisiButton;
    private JButton udomiButton;
    private JButton exportButton;
    private DefaultTableModel tableModel;

    private static MongoCollection<Document> dogs;

    // konstruktor
    public PawPalGUI(){
    String[] columns = {"ID","Ime", "Godine", "Rasa", "Status", "Velicina"};
    tableModel = new DefaultTableModel(columns,0);
    table1.setModel(tableModel);
    osvjeziTabelu();

    // Action listener za dodaj dugme, koji povlaci stvari koje su unese u textField i koje su odabrane u comboBoxu, i dodaje ih u bazu.
        dodajButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String ime = textIme.getText();
                int godine = Integer.parseInt(textGod.getText());
                String rasa = textRasa.getText();
                String status = String.valueOf(comboStatus.getSelectedItem());
                String velicina = String.valueOf(comboVelicina.getSelectedItem());
                int najveciId = 0;
                for(Document d : dogs.find()){
                    Integer trenutniId = d.getInteger("ID");
                    if(trenutniId != null && trenutniId > najveciId){
                        najveciId = trenutniId;
                    }
                }
                int id = najveciId + 1;

                Document dodaj = new Document()
                        .append("ID",id)
                        .append("Ime",ime)
                        .append("Godine",godine)
                        .append("Rasa",rasa)
                        .append("Status",status)
                        .append("Velicina",velicina);

                dogs.insertOne(dodaj);
                DnevnikAktivnosti.upisuDnevnik("DODAN - ID:" + id + " IME:" + ime);
                osvjeziTabelu();
                textIme.setText("");
                textRasa.setText("");
                textGod.setText("");
            }
        });
        // Action listener za obrisi dugme, provjeri da li je ista uneseno, ako ne vrati, provjeri, ako je unseno nesto sem ID-a tj. broja, ispise gresku, vrait.
        izbrisiButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                while(true){
                    String obrisi_id_unos = JOptionPane.showInputDialog("Unesite ID psa kojeg zelite izbrisati!");
                    if(obrisi_id_unos == null){
                        break;
                    }
                    if(obrisi_id_unos.isEmpty()){
                        JOptionPane.showMessageDialog(null,"ID nije unesen!");
                        continue;
                    }
                    int delete_id;
                    try {
                        delete_id = Integer.parseInt(obrisi_id_unos);
                    } catch(NumberFormatException ex){
                        JOptionPane.showMessageDialog(null,"Unesite ID");
                        continue;
                    }
                    int potvrda = JOptionPane.showConfirmDialog(null,"Jeste li sigurni da zelite obrisati karton ovog psa?");
                    if(potvrda != JOptionPane.YES_NO_OPTION){
                        break;
                    }
                    Document dog = dogs.find(Filters.eq("ID",delete_id)).first();
                    String ime = dog.getString("Ime");
                    DnevnikAktivnosti.upisuDnevnik("IZBRISAN - ID:" + delete_id + " IME:" + ime);
                    dogs.deleteOne(Filters.eq("ID",delete_id));
                    osvjeziTabelu();
                    break;
                }
            }
        });
        // Action listener za udomi button, kuca se ID, i mijenja status psa sa tim ID-em na udomljen.
        udomiButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                while(true){
                    String udomi_id_unos = JOptionPane.showInputDialog("Unesite ID psa kojem zelite promijeniti status na udomljen!");
                    if(udomi_id_unos == null){
                        break;
                    }
                    if(udomi_id_unos.isEmpty()){
                        JOptionPane.showMessageDialog(null,"ID nije unesen!");
                        continue;
                    }
                    int udomi_id;
                    try {
                        udomi_id = Integer.parseInt(udomi_id_unos);
                    } catch(NumberFormatException ex){
                        JOptionPane.showMessageDialog(null,"Unesite ID");
                        continue;
                    }
                    int potvrda = JOptionPane.showConfirmDialog(null,"Jeste li sigurni da zelite promijeniti status ovog psa?");
                    if(potvrda != JOptionPane.YES_NO_OPTION){
                        break;
                    }
                    Document dog = dogs.find(Filters.eq("ID",udomi_id)).first();
                    String ime = dog.getString("Ime");
                    dogs.updateOne(Filters.eq("ID",udomi_id), Updates.set("Status","Udomljen"));
                    DnevnikAktivnosti.upisuDnevnik("UDOMLJEN - ID:" + udomi_id + " IME:" + ime);
                    osvjeziTabelu();
                    break;
                }
            }
        });
        // Action listener za Azuriraj button, kuca se ID, otvara se azurirajpsagui form gdje mozemo mijenjati podatke o psu sa tim ID-em
        azurirajButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                while(true){
                    String azuriraj_id_unos = JOptionPane.showInputDialog("Unesite ID psa kojeg zelite azurirati!");
                    if(azuriraj_id_unos == null){
                        break;
                    }
                    if(azuriraj_id_unos.isEmpty()){
                        JOptionPane.showMessageDialog(null,"ID nije unesen!");
                        continue;
                    }
                    int azuriraj_id;
                    try {
                        azuriraj_id = Integer.parseInt(azuriraj_id_unos);
                    } catch(NumberFormatException ex){
                        JOptionPane.showMessageDialog(null,"Unesite ID");
                        continue;
                    }
                    int potvrda = JOptionPane.showConfirmDialog(null,"Jeste li sigurni da zelite azurirati ovog psa?");
                    if(potvrda != JOptionPane.YES_NO_OPTION){
                        break;
                    }
                    Document dog = dogs.find(Filters.eq("ID",azuriraj_id)).first();
                    String ime = dog.getString("Ime");
                    DnevnikAktivnosti.upisuDnevnik("AZURIRAN - ID:" + azuriraj_id + " IME:" + ime);
                    new AzurirajPsaGUI(PawPalGUI.this,dogs,azuriraj_id);
                    osvjeziTabelu();
                    break;
                }
            }
        });
        // Action listener za export button, increasa varijable dok prolazi kroz collection i zapisuje u izvjestaj.txt
        exportButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int ukupno = 0;
                int uSklonistu = 0;
                int udomljeni = 0;
                int naLijecenju = 0;
                int mali = 0;
                int srednji = 0;
                int veliki = 0;

                for (Document d : dogs.find()){
                    ukupno++;
                    String status = d.getString("Status");
                    String velicina = d.getString("Velicina");


                    if("U sklonistu".equals(status)){
                        uSklonistu++;
                    }
                    if("Udomljen".equals(status)){
                        udomljeni++;
                    }
                    if("Na Lijecenju".equals(status)){
                        naLijecenju++;
                    }
                    if("Mali".equals(velicina)){
                        mali++;
                    }
                    if("Srednji".equals(velicina)){
                        srednji++;
                    }
                    if("Veliki".equals(velicina)){
                        veliki++;
                    }
                }
                String izvjestaj = "Ukupno pasa u sistemu: " + ukupno + "\n" + "U sklonistu: " + uSklonistu + "\n" + "Udomljeni: " + udomljeni + "\n" + "Na lijecenju: " + naLijecenju + "\n" + "Po velicini" + "\n" + "Mali: " + mali + "\n" + "Srednji: " + srednji + "\n" + "Veliki: " + veliki + "\n";
                try {
                    Files.writeString(Path.of("izvjestaj.txt"), izvjestaj);
                    JOptionPane.showMessageDialog(panel1, "Izvjestaj je upisan u izvjestaj.txt fajl");
                } catch(IOException ex) {
                    JOptionPane.showMessageDialog(panel1,"Greska pri exportu u izvjestaj.txt");
                }
            }
        });
    }

    // Osvjezavanje tabele kada udemo u program, i koristiti cu ovo za osvjezavanje nakon koristenja buttona
    public void osvjeziTabelu(){
        tableModel.setRowCount(0);
        for(Document doc : dogs.find()){
            Object[] row = {doc.getInteger("ID"),doc.getString("Ime"),doc.getInteger("Godine"),doc.getString("Rasa"),doc.getString("Status"),doc.getString("Velicina")};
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
