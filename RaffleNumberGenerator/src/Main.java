
public class Main {

	public static void main(String[] args) {
		
		System.out.println("Welcome to the Raffle Number Generator");
		
		Raffle raffle = new Raffle();

        raffle.addEntry("Jayden");
        raffle.addEntry("Alice");
        raffle.addEntry("Bob");

        raffle.displayEntries();

        Entry winner = raffle.pickWinner();
        
        System.out.println("-----------------------");
        System.out.println("Winner: " + winner.getName() + " - " + winner.getRaffleNumber());
        
        System.out.println("-----------------------");
        raffle.displayEntries();
        
        winner = raffle.pickWinner();
        
        System.out.println("-----------------------");
        System.out.println("Winner: " + winner.getName() + " - " + winner.getRaffleNumber());
        
        System.out.println("-----------------------");
        raffle.displayEntries();

	}
	
	

}
