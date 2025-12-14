import java.io.*;
import java.time.Duration;
import java.time.LocalTime;
import java.util.Scanner;
import java.util.*;


public class Rozvrh {

    public static <Workbook> void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Map<String,Integer> map = new HashMap<String,Integer>();


        File file1 = new File("3C.txt");
        File file2 = new File("3B.txt");


        System.out.println("Vyber si tridu:");
        System.out.println("1 - " + file1.getName());
        System.out.println("2 - " + file2.getName());
        int input = sc.nextInt();
        sc.nextLine();

        File vybranySoubor = (input == 1) ? file1 : file2;

        ArrayList jmena = new ArrayList();

        try (BufferedReader br = new BufferedReader(new FileReader(vybranySoubor))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    jmena.add(line.trim());
                }
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
            return;
        }

        System.out.println("Zadej cas zacatku (HH:MM): (pr. 07:00)");
        LocalTime zacatek = LocalTime.parse(sc.nextLine());

        System.out.println("Zadej cas konce (HH:MM): (pr. 08:00)");
        LocalTime konec = LocalTime.parse(sc.nextLine());

        Duration celkovyCas = Duration.between(zacatek, konec);
        long celkoveMinuty = celkovyCas.toMinutes();
        long casZak = celkoveMinuty / jmena.size();

        System.out.println("--------------------");
        System.out.println("Celkovy cas v minutach: " +celkoveMinuty);
        System.out.println("Cas na zaka je : " + casZak+  "m.");
        System.out.println("Celkem : " +jmena.size() + " zaku.");
        Collections.shuffle(jmena);
        System.out.println("--------------------");

        LocalTime aktualniCas = zacatek;

        try (BufferedWriter bw = new BufferedWriter(new FileWriter("studenti.csv"))) {
            for (int i = 0; i < jmena.size(); i++) {

                LocalTime casOd = aktualniCas;
                LocalTime casDo = aktualniCas.plusMinutes(casZak);

                bw.write((i + 1) + "., " + jmena.get(i) + ", " + casOd + " - " + casDo);
                bw.newLine();
                System.out.println((i + 1) + ". " + jmena.get(i) + " " + casOd + " - " + casDo);
                aktualniCas = casDo;

            }
        }catch (IOException e){
            System.out.println("Error: " + e.getMessage());
        }
    }
}