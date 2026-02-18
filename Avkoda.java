
/**
 * Ett program som låter användaren välja mellan olika val eller rapporter som den vill ha utskrivet. Användaren kan väälja mellan de olika rapporterna tills att programmet avslutas
 * 
 * @author Emil Juntikka 
 * @version (2026-01-02)
 */
import java.util.Scanner;
public class AvkodaC
{
    public static void main(String[] arg){
        askUser();
    }
    
    public static void askUser(){
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        
        while(running){
            //meny för att användaren ska kunna välja rapport
            System.out.println("\nVad vill du göra?:");
            System.out.println("1. Skapa ett formatterat ord");
            System.out.println("2. Avformattera ett ord");
            System.out.println("3. Avsluta programmet");
            System.out.print("Skriv den siffra på det du vill utföra: ");
            
            // vald rapport (siffra) sparas i en integer
            int selectedReport = scanner.nextInt();
            
            //anropar metod utifrån användarens val
            if(selectedReport == 1){
                formatteraOrd();
            }
            else if(selectedReport == 2){
                avFormatteraOrd();
            }
            else if (selectedReport == 3){
                //sätter running till false för att avluta while loop om använder väljer att avluta
                // utskrifter att programmet avslutas
                running = false;
                System.out.println("\n------------------------------");
                System.out.println("Programmet stängdes ner!");
            }
            else{
                //vid ogiltid siffra (mindre än 1 eller över 3) kommuniceras detta till användaren
                System.out.println("\n------------------------------");
                System.out.println("Ogiltig siffra, försök igen!");
            }
        }
        scanner.close();
    }
    public static void formatteraOrd(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("-----------------------------------");
        System.out.println("Skriv vilket ord du vill");
    //sparar det användaren skriver och skickar det som argument till metoden kodaOrdet
        String textAttFormatera = scanner.nextLine();
        String kodadText = kodaOrdet(textAttFormatera);
        System.out.println(kodadText);
    }
    public static String kodaOrdet(String textAttFormatera){
        //använda stringbuilder för att enklare bygga upp våran formaterade text
        StringBuilder formatteradText = new StringBuilder();
        //loopar genomv varje tecken och sätter det i en char
        for(int i = 1; i < textAttFormatera.length(); i++){
            char tecken = textAttFormatera.charAt(i);
            //kollar om tecknet är en vokal om det är en vokal går vi vidare till nästa tecken.
            if(vokalTest(tecken)|| !Character.isLetter(tecken)){
                formatteradText.append(tecken);
            //eftersom char är "ett heltal" kan vi kontrollera om tecken är mellan värdet b och m
            }else if(tecken >= 'b' && tecken <= 'm'){
                formatteradText.append(tecken).append("#").append(tecken);
            //eftersom char är "ett heltal" kan vi kontrollera om tecken är mellan värdet n och z
            }else if(tecken >= 'n' && tecken <= 'z') {
                formatteradText.append(tecken).append("@").append(tecken);
            }
        }
        //returnera den formaterade texten
        return formatteradText.toString();  
    }
    public static boolean vokalTest(char tecken){
        char[] vokaler = {'a', 'e', 'i', 'o', 'u', 'y', 'å', 'ä', 'ö'};
        //"for each" loop
        for(char arVokal : vokaler){
            //om tecknet har samma nummer som ett tecken i vokaler returneras denna som true,
            if(tecken == arVokal){
                return true;
            }
        }
        //om tecknet inte är en vokal returneras false
        return false;  
    }
    public static void avFormatteraOrd(){
    //meddelande till användaren om att skriva ett ord.
    Scanner scanner = new Scanner(System.in);
    System.out.println("------------------------------------------------------------------------");
    System.out.println("Skriv ett formatterad ord där konsonanter mellan b och m ska skrivas c#c och konsonanter mellan n till z ska skrivas t@t");
    //sparar det användaren skriver och skickar det som argument till metoden avkodaOrdet
    String textAttAvformatera = scanner.nextLine();
    String avkodadText = avkodaOrdet(textAttAvformatera);
    System.out.println(avkodadText);
        
    }
        public static String avkodaOrdet(String formatteradText){
        //använda stringbuilder för att enklare bygga upp våran avformaterade text
        StringBuilder avkodadText = new StringBuilder();
        int i = 0;
        //loop för att formattera tills vi har nått längden på ordet
        while(i < formatteradText.length()){
            char tecken = formatteradText.charAt(i);
            //om vokaler finns i formatterade ordet hoppas dessa över
            if (vokalTest(tecken) || !Character.isLetter(tecken)) {
            avkodadText.append(tecken);
            i++;
            //tecken mellan b och m avkodas. första bokstaven i en serie läggs till i avkodadtext sedan hoppar vi över specialtecken och extra konsonant
            } else if(tecken >= 'b' && tecken <= 'm'){
                //felaktigt skrivet, om en konsonant är sista bokstav ska bokstav + tecken + bokstav finns ej detta är det felaktigt skrivet
                if (i + 2 >= formatteradText.length()) return "Felaktigt skrivet!";
                //kontrollerar att specialtecken och bokstav är korrekt gällande konsonanter
                if(formatteradText.charAt(i +1) != '#' || formatteradText.charAt(i + 2) != tecken){
                    return "Felaktig skrivet!";
                }
                avkodadText.append(tecken);
                i += 3;
            //tecken mellan n och z avkodas. första bokstaven i en serie läggs till i avkodadtext sedan hoppar vi över specialtecken och extra konsonant
            } else if(tecken >= 'n' && tecken <= 'z'){
                //felaktigt skrivet, om en konsonant är sista bokstav ska bokstav + tecken + bokstav finns ej detta är det felaktigt skrivet
                if (i + 2 >= formatteradText.length()) return "Felaktigt skrivet!";
                //kontrollerar att specialtecken och bokstav är korrekt gällande konsonanter
                if(formatteradText.charAt(i +1) != '@' || formatteradText.charAt(i + 2) != tecken){
                    return "Felaktig skrivet!";
                }
                avkodadText.append(tecken);
                i += 3;
            } else {
                return "Felaktig skrivet!";
            }
        }
        return avkodadText.toString();
    }

}
