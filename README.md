# Projekat-1---PUJ

PawPal Skloniste
Ovaj program je napravljen u IntelliJ sa MongoDB bazom.
Sluzi za evidenciju psa u sklonistu, psi se mogu dodati, izbrisati, azurirati, udomiti.
Program ima export koji ispisuje sve pse u .txt datoteku, takoder i dnevnik aktivnosti koji zapisuje aktivnost (dodavanje,brisanje,azuriranje) u log file zajedno sa vremenom, ID-em i imenom psa.

FUNKCIONALNOSTI
Pregled svih psa u sklonistu u tabeli koja se osvjezava nakon dodavanja i slicno.
Dodavanje novog psa u bazu (ime,godine,rasa,status i velicina)
Brisanje psa putem ID-a iz baze.
Azuriranje psa putem ID-a.
Promjena statusa psa u "Udomljen"
Mogucnost dobijanja izvjestaja o tome koliko psa ima u sklonistu, koliko ima psa po statusima i po velici.
Dnevnik Aktivnosti koji prati dodavanja,brisanja,azuriranja i udomljavanja i zapisuje u .log file zajedno sa vremenom, ID-em, i imenom psa.

Za GUI je koristen Swing.
Za Bazu podataka je koristen MongoDB
Koristeni su .jar fajlovi za MongoDB koji se nalaze u lib folderu.

Za pokretanje je potrebno skinuti repozitorij, pokrenuti lokalni MongoDB server na localhost:27017
Jar biblioteke su vec includeane putem .iml fajla.
Nakon toga mozemo samo runnati Main ili PawPalGUI klasu.


ADI DELIC, 3 GODINA, IR
PROGRAMIRANJE U JAVI
IPI AKADEMIJA TUZLA