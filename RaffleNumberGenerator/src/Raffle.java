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
		int raffleNumber = generateRaffleNumber();
		Entry entry = new Entry(name, raffleNumber);
		
		entriesList.add(entry);
		raffleNumbers.add(raffleNumber);
	}
	
	public int generateRaffleNumber() {
		if (entriesList.size() == 200) {
			throw new IllegalStateException("Raffle is full");
		}
		
		int number = (int)(Math.random() * 200) + 1;

	    if (raffleNumbers.contains(number)) {
	        return generateRaffleNumber();
	    }

	    return number;
		
	}
	
	public Entry pickWinner() {
		if (entriesList.isEmpty()) {
			throw new IllegalStateException("No entries in raffle");
		}
		
		int winningPerson = (int)(Math.random() * entriesList.size());
		return entriesList.remove(winningPerson);
	}
	
	public void displayEntries () {	
		for (Entry entry: entriesList) {
			String message = entry.getName() + " : " + entry.getRaffleNumber();
			System.out.println(message);
		}
	}
}
