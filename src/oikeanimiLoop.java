import java.util.Scanner;

public class oikeanimiLoop {
    public static void main(String[] args) {
       //lisätkää kommentilla nimenne tänne
       // Valtteri Santanen
       // Yen Hoang
       // Anton Lattu
        Scanner scanner = new Scanner(System.in);
        String oikeanimi = "Hanna";
        int yritykset = 0;

        while (true) {
            
            System.out.println("Guess my name (type stop to exit)");
            String userInput = scanner.nextLine().trim();

            if (userInput.equalsIgnoreCase("stop")) {
                System.out.println("Thanks for playing! The correct name was: " + oikeanimi);
                break;
            }

            yritykset++;

            if (userInput.equalsIgnoreCase(oikeanimi)) {
                System.out.println("Congratulations!");
                System.out.println("You guessed " + yritykset + " times.");
              
                break;
            } else {
                System.out.println("Try again!");
            }
        }

        
       
        scanner.close();
    }
}
