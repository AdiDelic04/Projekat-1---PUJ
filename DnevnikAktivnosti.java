import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.sql.SQLOutput;
import java.time.LocalDateTime;
// metod koji uzima vrijeme trenutno, upisuje ga u txt fajl
public class DnevnikAktivnosti {
    public static void upisuDnevnik(String opisAktivnosti){
        String aktivnost = LocalDateTime.now() + " - " + opisAktivnosti + "\n";
        try{
            Files.writeString(Path.of("DnevnikAktivnosti.log"),aktivnost, StandardOpenOption.CREATE,StandardOpenOption.APPEND);
        } catch(IOException e) {
            System.out.println("Greska prvi upisu u log");
        }
        }
    }
