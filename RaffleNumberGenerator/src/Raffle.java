import java.util.ArrayList;

public class Raffle {
	
	private ArrayList<Integer> raffleNumbers;
	private ArrayList<Entry> entriesList; 
	
	//creates a list of entries and our raffle numbers.
	public Raffle() {
		entriesList = new ArrayList<>();
		raffleNumbers = new ArrayList<>();
	}
	
	public void addEntry(String name) {
		Entry entry = new Entry(name, raffleNumbers.remove(0));
		entriesList.add(entry);
	}
	
	public int generateRaffleNumber() {
		
	}
	
	public Entry pickWinner() {
		
	}
	
	public Entry displayEntries () {
		
	}
}
