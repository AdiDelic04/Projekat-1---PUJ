import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import org.bson.Document;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AzurirajPsaGUI {
    private JTextField textAzurirajIme;
    private JTextField textAzurirajGodine;
    private JTextField textAzurirajRasu;
    private JComboBox comboAzurirajStatus;
    private JComboBox comboAzurirajVelicinu;
    private JButton azurirajButton;
    private JButton cancelButton;
    private JPanel panel1;

    public AzurirajPsaGUI(PawPalGUI glavni, MongoCollection<Document> dogs,int id){
        JFrame frame = new JFrame("PAWPAL");
        frame.setContentPane(panel1);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setVisible(true);
        frame.setSize(700,150);
        // trazi psa sa unesenim ID-em, i onda settuje podatke tog psa za formu, da se mogu mijenjati kasnije.
        Document pas = dogs.find(Filters.eq("ID",id)).first();
        if(pas != null){
            textAzurirajIme.setText(pas.getString("Ime"));
            textAzurirajGodine.setText(String.valueOf(pas.getInteger("Godine")));
            textAzurirajRasu.setText(pas.getString("Rasa"));
            comboAzurirajStatus.setSelectedItem(pas.getString("Status"));
            comboAzurirajVelicinu.setSelectedItem(pas.getString("Velicina"));
        }
        // Azurira nove podatke.
        azurirajButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String ime = textAzurirajIme.getText();
                int godine = Integer.parseInt(textAzurirajGodine.getText());
                String rasa = textAzurirajRasu.getText();
                String status = String.valueOf(comboAzurirajStatus.getSelectedItem());
                String velicina = String.valueOf(comboAzurirajVelicinu.getSelectedItem());

                dogs.updateOne(Filters.eq("ID",id),
                        Updates.combine(
                                Updates.set("Ime",ime),
                                Updates.set("Godine",godine),
                                Updates.set("Rasa",rasa),
                                Updates.set("Status",status),
                                Updates.set("Velicina",velicina)
                        ));
                glavni.osvjeziTabelu();
                frame.dispose();
            }
        });
        // vraca na pawpalgui kada kliknemo cancel button
        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.dispose();
            }
        });
    }
}
