import java.io.*;

public class Zadatak {
    public static void main(String[] args){
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        File ulaznaDatoteka = null;
        File izlaznaPutanja = null;
        String nazivDatoteke = null;
        String ekstenzija = null;



        boolean validnaUlaznaDatoteka = false;
        System.out.println("Definirajte absolutnu adresu datoteke koju zelite kopirati:");
        do {
            try {
                String ulazPath = br.readLine().trim();
                ulaznaDatoteka = new File(ulazPath);
                if (!ulaznaDatoteka.exists()) {
                    throw new Exception("Neispravna adresa! Datoteka sa unesenom adresom ne postoji.\r\nUnesite absolutnu adresu datoteke:");
                }
                if (!ulaznaDatoteka.isFile()) {
                    throw new Exception("Neispravna adresa! Unesena adresa nije datoteka.\r\nUnesite absolutnu adresu datoteke:");
                }
                ekstenzija = ulazPath.substring(ulazPath.lastIndexOf(".")+1);
                validnaUlaznaDatoteka = true;
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        } while (!validnaUlaznaDatoteka);




        boolean validnaIzlaznaPutanja = false;
        System.out.println("Definirajte absolutnu adresu odredisnog direktorija:");
        do {
            try {
                String izlazniPath = br.readLine().trim();
                izlaznaPutanja = new File(izlazniPath);
                if (!izlaznaPutanja.exists()) {
                    throw new Exception("Neispravna adresa! Direktorij sa unesenom adresom ne postoji.\r\nUnesite absolutnu adresu odredisnog direktorija:");
                }
                if (!izlaznaPutanja.isDirectory()) {
                    throw new Exception("Neispravna adresa! Unesena adresa nije direktorij.\r\nUnesite absolutnu adresu odredisnog direktorija:");
                }
                validnaIzlaznaPutanja = true;
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        } while (!validnaIzlaznaPutanja);




        boolean validanNaziv = false;
        System.out.println("Definirajte naziv izlazne datoteke (bez ekstenzije):");
        do {
            try {
                String inputNaziv = br.readLine().trim();
                if (inputNaziv.isEmpty()) {
                    throw new Exception("Neispravan unos!");
                }
                nazivDatoteke = inputNaziv;
                validanNaziv = true;
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        } while (!validanNaziv);




        String izlaznaDatotekaPath = String.format("%s\\%s.%s", izlaznaPutanja, nazivDatoteke, ekstenzija);
        File izlaznaDatoteka = new File(izlaznaDatotekaPath);




        try (FileInputStream fis = new FileInputStream(ulaznaDatoteka);
             FileOutputStream fos = new FileOutputStream(izlaznaDatoteka)) {
            int b;
            while ((b = fis.read()) != -1) {
                fos.write(b);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }




        System.out.printf("Kreirana datoteka: %s.%s\r\nNa adresi: %s\r\n", nazivDatoteke, ekstenzija, izlaznaPutanja);


        boolean brisanje = false;
        if (izlaznaDatoteka.exists()) {
            System.out.println("Zelite li obrisati ulaznu datoteku? (DA/NE)");
            boolean validnaPotvrda = false;
            do {
                try {
                    String potvrdaBrisanja = br.readLine().trim();
                    if (!(potvrdaBrisanja.equalsIgnoreCase("da") || potvrdaBrisanja.equalsIgnoreCase("ne"))) {
                        throw new Exception("Neispravan unos! Potvrdite zelite li obrisati ulaznu datoteku kljucnim rijecima DA ili NE:");
                    }
                    if (potvrdaBrisanja.equalsIgnoreCase("da")) {
                        brisanje = true;
                    }
                    if (potvrdaBrisanja.equalsIgnoreCase("ne")) {
                        brisanje = false;
                    }
                    validnaPotvrda = true;

                } catch (Exception e) {
                    System.out.println(e.getMessage());
                }
            } while (!validnaPotvrda);
        }

        boolean obrisana = false;
        if (brisanje) {
            obrisana = ulaznaDatoteka.delete();
        }
        String porukaBrisanja = obrisana ? "Ulazna datoteka obrisana!" : "Ulazna datoteka nije obrisana!";
        System.out.println(porukaBrisanja);
    }
}
